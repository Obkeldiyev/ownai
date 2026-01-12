const TelegramBot = require("node-telegram-bot-api");
const askAI = require("./askAi");
const saveMessage = require("./saveMessage");
const owner = require("./owner.json");

const BOT_TOKEN = "8330478526:AAH2gSUr_i5MpjEFVIoNw2JaH8Y2KUGWOcQ";
const ADMIN_CHAT_ID = 641964307;

const bot = new TelegramBot(BOT_TOKEN, { polling: true });

const SYSTEM_PROMPT = `
You are a personal AI assistant of ${owner.name}.
You answer as his helper, not as ChatGPT.
If asked about him, ONLY use the information provided.
Do not invent facts.
Tone: ${owner.style}.
You speak Uzbek, Russian, and English.
`;

const memory = {};

function addToMemory(chatId, role, message) {
  if (!memory[chatId]) memory[chatId] = [];
  memory[chatId].push({ role, message });
  if (memory[chatId].length > 20) memory[chatId].shift();
}

function getChatMemory(chatId) {
  if (!memory[chatId]) return "";
  return memory[chatId].map(m => `${m.role === "user" ? "User" : "AI"}: ${m.message}`).join("\n");
}

function getStartMessage() {
  return `
🇺🇿 Salom! Men ${owner.name} ning shaxsiy yordamchisiman.
Men sizga yordam bera olaman va ${owner.name} haqida ma’lumot beraman.

🇷🇺 Привет! Я персональный помощник ${owner.name}.
Я могу помочь и рассказать о ${owner.name}.

🇬🇧 Hello! I am ${owner.name}'s personal assistant.
I can help you and give information about ${owner.name}.
`;
}

function isAboutOwner(text) {
  const keywords = [
    "who are you", "who is", "your owner", "about you", "about mirjalol",
    "who made you", "tell me about", "kim siz", "siz kim", "расскажите о мырджалоле"
  ];
  return keywords.some(k => text.toLowerCase().includes(k));
}

async function notifyAdmin(msg, chatId, username) {
  await bot.sendMessage(
    ADMIN_CHAT_ID,
    `👤 Someone asked about you\nUsername: @${username || "unknown"}\nChat ID: ${chatId}\nMessage:\n${msg}`
  );
}

function buildPrompt(userText, chatId) {
  const chatHistory = getChatMemory(chatId);
  return `
${SYSTEM_PROMPT}

Owner information:
Name: ${owner.name}
Location: ${owner.location}
Profession: ${owner.profession}
Skills: ${owner.skills.join(", ")}
Projects: ${owner.projects.join(", ")}

Chat history:
${chatHistory}

Rules:
- Be short and clear
- Do not share private data
- Be honest

User: ${userText}
Assistant:
`;
}

bot.onText(/\/start/, (msg) => {
  const chatId = msg.chat.id;
  bot.sendMessage(chatId, getStartMessage());
});

bot.on("message", async (msg) => {
  const chatId = msg.chat.id;
  const text = msg.text;
  const username = msg.from.username || null;

  if (!text) return;
  if (text.startsWith("/start")) return;

  await saveMessage(chatId, username, "user", text);
  addToMemory(chatId, "user", text);

  if (isAboutOwner(text)) {
    await notifyAdmin(text, chatId, username);
  }

  await bot.sendMessage(chatId, "🧠 Thinking...");

  try {
    const prompt = buildPrompt(text, chatId);
    const answer = await askAI(prompt);

    await saveMessage(chatId, "assistant", "assistant", answer);
    addToMemory(chatId, "assistant", answer);

    bot.sendMessage(chatId, answer);
  } catch (err) {
    console.error(err);
    bot.sendMessage(chatId, "❌ AI error");
  }
});

console.log("🤖 AI Telegram assistant is running...");
