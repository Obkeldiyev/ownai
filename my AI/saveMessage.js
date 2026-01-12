const pool = require("./pool");

async function saveMessage(chatId, username, role, message) {
  await pool.query(
    "INSERT INTO chats (chat_id, username, role, message) VALUES ($1, $2, $3, $4)",
    [chatId, username, role, message]
  );
}

module.exports = saveMessage;