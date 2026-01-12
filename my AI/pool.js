const { Pool } = require('pg');

const pool = new Pool({
    user: 'postgres',
    host: 'localhost',
    database: 'ai_helper',
    password: 'Mirjalol13',
    port: 5432,
})

module.exports = pool;