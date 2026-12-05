# Superchat

Simple, lightweight chat commands for Paper servers. Send a styled message to everyone with `/superchat`, or privately to one player with `/superwhisper`. No config, no setup, and every player can use them by default.

## Commands

| Command | Alias | Usage | Description |
|---|---|---|---|
| `/superchat` | `/sc` | `/superchat <message>` | Broadcasts a message to everyone on the server |
| `/superwhisper` | `/sw` | `/superwhisper <player> <message>` | Sends a private message to one player |

## What it looks like

**Broadcast**

```
[SUPERCHAT] Steve: Hello World!
```

**Whisper** (only the sender and the target see it)

```
[SUPERWHISPER] Steve -> you: Meet me at spawn
[SUPERWHISPER] you -> Alex: Meet me at spawn
```

## Permissions

| Permission | Default | Allows |
|---|---|---|
| `superchat.use` | Everyone | `/superchat` and `/sc` |
| `superchat.whisper` | Everyone | `/superwhisper` and `/sw` |

Both permissions default to **true**, so regular players can use the commands without being op. If you want to restrict them, set the permissions to false for a group using a permissions plugin such as LuckPerms.

## Features

- Chat-style messages with the sender's name, like normal chat
- Broadcast and private whisper commands
- Short aliases: `/sc` and `/sw`
- Usable by non-op players out of the box
- No configuration files and no dependencies

## Requirements

- Paper (or a Paper-based fork) 1.21 or newer
- Java 21

## Installation

1. Download the jar.
2. Drop it into your server's `plugins/` folder.
3. Restart the server.

## Notes

- `/superwhisper` needs the target's exact username, and the player must be online.
- Messages are sent as plain text, so the colors come from the plugin and players can't add their own formatting.
