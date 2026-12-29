# <img src="src/quickfetch/icon.png" alt="icon" width="38"/> Quick Fectch  
A Java GUI-based Neofetch application that supports showing info for up to 44 distros as well as FreeBSD, NetBSD, OpenBSD and Oracle Solaris. 


## Features
- Shows system info for most Linux distros as well as FreeBSD, NetBSD, OpenBSD and Oracle Solaris
- Animated dark and light mode toggle
- Animated one-click screenshot button for specs to clipboard
- Boot time display (Linux only)
- Consistent modern flat UI that doesn’t rely on any Look and Feel
- Using the `-noani` flag from the commandline will launch the app with ui animations disabled. This helps with performance in old hardware
- Using the flag `-infodump` from the commandline, the app is able to run in a CLI only form without any GUI. It prints the system info you previously selected, in a JSON format and then exits.
- Edit option that allows user to configure what info feilds the app displays. Once hit apply, the choices are saved else hitting reset will reset the choices back to the default layout.
- Theme and choices are being saved using the built in Java Preferences API without relying on any config file.
- The UI uses drawing and embeded image assets inside the jar making it modern without relying on any external library or look and feel which helps it being more lightweight

**NOTE:** The boot time function is only available on Linux. On BSD and Solaris, it will display "Unavailable".



This app supports most Linux distros as well as FreeBSD, NetBSD, OpenBSD and Oracle Solaris


<img src="screenshots/Light.png" alt="Light mode screenshot" width="600"/><br><br>
<img src="screenshots/Toggle.png" alt="Mix screenshot" width="600"/><br><br><img src="screenshots/Save1.png" alt="Screenshot button screenshot" width="600"/><br><br><img src="screenshots/Config.png" alt="Personalization" width="600"/>

## Running project
To run quickfetch, use `cd dist` and then `java -jar quickfetch.jar`

## Common problems and solutions
1) Quick Fetch relies on bash to fetch some information from your system. If it gives off any type of error such as `/bin/bash not found`
- You will need to copy the bash binary from its original place to /bin and re run the project or create a symbolic link
- You will need to make sure bash is installed on your system

2) Quick Fetch requires execution permition to run
- You will have to use `chmod +x quickfetch.jar` to give it permition to run

## 
Copyright (c) 2025 AndronikosGl. All rights reserved.

This repository contains proprietary code. You may view the code, but you **may not copy, modify, redistribute, or use it for commercial purposes** without explicit written permission from the copyright holder.





