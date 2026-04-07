box.cfg{
    listen = 3301
}

crud = require('crud')

box.schema.space.create('kv', { if_not_exists = true })

box.space.kv:format({
    {name = 'key', type = 'string'},
    {name = 'value', type = 'varbinary', is_nullable = true}
})

box.space.kv:create_index('primary', {
    parts = {'key'},
    if_not_exists = true
})