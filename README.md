# Log Utils

[![Maven Central](https://img.shields.io/maven-central/v/io.github.adnenre/log-utils)](https://central.sonatype.com/artifact/io.github.adnenre/log-utils)

A simple console logger with colored tags and banners. All methods are static and null‑safe where applicable.

## Features

- ✅ Colored output (`[INFO]`, `[SUCCESS]`, `[WARNING]`, `[DANGER]`)
- ✅ Banner generator with custom width and border characters
- ✅ Separator lines
- ✅ Plain messages and empty lines
- ✅ Ability to disable colors
- ✅ Zero dependencies (pure Java)

## Installation

### Maven

```xml
<dependency>
    <groupId>io.github.adnenre</groupId>
    <artifactId>log-utils</artifactId>
    <version>1.0.0</version>
</dependency>
```

### Gradle

```bash
implementation 'io.github.adnenre:log-utils:1.0.0'
```

## Quick Start

```java
import io.github.adnenre.logutils.Logger;

public class Main {
    public static void main(String[] args) {
        Logger.info("Application started");
        Logger.success("Configuration loaded");
        Logger.warning("Deprecated API used");
        Logger.danger("Failed to connect to database");
        Logger.plain("This is a plain message");
        Logger.separator(50, '=');
        Logger.banner("My App", 30, '*');
        Logger.emptyLine();
    }
}
```

## Example Output

Running the above code (or the included `App.java`) produces:

```
[INFO] Application started
[SUCCESS] Configuration loaded
[WARNING] Deprecated API used
[DANGER] Failed to connect to database

This is a plain message without any tag.

==================================================

==================================================
=                                                =
=           Welcome to Log Utils Demo            =
=                                                =
==================================================

****************************************
*                                      *
*            Custom Banner             *
*                                      *
****************************************

[INFO] Colors are enabled by default
[WARNING] Colors have been disabled
[SUCCESS] Colors re-enabled

##########
#        #
#   OK   #
#        #
##########

++++++++++++++++++++
+                  +
+ This title is way+
+                  +
++++++++++++++++++++
```

## API Reference

### Logging Methods

- `info(String message)` – prints blue `[INFO]` tag
- `success(String message)` – prints green `[SUCCESS]` tag
- `warning(String message)` – prints yellow `[WARNING]` tag
- `danger(String message)` – prints red `[DANGER]` tag to `System.err`
- `plain(String message)` – prints without any tag
- `emptyLine()` – prints a blank line

### Formatting Methods

- `separator(int length, char ch)` – prints a line of repeated characters
- `banner(String title)` – prints a banner with default width 50 and border `=`
- `banner(String title, int width, char borderChar)` – prints a custom banner

### Configuration

- `setColorEnabled(boolean enabled)` – enable/disable ANSI colors (default `true`)

## License

MIT

---

**Author:** Adnen Rebaï – [adnenre.dev](https://adnenre.dev)
