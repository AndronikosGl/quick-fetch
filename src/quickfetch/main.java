/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package quickfetch;

import java.awt.Color;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.UnsupportedLookAndFeelException;
import java.awt.DisplayMode;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.management.ManagementFactory;
import java.util.concurrent.atomic.AtomicInteger;
import javax.management.AttributeNotFoundException;
import javax.management.InstanceNotFoundException;
import javax.management.MBeanException;
import javax.management.MBeanServer;
import javax.management.MalformedObjectNameException;
import javax.management.ObjectName;
import javax.management.ReflectionException;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import janimator.JAnimator;
import java.awt.AWTException;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.SystemTray;
import java.awt.Toolkit;
import java.awt.TrayIcon;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.prefs.Preferences;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

/**
 *
 * @author andronikos
 */
public final class main extends javax.swing.JFrame {

    boolean forbidani = false;
    JFrame reference;
    boolean theme = false; //Theme
    Preferences prefs = Preferences.userNodeForPackage(main.class);
    Icon dark = new ImageIcon(main.class.getResource("dark.png"));
    Icon light = new ImageIcon(main.class.getResource("light.png"));
    Icon darkh = new ImageIcon(main.class.getResource("hoverdark.png"));
    Icon lighth = new ImageIcon(main.class.getResource("hoverlight.png"));
    Icon gray = new ImageIcon(main.class.getResource("switch.gif"));
    Icon grayrev = new ImageIcon(main.class.getResource("switchrev.gif"));
    private String[] sysInfo;
    private volatile boolean repeatlock = false;

    /**
     * Creates new form main
     */
    public static void ConfigurePictureBoxWH(JLabel Label, String ResourceName, String Quality, int w, int h, boolean Remove_label_text) {
        if (Remove_label_text == false) {
            Label.setText(""); // Να μην εμποδιζει την εικονα το κειμενο σε περιπτωση που θελλω να το εχω σαν picture element   
        }
        ImageIcon icon = new ImageIcon(main.class.getResource(ResourceName));
        Image scaledImage = icon.getImage().getScaledInstance(w, h, Image.SCALE_DEFAULT);
        switch (Quality) {
            case "SMOOTH":
                scaledImage = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
                break;
            case "FAST":
                scaledImage = icon.getImage().getScaledInstance(w, h, Image.SCALE_FAST);
                break;
            case "AREA_AVERAGING":
                scaledImage = icon.getImage().getScaledInstance(w, h, Image.SCALE_AREA_AVERAGING);
                ;
                break;
            default:
                scaledImage = icon.getImage().getScaledInstance(w, h, Image.SCALE_DEFAULT);
                break;
        }
        ImageIcon scaledIcon = new ImageIcon(scaledImage);
        Label.setIcon(scaledIcon);
    }

    public void setDistroLogo() throws IOException {
        String osname;
        Process proc;
        BufferedReader buff;
        if (System.getProperty("os.name").toLowerCase().contains("linux")) {
            String[] cmd = {"/bin/bash", "-c", "awk -F= '/^NAME=/{gsub(/\"/, \"\", $2); print $2}' /etc/os-release"};
            proc = Runtime.getRuntime().exec(cmd);
            buff = new BufferedReader(new InputStreamReader(proc.getInputStream()));
            osname = buff.readLine().replace("NAME=", "");
            if (osname.toLowerCase().contains("alpine")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/alpine.png")));
            } else if (osname.toLowerCase().contains("antix")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/antix.png")));
            } else if (osname.toLowerCase().contains("archcraft")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/archcraft.png")));
            } else if (osname.toLowerCase().contains("blackarch")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/blackarch.png")));
            } else if (osname.toLowerCase().contains("arch")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/arch.png")));
            } else if (osname.toLowerCase().contains("cent")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/cent.png")));
            } else if (osname.toLowerCase().contains("deepin")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/deepin.png")));
            } else if (osname.toLowerCase().contains("debian")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/debian.png")));
            } else if (osname.toLowerCase().contains("edubuntu")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/edubuntu.png")));
            } else if (osname.toLowerCase().contains("elementary")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/elementary.png")));
            } else if (osname.toLowerCase().contains("endeavour")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/endavour.png")));
            } else if (osname.toLowerCase().contains("fedora")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/fedora.png")));
            } else if (osname.toLowerCase().contains("garuda")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/garunda.png")));
            } else if (osname.toLowerCase().contains("gentoo")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/gentoo.png")));
            } else if (osname.toLowerCase().contains("kde")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/kdeneon.png")));
            } else if (osname.toLowerCase().contains("kubuntu")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/kubuntu.png")));
            } else if (osname.toLowerCase().contains("lfs")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/lfs.png")));
            } else if (osname.toLowerCase().contains("lite")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/linuxlite.png")));
            } else if (osname.toLowerCase().contains("lubuntu")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/lubuntu.png")));
            } else if (osname.toLowerCase().contains("manjaro")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/manjoro.png")));
            } else if (osname.toLowerCase().contains("mint")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/mint.png")));
            } else if (osname.toLowerCase().contains("mx")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/mx.png")));
            } else if (osname.toLowerCase().contains("nix")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/nix.png")));
            } else if (osname.toLowerCase().contains("opensuse")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/opensuse.png")));
            } else if (osname.toLowerCase().contains("pclinux")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/pclinux.png")));
            } else if (osname.toLowerCase().contains("peppermint")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/pepermint.png")));
            } else if (osname.toLowerCase().contains("pop")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/popos.png")));
            } else if (osname.toLowerCase().contains("puppy")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/puppy.png")));
            } else if (osname.toLowerCase().contains("raspberry") || osname.toLowerCase().contains("raspbian")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/rasbian.png")));
            } else if (osname.toLowerCase().contains("redhat")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/redhat.png")));
            } else if (osname.toLowerCase().contains("slackware")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/slackware.png")));
            } else if (osname.toLowerCase().contains("suse")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/suse.png")));
            } else if (osname.toLowerCase().contains("tails")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/tails.png")));
            } else if (osname.toLowerCase().contains("tinycore")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/tinycore.png")));
            } else if (osname.toLowerCase().contains("mate") && osname.toLowerCase().contains("ubuntu")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/ubuntu-mate.png")));
            } else if (osname.toLowerCase().contains("ubuntu")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/ubuntu.png")));
            } else if (osname.toLowerCase().contains("void")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/void.png")));
            } else if (osname.toLowerCase().contains("xubuntu")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/xubuntu.png")));
            } else if (osname.toLowerCase().contains("zorin")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/zorin.png")));
            } else {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/linux.png")));
            }

        } else if (System.getProperty("os.name").toLowerCase().contains("bsd")) {
            if (System.getProperty("os.name").toLowerCase().contains("free")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/freebsd.png")));
            } else if (System.getProperty("os.name").toLowerCase().contains("net")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/netbsd.png")));
            } else if (System.getProperty("os.name").toLowerCase().contains("open")) {
                logo.setIcon(new ImageIcon(main.class.getResource("distrologos/openbsd.png")));
            }
        } else if (System.getProperty("os.name").toLowerCase().contains("sunos") || System.getProperty("os.name").toLowerCase().contains("solaris")) {
            logo.setIcon(new ImageIcon(main.class.getResource("distrologos/solaris.png")));
        } else {
            logo.setIcon(new ImageIcon(main.class.getResource("distrologos/unix.png")));
        }
    }

    private static String line(String label, String val) {
        String displayVal = (val == null || val.trim().isEmpty()) ? "Non Existant" : val.trim();
        String text = label + " " + displayVal;
        if (text.length() > 47) {
            text = text.substring(0, 46) + "...";
        }
        return "<p style='margin: 0 0 5px 0;'><b>" + label + "</b>" + text.substring(label.length()) + "</p>";
    }

    public String[] ReturnInfo() throws IOException, MalformedObjectNameException, MBeanException, AttributeNotFoundException, InstanceNotFoundException, ReflectionException {

        String[] info = new String[17];
        String kernelcmd = "uname -r";
        if (System.getProperty("os.name").toLowerCase().equals("solaris") || System.getProperty("os.name").toLowerCase().equals("sunos") || System.getProperty("os.name").toLowerCase().equals("openbsd")) {
            kernelcmd = "uname -v";
        } else if (System.getProperty("os.name").toLowerCase().equals("netbsd")) {
            kernelcmd = "sysctl -n kern.version | cut -d: -f1";
        } else if (System.getProperty("os.name").toLowerCase().equals("freebsd")) {
            kernelcmd = "echo \"$(uname -r) ($(uname -i))\"";
        }
        Process proc = new ProcessBuilder("/bin/sh", "-c", kernelcmd).start();
        BufferedReader buff = new BufferedReader(new InputStreamReader(proc.getInputStream()));
        info[1] = buff.readLine();
        proc = Runtime.getRuntime().exec("hostname");
        buff = new BufferedReader(new InputStreamReader(proc.getInputStream()));
        info[2] = buff.readLine();
        String[] shell = {"sh", "-c", "echo $SHELL"};
        proc = Runtime.getRuntime().exec(shell);
        buff = new BufferedReader(new InputStreamReader(proc.getInputStream()));
        info[3] = buff.readLine();
        GraphicsDevice gd = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
        DisplayMode dm = gd.getDisplayMode();
        int width = dm.getWidth();
        int height = dm.getHeight();
        info[4] = width + "x" + height;
        Process deProc = Runtime.getRuntime().exec(new String[]{"sh", "-c", "echo \"${XDG_CURRENT_DESKTOP:-${DESKTOP_SESSION:-TTY}}\""});
        BufferedReader deBuff = new BufferedReader(new InputStreamReader(deProc.getInputStream()));
        info[11] = deBuff.readLine();

        Process themeProc = Runtime.getRuntime().exec(new String[]{"sh", "-c", "if [ \"$XDG_CURRENT_DESKTOP\" = \"KDE\" ]; then awk -F= '/^ColorScheme=/{print $2; exit}' ~/.config/kdeglobals; else gsettings get org.gnome.desktop.interface gtk-theme 2>/dev/null | tr -d \"'\"; fi"});
        BufferedReader themeBuff = new BufferedReader(new InputStreamReader(themeProc.getInputStream()));
        info[15] = themeBuff.readLine();

        Process iconProc = Runtime.getRuntime().exec(new String[]{"sh", "-c", "if [ \"$XDG_CURRENT_DESKTOP\" = \"KDE\" ]; then awk -F= '/^Theme=/{print $2; exit}' ~/.config/kdeglobals; else gsettings get org.gnome.desktop.interface icon-theme 2>/dev/null | tr -d \"'\"; fi"});
        BufferedReader iconBuff = new BufferedReader(new InputStreamReader(iconProc.getInputStream()));
        info[16] = iconBuff.readLine();

        reference = this;
        if (System.getProperty("os.name").toLowerCase().contains("linux")) {
            String[] cmd = {"/bin/bash", "-c", "awk -F= '/^NAME=/{gsub(/\"/, \"\", $2); n=$2} /^VERSION_ID=/{gsub(/\"/, \"\", $2); v=$2} END{print (v ? n \" \" v : n)}' /etc/os-release"};
            proc = Runtime.getRuntime().exec(cmd);
            buff = new BufferedReader(new InputStreamReader(proc.getInputStream()));
            info[0] = buff.readLine().replace("NAME=", "");
            Process cpu = Runtime.getRuntime().exec(new String[]{"sh", "-c", "lscpu | grep 'Model name' | awk -F: '{print $2}' "});
            BufferedReader buff2 = new BufferedReader(new InputStreamReader(cpu.getInputStream()));
            info[6] = buff2.readLine().trim();
            Process btime;
            btime = Runtime.getRuntime().exec(new String[]{
                "sh", "-c",
                "systemd-analyze | sed -n 's/.*= //p' | awk '{m=($1~/min/)?$1+0:0; s=($1~/min/)?$2:$1; sub(\"s\",\"\",s); printf \"%.0f\\n\", m*60+s}'"
            });
            BufferedReader buff3 = new BufferedReader(new InputStreamReader(btime.getInputStream()));
            info[7] = buff3.readLine();
            Process gpuProc = Runtime.getRuntime().exec(new String[]{"sh", "-c",
                "lspci 2>/dev/null | grep -iE 'vga|3d|display' | sed -E 's/.*: //; s/ \\(rev [^)]+\\)//' | paste -sd ', ' -"
            });
            BufferedReader gpuBuff = new BufferedReader(new InputStreamReader(gpuProc.getInputStream()));
            info[9] = gpuBuff.readLine();

            Process urlProc = Runtime.getRuntime().exec(new String[]{"sh", "-c", "awk -F= '/^HOME_URL=/{gsub(/\"/, \"\", $2); print $2}' /etc/os-release"});
            BufferedReader urlBuff = new BufferedReader(new InputStreamReader(urlProc.getInputStream()));
            info[10] = urlBuff.readLine();

            Process codeProc = Runtime.getRuntime().exec(new String[]{"sh", "-c", "awk -F= '/^VERSION_CODENAME=/{gsub(/\"/, \"\", $2); print $2}' /etc/os-release"});
            BufferedReader codeBuff = new BufferedReader(new InputStreamReader(codeProc.getInputStream()));
            info[12] = codeBuff.readLine();

            Process pkgProc = Runtime.getRuntime().exec(new String[]{"sh", "-c",
                "res=\"\"; "
                + "if command -v rpm >/dev/null; then res=\"$(rpm -qa | wc -l) (rpm)\"; "
                + "elif command -v dpkg-query >/dev/null; then res=\"$(dpkg-query -f '.\\n' -W | wc -l) (dpkg)\"; "
                + "elif command -v pacman >/dev/null; then res=\"$(pacman -Q | wc -l) (pacman)\"; "
                + "elif command -v apk >/dev/null; then res=\"$(apk info | wc -l) (apk)\"; "
                + "elif command -v xbps-query >/dev/null; then res=\"$(xbps-query -l | wc -l) (xbps)\"; "
                + "elif command -v emerge >/dev/null; then res=\"$(ls -d /var/db/pkg/*/* 2>/dev/null | wc -l) (portage)\"; "
                + "fi; "
                + "if command -v flatpak >/dev/null; then "
                + "  fp=$(flatpak list 2>/dev/null | wc -l); "
                + "  [ -n \"$res\" ] && res=\"$res, $fp (flatpak)\" || res=\"$fp (flatpak)\"; "
                + "fi; "
                + "echo \"${res:-N/A}\""
            });
            BufferedReader pkgBuff = new BufferedReader(new InputStreamReader(pkgProc.getInputStream()));
            info[13] = pkgBuff.readLine().trim();

            Process biosProc = Runtime.getRuntime().exec(new String[]{"sh", "-c", "cat /sys/class/dmi/id/bios_version 2>/dev/null"});
            BufferedReader biosBuff = new BufferedReader(new InputStreamReader(biosProc.getInputStream()));
            info[14] = biosBuff.readLine();

            //Boottime on linux
            //systemd-analyze | head -n 1 | awk -F'=' '{print $2}' | awk '{min=($1 ~ /min/) ? $1+0 : 0; sec=($2+0); printf "%.0f\n", (min * 60) + sec}'
        } else if (System.getProperty("os.name").toLowerCase().contains("bsd")) {

            Process osProc = Runtime.getRuntime().exec("uname -srm");
            BufferedReader osBuff = new BufferedReader(new InputStreamReader(osProc.getInputStream()));
            info[0] = osBuff.readLine();

            Process cpu = Runtime.getRuntime().exec("sysctl -n hw.model");
            BufferedReader buff2 = new BufferedReader(new InputStreamReader(cpu.getInputStream()));
            info[6] = buff2.readLine();
            //sysctl -n kern.boottime | sed -n 's/.*sec = \([0-9]*\).*/\1/p'

            info[7] = "0";
            Process gpuProc = Runtime.getRuntime().exec(new String[]{"sh", "-c",
                "pciconf -lv 2>/dev/null | awk '/^vgapci/{f=1; next} f && /device/{gsub(/.*= |\\x27/, \"\"); print; f=0}' | paste -sd ', ' -"
            });
            BufferedReader gpuBuff = new BufferedReader(new InputStreamReader(gpuProc.getInputStream()));
            String bsdGpu = gpuBuff.readLine();
            info[9] = (bsdGpu == null || bsdGpu.trim().isEmpty()) ? "N/A" : bsdGpu.trim();

            info[10] = System.getProperty("os.name").toLowerCase().contains("free") ? "https://freebsd.org" : System.getProperty("os.name").toLowerCase().contains("net") ? "https://netbsd.org" : "https://openbsd.org";
            info[12] = "N/A";

            String bsdPkgCmd = System.getProperty("os.name").toLowerCase().contains("free")
                    ? "echo \"$(pkg info 2>/dev/null | wc -l) (pkg)\""
                    : "echo \"$(pkg_info 2>/dev/null | wc -l) (pkg_info)\"";
            Process pkgProc = Runtime.getRuntime().exec(new String[]{"sh", "-c", bsdPkgCmd});
            BufferedReader pkgBuff = new BufferedReader(new InputStreamReader(pkgProc.getInputStream()));
            info[13] = pkgBuff.readLine().trim();

            Process biosProc = Runtime.getRuntime().exec(new String[]{"sh", "-c", System.getProperty("os.name").toLowerCase().contains("free") ? "kenv -q smbios.bios.version 2>/dev/null" : "sysctl -n machdep.dmi.bios-version 2>/dev/null"});
            BufferedReader biosBuff = new BufferedReader(new InputStreamReader(biosProc.getInputStream()));
            info[14] = biosBuff.readLine();

        } else if ((System.getProperty("os.name").toLowerCase().contains("sunos")) || (System.getProperty("os.name").toLowerCase().contains("solaris"))) {
            Process cpu = Runtime.getRuntime().exec("kstat -p cpu_info:::brand");
            BufferedReader buff2 = new BufferedReader(new InputStreamReader(cpu.getInputStream()));
            String out = buff2.readLine();
            if (out.length() > 34) {
                info[6] = out.substring(0, 31) + "...";
            } else {
                info[6] = out;
            }
            info[7] = "0";
            Process osProc = Runtime.getRuntime().exec("uname -nr"); // Use "uname -sr" for OS name + release (e.g., "SunOS 5.11")
            BufferedReader osBuff = new BufferedReader(new InputStreamReader(osProc.getInputStream()));
            info[0] = osBuff.readLine();
            Process gpuProc = Runtime.getRuntime().exec(new String[]{"sh", "-c",
                "scanpci 2>/dev/null | awk '/VGA|Display/{getline; gsub(/^[ \\t]+/, \"\"); print}' | paste -sd ', ' -"
            });
            BufferedReader gpuBuff = new BufferedReader(new InputStreamReader(gpuProc.getInputStream()));
            String solGpu = gpuBuff.readLine();
            info[9] = (solGpu == null || solGpu.trim().isEmpty()) ? "N/A" : solGpu.trim();
            info[10] = "https://oracle.com";
            info[12] = "N/A";

            Process pkgProc = Runtime.getRuntime().exec(new String[]{"sh", "-c", "echo \"$(pkginfo 2>/dev/null | wc -l) (pkginfo)\""});
            BufferedReader pkgBuff = new BufferedReader(new InputStreamReader(pkgProc.getInputStream()));
            info[13] = pkgBuff.readLine().trim();

            Process biosProc = Runtime.getRuntime().exec(new String[]{"sh", "-c", "smbios -t SMB_TYPE_BIOS 2>/dev/null | awk -F': ' '/Version String:/{print $2; exit}'"});
            BufferedReader biosBuff = new BufferedReader(new InputStreamReader(biosProc.getInputStream()));
            info[14] = biosBuff.readLine();

        } else {
            JOptionPane.showMessageDialog(main.this, "JFetch is only supported on linux, BSD and Solaris systems", "Unsupported OS", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
        MBeanServer mbeanserver = ManagementFactory.getPlatformMBeanServer();
        Object attribute = mbeanserver.getAttribute(new ObjectName("java.lang", "type", "OperatingSystem"), "TotalPhysicalMemorySize");
        double gb = (double) Long.parseLong(attribute.toString()) / 1024 / 1024 / 1024;
        info[5] = gb < 1 ? String.format("%.2fGB", gb) : ((int) Math.ceil(gb)) + "GB";
        File data = new File("/");
        int free = (int) Math.ceil((data.getUsableSpace() / (1024.0 * 1024 * 1024)));
        int total = (int) Math.ceil((data.getTotalSpace() / (1024.0 * 1024 * 1024)));
        int used = total - free;
        int percentUsed = (int) Math.round((used / (double) total) * 100);
        info[8] = String.valueOf(free) + "GB/" + String.valueOf(total) + "GB (" + percentUsed + "% full)";
        return info;

    }

    private void saveCheckboxStates() {
        prefs.putBoolean("show_osname", osname.isSelected());
        prefs.putBoolean("show_kernel", kernel.isSelected());
        prefs.putBoolean("show_host", host.isSelected());
        prefs.putBoolean("show_shell", shell.isSelected());
        prefs.putBoolean("show_scrres", scrres.isSelected());
        prefs.putBoolean("show_ram", ram.isSelected());
        prefs.putBoolean("show_cpu", cpu.isSelected());
        prefs.putBoolean("show_disk", disk.isSelected());
        prefs.putBoolean("show_variant", variant.isSelected());
        prefs.putBoolean("show_URL", URL.isSelected());
        prefs.putBoolean("show_DE", DE.isSelected());
        prefs.putBoolean("show_codename", codename.isSelected());
        prefs.putBoolean("show_pkg", pkg.isSelected());
        prefs.putBoolean("show_BIOSVer", BIOSVer.isSelected());
        prefs.putBoolean("show_detheme", detheme.isSelected());
        prefs.putBoolean("show_icontheme", icontheme.isSelected());
    }

    private void loadCheckboxStates() {
        // The second argument is the default state if no preference is saved yet
        osname.setSelected(prefs.getBoolean("show_osname", true));
        kernel.setSelected(prefs.getBoolean("show_kernel", true));
        host.setSelected(prefs.getBoolean("show_host", true));
        shell.setSelected(prefs.getBoolean("show_shell", true));
        scrres.setSelected(prefs.getBoolean("show_scrres", true));
        ram.setSelected(prefs.getBoolean("show_ram", true));
        cpu.setSelected(prefs.getBoolean("show_cpu", true));
        disk.setSelected(prefs.getBoolean("show_disk", true));

        variant.setSelected(prefs.getBoolean("show_variant", false));
        URL.setSelected(prefs.getBoolean("show_URL", false));
        DE.setSelected(prefs.getBoolean("show_DE", false));
        codename.setSelected(prefs.getBoolean("show_codename", false));
        pkg.setSelected(prefs.getBoolean("show_pkg", false));
        BIOSVer.setSelected(prefs.getBoolean("show_BIOSVer", false));
        detheme.setSelected(prefs.getBoolean("show_detheme", false));
        icontheme.setSelected(prefs.getBoolean("show_icontheme", false));
    }

    private void refreshContent() {
        Content.setText("<html>"
                + (osname.isSelected() ? line("OS:", sysInfo[0]) : "")
                + (kernel.isSelected() ? line("Kernel:", sysInfo[1]) : "")
                + (host.isSelected() ? line("Host:", sysInfo[2]) : "")
                + (shell.isSelected() ? line("Shell:", sysInfo[3]) : "")
                + (scrres.isSelected() ? line("Resolution:", sysInfo[4]) : "")
                + (ram.isSelected() ? line("RAM:", sysInfo[5]) : "")
                + (cpu.isSelected() ? line("CPU:", sysInfo[6]) : "")
                + (disk.isSelected() ? line("Disk:", sysInfo[8]) : "")
                + (variant.isSelected() ? line("GPU:", sysInfo[9]) : "")
                + (URL.isSelected() ? line("Distribution URL:", sysInfo[10]) : "")
                + (DE.isSelected() ? line("Desktop Environment:", sysInfo[11]) : "")
                + (codename.isSelected() ? line("Codename:", sysInfo[12]) : "")
                + (pkg.isSelected() ? line("System Packages:", sysInfo[13]) : "")
                + (BIOSVer.isSelected() ? line("BIOS Version:", sysInfo[14]) : "")
                + (detheme.isSelected() ? line("Theme:", sysInfo[15]) : "")
                + (icontheme.isSelected() ? line("Icon Theme:", sysInfo[16]) : "")
                + "</html>");
    }

    void fadeIntext(boolean islight) {

        if (islight == false) {
            AtomicInteger opmax = new AtomicInteger(242);
            new javax.swing.Timer(10, e -> {
                if (opmax.get() >= 20) {
                    opmax.addAndGet(-20);
                    //repaint();
                } else {
                    ((javax.swing.Timer) e.getSource()).stop();
                }
                Content.setForeground(new Color(opmax.get(), opmax.get(), opmax.get()));
            }).start();
        } else {
            AtomicInteger opmin = new AtomicInteger(34);
            new javax.swing.Timer(10, e -> {
                if (opmin.get() <= 240) {
                    opmin.addAndGet(20);

                } else {
                    ((javax.swing.Timer) e.getSource()).stop();
                }
                Content.setForeground(new Color(opmin.get(), opmin.get(), opmin.get()));
            }).start();
        }
    }

    private String escapeJson(String val) {
        if (val == null || val.trim().isEmpty()) {
            return "Non Existant";
        }
        return val.trim()
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "");
    }

    private String buildJsonOutput() {
        java.util.List<String> entries = new java.util.ArrayList<>();

        if (osname.isSelected()) {
            entries.add("  \"OS\": \"" + escapeJson(sysInfo[0]) + "\"");
        }
        if (kernel.isSelected()) {
            entries.add("  \"Kernel\": \"" + escapeJson(sysInfo[1]) + "\"");
        }
        if (host.isSelected()) {
            entries.add("  \"Host\": \"" + escapeJson(sysInfo[2]) + "\"");
        }
        if (shell.isSelected()) {
            entries.add("  \"Shell\": \"" + escapeJson(sysInfo[3]) + "\"");
        }
        if (scrres.isSelected()) {
            entries.add("  \"Resolution\": \"" + escapeJson(sysInfo[4]) + "\"");
        }
        if (ram.isSelected()) {
            entries.add("  \"RAM\": \"" + escapeJson(sysInfo[5]) + "\"");
        }
        if (cpu.isSelected()) {
            entries.add("  \"CPU\": \"" + escapeJson(sysInfo[6]) + "\"");
        }
        if (disk.isSelected()) {
            entries.add("  \"Disk\": \"" + escapeJson(sysInfo[8]) + "\"");
        }
        if (variant.isSelected()) {
            entries.add("  \"Variant ID\": \"" + escapeJson(sysInfo[9]) + "\"");
        }
        if (URL.isSelected()) {
            entries.add("  \"Distribution URL\": \"" + escapeJson(sysInfo[10]) + "\"");
        }
        if (DE.isSelected()) {
            entries.add("  \"Desktop Environment\": \"" + escapeJson(sysInfo[11]) + "\"");
        }
        if (codename.isSelected()) {
            entries.add("  \"Codename\": \"" + escapeJson(sysInfo[12]) + "\"");
        }
        if (pkg.isSelected()) {
            entries.add("  \"System Packages\": \"" + escapeJson(sysInfo[13]) + "\"");
        }
        if (BIOSVer.isSelected()) {
            entries.add("  \"BIOS Version\": \"" + escapeJson(sysInfo[14]) + "\"");
        }
        if (detheme.isSelected()) {
            entries.add("  \"Theme\": \"" + escapeJson(sysInfo[15]) + "\"");
        }
        if (icontheme.isSelected()) {
            entries.add("  \"Icon Theme\": \"" + escapeJson(sysInfo[16]) + "\"");
        }
        entries.add("  \"Boot Time (sec)\": \"" + escapeJson(sysInfo[7]) + "\"");

        return "{\n" + String.join(",\n", entries) + "\n}";
    }

    private BufferedImage buildFlexImage() {
        java.awt.Dimension contentPref = Content.getPreferredSize();
        int textX = 200;
        int textY = 15;
        int textW = 440;
        int textH = Math.max(210, contentPref.height);

        int width = 652;
        int bottomBarY = textY + textH + 20;
        int height = bottomBarY + Colorbar.getHeight() + 20;

        BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D g2 = img.createGraphics();
        g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(java.awt.RenderingHints.KEY_TEXT_ANTIALIASING, java.awt.RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // 1. Background (matches current theme)
        g2.setColor(getContentPane().getBackground());
        g2.fillRect(0, 0, width, height);

        // 2. Distro Logo on the left (same coordinates as jPanel2)
        if (logo.getIcon() != null) {
            logo.getIcon().paintIcon(this, g2, 20, 20);
        }

        // 3. Full Content Label (expanded vertically, no scrollbar)
        java.awt.Dimension oldSize = Content.getSize();
        Content.setSize(textW, textH);
        g2.translate(textX, textY);
        Content.paint(g2);
        g2.translate(-textX, -textY);
        Content.setSize(oldSize);

        // 4. Colorbar aligned below the text
        int cbX = 310;
        g2.translate(cbX, bottomBarY);
        Colorbar.paint(g2);
        g2.translate(-cbX, -bottomBarY);

        g2.dispose();
        return img;
    }

    public main(String[] args) throws ClassNotFoundException, InstantiationException, IllegalAccessException, UnsupportedLookAndFeelException, IOException, MalformedObjectNameException, MBeanException, AttributeNotFoundException, InstanceNotFoundException, ReflectionException, FontFormatException {

        initComponents();
        loadCheckboxStates();
        if (args.length > 0 && "-noani".equals(args[0])) {
            forbidani = true;
        }
        sysInfo = ReturnInfo();
        if (args.length > 0 && "-infodump".equals(args[0])) {
            this.hide();
            String json = buildJsonOutput();
            System.out.println("System Info:\n" + json);
            System.exit(0);
        }

        java.awt.Container content = jDialog1.getContentPane();

        /*
{PATH=/home/andyglaros/.local/bin:/home/andyglaros/bin:/usr/local/bin:/usr/bin:/bin, 
       IMSETTINGS_MODULE=none, INVOCATION_ID=d3e7699a9eff4cce8dbca61b9e1e867b, 
       GTK_ICON_THEME=breeze, 
       XAUTHORITY=/run/user/1000/xauth_RgjxGq, 
       HISTCONTROL=ignoredups, 
       XDG_DATA_DIRS=/home/andyglaros/.local/share/flatpak/exports/share:/var/lib/flatpak/exports/share:/usr/local/share:/usr/share, 
       GTK_THEME=Breeze, 
       KWIN_FORCE_SW_CURSOR=1, 
       DBUS_SESSION_BUS_ADDRESS=unix:path=/run/user/1000/bus, 
       XDG_ACTIVATION_TOKEN=kwin-46, XDG_CURRENT_DESKTOP=KDE, 
       JOURNAL_STREAM=12:24727, MAIL=/var/spool/mail/andyglaros, 
       MANAGERPIDFDID=24713, SESSION_MANAGER=local/unix:@/tmp/.ICE-unix/1717,unix/unix:/tmp/.ICE-unix/1717, 
       LOGNAME=andyglaros, PAM_KWALLET5_LOGIN=/run/user/1000/kwallet5.socket, 
       MANAGERPID=1445, PWD=/home/andyglaros, MAIN_WINDOW_DECORATIONS=native, 
       _JAVA_AWT_WM_NONREPARENTING=1, HISTTIMEFORMAT=%F %T , KWIN_GTK_NO_DECORATION=1,
       LANGUAGE=, KDE_SESSION_VERSION=6, XKB_DEFAULT_MODEL=pc105, LESSOPEN=||/usr/bin/lesspipe.sh %s, 
       SHELL=/bin/bash, STEAM_FRAME_FORCE_CLOSE=1, OLDPWD=/usr/lib/apache-netbeans, KDE_FULL_SESSION=true, ]
       SSH_ASKPASS=/usr/bin/ksshaskpass, DEBUGINFOD_IMA_CERT_PATH=/etc/keys/ima:, XDG_SESSION_PATH=/org/freedesktop/DisplayManager/Session1, D
       EBUGINFOD_URLS=ima:enforcing https://debuginfod.fedoraproject.org/ ima:ignore , IMSETTINGS_INTEGRATE_DESKTOP=yes, 
       SYSTEMD_EXEC_PID=1743, LS_COLORS=, XDG_SESSION_DESKTOP=KDE, SHLVL=0, KDE_APPLICATIONS_AS_SCOPE=1, QT_QPA_PLATFORM=wayland, 
       =c29tZSAyMDAwMDAgMjAwMDAwMAA=, J2D_PIXMAPS=shared, ICEAUTHORITY=/run/user/1000/iceauth_SZuGoy, HISTSIZE=1000, 
       MEMORY_PRESSURE_WATCH=/sys/fs/cgroup/user.slice/user-1000.slice/user@1000.service/session.slice/plasma-plasmashell.service/memory.pressure, TERM=dumb, KDE_SESSION_UID=1000, XDG_CONFIG_DIRS=/home/andyglaros/.config/kdedefaults:/etc/xdg:/usr/share/kde-settings/kde-profile/default/xdg, ticketapi=G1HIJQsNXBGPQTeZ0whkTlerRx4nW7PJ, XDG_SEAT_PATH=/org/freedesktop/DisplayManager/Seat0, LANG=en_GB.UTF-8, XDG_SESSION_ID=2, XDG_SESSION_TYPE=wayland, DISPLAY=:0, WAYLAND_DISPLAY=wayland-1, WEBKIT_DISABLE_DMABUF_RENDERER=1, XKB_DEFAULT_LAYOUT=us, _=/usr/lib/jvm/java-17-temurin-jdk/bin/java, XDG_SESSION_CLASS=user, GDK_BACKEND=x11, TA_USE_SYSTEM_DECORATIONS=1, GDK_CORE_DEVICE_EVENTS=1, DESKTOP_SESSION=/usr/share/wayland-sessions/plasma.desktop, USER=andyglaros, GTK_CSD=0, XDG_MENU_PREFIX=plasma-, XDG_SEAT=seat0, SSH_AUTH_SOCK=/run/user/1000/ssh-agent.socket, SDL_VIDEO_MINIMIZE_ON_FOCUS_LOSS=0, EDITOR=/usr/bin/nano, JBR_WAYLAND_DECORATIONS=0, QT_WAYLAND_RECONNECT=1, HOSTNAME=hp15s, QT_WAYLAND_DISABLE_WINDOWDECORATION=1, LD_PRELOAD=/usr/lib64/libgtk3-nocsd.so.0:, KDEDIRS=/usr, XDG_RUNTIME_DIR=/run/user/1000, XDG_VTNR=2, HOME=/home/andyglaros}
         */
        this.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentMoved(java.awt.event.ComponentEvent e) {
                if (jDialog1.isVisible()) {
                    jDialog1.setLocation(getLocation().x + (getWidth() / 4), getLocation().y + 45);
                }
            }
        });

        jScrollPane1.getViewport().setOpaque(false);
        jScrollPane1.setBorder(BorderFactory.createEmptyBorder());
        jScrollPane1.setViewportBorder(null);
        theme = prefs.getBoolean("isdark", false);
        javax.swing.JScrollBar vBar = jScrollPane1.getVerticalScrollBar();
        vBar.setOpaque(false);
        vBar.setUnitIncrement(16);
        vBar.setBorder(BorderFactory.createEmptyBorder(6, 0, 6, 0));
        vBar.setPreferredSize(new java.awt.Dimension(11, 0));
        vBar.setUI(new ThinScrollBarUI(theme ? new Color(255, 255, 255, 140) : new Color(0, 0, 0, 140)));

        getContentPane().setBackground(new Color(242, 242, 242));
        if (theme == true) {
            HoverEffect.setIcon(darkh);
            HoverEffect2.setIcon(darkh);
            HoverEffect3.setIcon(darkh);
            Colorbar.setBorder(BorderFactory.createLineBorder(Color.WHITE));
            Content.setForeground(Color.WHITE);
            uptime.setIcon(new ImageIcon(main.class.getResource("uptime-dark.png")));
            copy.setIcon(new ImageIcon(main.class.getResource("screenshot-dark.png")));
            uptime.setForeground(Color.white);
            getContentPane().setBackground(new Color(34, 34, 34));
            tbi.setIcon(light);
            edit.setIcon(new ImageIcon(main.class.getResource("edit-dark.png")));

        } else {
            HoverEffect.setIcon(lighth);
            HoverEffect2.setIcon(lighth);
            HoverEffect3.setIcon(lighth);
            Colorbar.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            Content.setForeground(Color.BLACK);
            uptime.setIcon(new ImageIcon(main.class.getResource("uptime.png")));
            copy.setIcon(new ImageIcon(main.class.getResource("screenshot-light.png")));
            uptime.setForeground(Color.black);
            getContentPane().setBackground(new Color(244, 244, 244));
            tbi.setIcon(dark);
            edit.setIcon(new ImageIcon(main.class.getResource("edit-light.png")));
        }
        if (forbidani == false) {
            Content.setForeground(getContentPane().getBackground());
        }

        this.setIconImage(new ImageIcon(main.class.getResource("icon.png")).getImage());
        this.setLocationRelativeTo(null);
        setDistroLogo();

        refreshContent();

        Content.setText("<html>"
                + (osname.isSelected() ? line("OS:", sysInfo[0]) : "")
                + (kernel.isSelected() ? line("Kernel:", sysInfo[1]) : "")
                + (host.isSelected() ? line("Host:", sysInfo[2]) : "")
                + (shell.isSelected() ? line("Shell:", sysInfo[3]) : "")
                + (scrres.isSelected() ? line("Resolution:", sysInfo[4]) : "")
                + (ram.isSelected() ? line("RAM:", sysInfo[5]) : "")
                + (cpu.isSelected() ? line("CPU:", sysInfo[6]) : "")
                + (disk.isSelected() ? line("Disk:", sysInfo[8]) : "")
                + (variant.isSelected() ? line("GPU:", sysInfo[9]) : "")
                + (URL.isSelected() ? line("Distribution URL:", sysInfo[10]) : "")
                + (DE.isSelected() ? line("Desktop Environment:", sysInfo[11]) : "")
                + (codename.isSelected() ? line("Codename:", sysInfo[12]) : "")
                + (pkg.isSelected() ? line("System Packages:", sysInfo[13]) : "")
                + (BIOSVer.isSelected() ? line("BIOS Version:", sysInfo[14]) : "")
                + (detheme.isSelected() ? line("Theme:", sysInfo[15]) : "")
                + (icontheme.isSelected() ? line("Icon Theme:", sysInfo[16]) : "")
                + "</html>");

        if (forbidani == false) {
            SwingUtilities.invokeLater(() -> fadeIntext(theme));
        }
        HoverEffect.hide();
        HoverEffect2.hide();
        HoverEffect3.hide();
        InputStream fontfile = main.class.getResourceAsStream("7seg.ttf");
        Font seg7ttf = Font.createFont(Font.TRUETYPE_FONT, fontfile).deriveFont(20f);
        GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont(seg7ttf);
        InputStream fontforC = main.class.getResourceAsStream("14seg.ttf");
        Font seg14ttf = Font.createFont(Font.TRUETYPE_FONT, fontforC).deriveFont(20f);
        GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont(seg14ttf);
        uptime.setFont(seg7ttf); // still set for layout sizing etc.
        var bootdur = (int) Math.round(Double.parseDouble(sysInfo[7].replaceAll("[^0-9.]", "")));
        if (forbidani == false) {
            Timer aniend = new Timer(310, new ActionListener() {
                int i = 0;

                @Override
                public void actionPerformed(ActionEvent e) {
                    if (String.valueOf(bootdur).startsWith("1")) {
                        uptime.setIconTextGap(-3); // tweak this as needed
                    } else {
                        uptime.setIconTextGap(9);
                    }
                    if (i <= 3) {
                        if (i % 2 == 1) {
                            uptime.setText("<html>"
                                    + "<span style='font-family:\"" + seg7ttf.getFontName() + "\"; font-size:20pt;'>"
                                    + bootdur + " 5E</span>"
                                    + "<span style='font-family:\"" + seg14ttf.getFontName() + "\"; font-size:20pt;'>C</span>"
                                    + "</html>");
                            uptime.repaint();
                        } else {
                            uptime.setText("");
                            uptime.repaint();
                        }
                        i++;

                    } else {
                        ((Timer) e.getSource()).stop();
                    }

                }
            });

            new Timer(50, new ActionListener() {
                int i = 0;

                @Override
                public void actionPerformed(ActionEvent e) {

                    if (sysInfo[7].equals("0")) {
                        uptime.setText("<html>"
                                + "<span style='font-family:\"" + "sans-serif" + "\"; font-size:14pt; font-weight:bold;'>"
                                + "&nbsp;Unavailable" + " </span>"
                                + "<span style='font-family:\"" + seg14ttf.getFontName() + "\"; font-size:20pt;'></span>"
                                + "</html>");
                        ((Timer) e.getSource()).stop();
                    } else {
                        if (i <= bootdur) {
                            if (String.valueOf(i).startsWith("1")) {
                                uptime.setIconTextGap(-3); // tweak this as needed
                            } else {
                                uptime.setIconTextGap(9);
                            }
                            uptime.setText("<html>"
                                    + "<span style='font-family:\"" + seg7ttf.getFontName() + "\"; font-size:20pt;'>"
                                    + i + " 5E</span>"
                                    + "<span style='font-family:\"" + seg14ttf.getFontName() + "\"; font-size:20pt;'>C</span>"
                                    + "</html>");
                            uptime.repaint();
                            if (bootdur <= 24) {
                                i++;
                            } else if (bootdur > 24 && bootdur < 40) {
                                i += 2;
                            } else if (bootdur > 40 && bootdur < 60) {
                                i += 5;
                            } else {
                                i = bootdur;
                            }

                        } else {
                            aniend.start();

                            ((Timer) e.getSource()).stop();
                        }
                    }

                }

            }).start();
        } else {
            // No animation: show final boot duration instantly
            if (String.valueOf(bootdur).startsWith("1")) {
                uptime.setIconTextGap(-3);
            } else {
                uptime.setIconTextGap(9);
            }

            uptime.setText("<html>"
                    + "<span style='font-family:\"" + seg7ttf.getFontName() + "\"; font-size:20pt;'>"
                    + bootdur + " 5E</span>"
                    + "<span style='font-family:\"" + seg14ttf.getFontName() + "\"; font-size:20pt;'>C</span>"
                    + "</html>");
        }

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jDialog1 = new javax.swing.JDialog();
        variant = new javax.swing.JCheckBox();
        URL = new javax.swing.JCheckBox();
        DE = new javax.swing.JCheckBox();
        codename = new javax.swing.JCheckBox();
        pkg = new javax.swing.JCheckBox();
        BIOSVer = new javax.swing.JCheckBox();
        osname = new javax.swing.JCheckBox();
        kernel = new javax.swing.JCheckBox();
        host = new javax.swing.JCheckBox();
        shell = new javax.swing.JCheckBox();
        scrres = new javax.swing.JCheckBox();
        ram = new javax.swing.JCheckBox();
        cpu = new javax.swing.JCheckBox();
        disk = new javax.swing.JCheckBox();
        detheme = new javax.swing.JCheckBox();
        applybnt = new javax.swing.JLabel();
        icontheme = new javax.swing.JCheckBox();
        resetbnt = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        copy = new javax.swing.JLabel();
        HoverEffect2 = new javax.swing.JLabel();
        Colorbar = new javax.swing.JLabel();
        uptime = new javax.swing.JLabel();
        separator = new javax.swing.JLabel();
        edit = new javax.swing.JLabel();
        HoverEffect3 = new javax.swing.JLabel();
        tbi = new javax.swing.JLabel();
        HoverEffect = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        logo = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        Content = new javax.swing.JLabel();

        jDialog1.setTitle("Select display properties");
        jDialog1.setModal(true);
        jDialog1.setResizable(false);
        jDialog1.setSize(new java.awt.Dimension(380, 338));
        jDialog1.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                jDialog1MouseMoved(evt);
            }
        });

        variant.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        variant.setText("GPU");
        variant.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light.png"))); // NOI18N
        variant.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light-hov.png"))); // NOI18N
        variant.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N
        variant.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N

        URL.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        URL.setText("Distribution URL");
        URL.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light.png"))); // NOI18N
        URL.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light-hov.png"))); // NOI18N
        URL.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N
        URL.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N

        DE.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        DE.setText("Desktop Environment");
        DE.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light.png"))); // NOI18N
        DE.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light-hov.png"))); // NOI18N
        DE.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N
        DE.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N

        codename.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        codename.setText("Codename");
        codename.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light.png"))); // NOI18N
        codename.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light-hov.png"))); // NOI18N
        codename.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N
        codename.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N

        pkg.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        pkg.setText("System Packages");
        pkg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light.png"))); // NOI18N
        pkg.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light-hov.png"))); // NOI18N
        pkg.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N
        pkg.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N

        BIOSVer.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        BIOSVer.setText("BIOS Version");
        BIOSVer.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light.png"))); // NOI18N
        BIOSVer.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light-hov.png"))); // NOI18N
        BIOSVer.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N
        BIOSVer.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N

        osname.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        osname.setSelected(true);
        osname.setText("OS Name");
        osname.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light.png"))); // NOI18N
        osname.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light-hov.png"))); // NOI18N
        osname.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N
        osname.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N

        kernel.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        kernel.setSelected(true);
        kernel.setText("Kernel");
        kernel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light.png"))); // NOI18N
        kernel.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light-hov.png"))); // NOI18N
        kernel.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N
        kernel.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N

        host.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        host.setSelected(true);
        host.setText("Host");
        host.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light.png"))); // NOI18N
        host.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light-hov.png"))); // NOI18N
        host.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N
        host.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N

        shell.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        shell.setSelected(true);
        shell.setText("Shell");
        shell.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light.png"))); // NOI18N
        shell.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light-hov.png"))); // NOI18N
        shell.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N
        shell.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N

        scrres.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        scrres.setSelected(true);
        scrres.setText("Screen Resolution");
        scrres.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light.png"))); // NOI18N
        scrres.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light-hov.png"))); // NOI18N
        scrres.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N
        scrres.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N

        ram.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        ram.setSelected(true);
        ram.setText("RAM total");
        ram.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light.png"))); // NOI18N
        ram.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light-hov.png"))); // NOI18N
        ram.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N
        ram.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N

        cpu.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        cpu.setSelected(true);
        cpu.setText("CPU");
        cpu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light.png"))); // NOI18N
        cpu.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light-hov.png"))); // NOI18N
        cpu.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N
        cpu.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N

        disk.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        disk.setSelected(true);
        disk.setText("Disk");
        disk.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light.png"))); // NOI18N
        disk.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light-hov.png"))); // NOI18N
        disk.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N
        disk.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N

        detheme.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        detheme.setText("Theme");
        detheme.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light.png"))); // NOI18N
        detheme.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light-hov.png"))); // NOI18N
        detheme.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N
        detheme.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N

        applybnt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/applylight.png"))); // NOI18N
        applybnt.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        applybnt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                applybntMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                applybntMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                applybntMouseExited(evt);
            }
        });

        icontheme.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        icontheme.setText("Icon Theme");
        icontheme.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light.png"))); // NOI18N
        icontheme.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/unchecked-light-hov.png"))); // NOI18N
        icontheme.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N
        icontheme.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/checked-light.png"))); // NOI18N

        resetbnt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/resetlight.png"))); // NOI18N
        resetbnt.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        resetbnt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                resetbntMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                resetbntMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                resetbntMouseExited(evt);
            }
        });

        javax.swing.GroupLayout jDialog1Layout = new javax.swing.GroupLayout(jDialog1.getContentPane());
        jDialog1.getContentPane().setLayout(jDialog1Layout);
        jDialog1Layout.setHorizontalGroup(
            jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jDialog1Layout.createSequentialGroup()
                .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jDialog1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(osname)
                            .addComponent(kernel)
                            .addComponent(host)
                            .addComponent(shell)
                            .addComponent(scrres)
                            .addComponent(ram)
                            .addComponent(cpu)
                            .addComponent(disk))
                        .addGap(39, 39, 39)
                        .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(icontheme, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(detheme, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(BIOSVer)
                            .addComponent(pkg)
                            .addComponent(DE)
                            .addComponent(codename)
                            .addComponent(URL)
                            .addComponent(variant)))
                    .addGroup(jDialog1Layout.createSequentialGroup()
                        .addGap(66, 66, 66)
                        .addComponent(applybnt)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(resetbnt)))
                .addContainerGap(14, Short.MAX_VALUE))
        );
        jDialog1Layout.setVerticalGroup(
            jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jDialog1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(osname)
                    .addComponent(variant))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(kernel)
                    .addComponent(URL))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(host)
                    .addComponent(codename))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(shell)
                    .addComponent(DE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(scrres)
                    .addComponent(pkg))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ram)
                    .addComponent(BIOSVer))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cpu)
                    .addComponent(detheme))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(disk)
                    .addComponent(icontheme))
                .addGap(30, 30, 30)
                .addGroup(jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(applybnt, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(resetbnt, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Quick Fetch");
        setBackground(new java.awt.Color(51, 51, 51));
        setLocation(new java.awt.Point(50, 50));
        setLocationByPlatform(true);
        setMinimumSize(new java.awt.Dimension(624, 403));
        setResizable(false);
        addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                formMouseMoved(evt);
            }
        });

        jPanel1.setMinimumSize(new java.awt.Dimension(0, 71));
        jPanel1.setOpaque(false);
        jPanel1.setLayout(null);

        copy.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        copy.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/screenshot-light.png"))); // NOI18N
        copy.setToolTipText("Copy results");
        copy.setDoubleBuffered(true);
        copy.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                copyMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                copyMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                copyMouseExited(evt);
            }
        });
        jPanel1.add(copy);
        copy.setBounds(60, 15, 40, 40);

        HoverEffect2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/hoverlight.png"))); // NOI18N
        jPanel1.add(HoverEffect2);
        HoverEffect2.setBounds(60, 15, 40, 40);

        Colorbar.setFont(new java.awt.Font("Serif", 1, 18)); // NOI18N
        Colorbar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Colorbar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/colorbar.png"))); // NOI18N
        Colorbar.setToolTipText("");
        Colorbar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        Colorbar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jPanel1.add(Colorbar);
        Colorbar.setBounds(310, 14, 330, 41);

        uptime.setFont(new java.awt.Font("DS-Digital", 0, 27)); // NOI18N
        uptime.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        uptime.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/uptime.png"))); // NOI18N
        uptime.setText("-- SEC");
        uptime.setToolTipText("Boot time");
        uptime.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                uptimeMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                uptimeMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                uptimeMouseExited(evt);
            }
        });
        jPanel1.add(uptime);
        uptime.setBounds(170, 14, 230, 40);

        separator.setFont(new java.awt.Font("Inter Light", 0, 24)); // NOI18N
        separator.setForeground(new java.awt.Color(153, 153, 153));
        separator.setText("|");
        jPanel1.add(separator);
        separator.setBounds(150, 10, 50, 40);

        edit.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        edit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/edit-light.png"))); // NOI18N
        edit.setToolTipText("Copy results");
        edit.setDoubleBuffered(true);
        edit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                editMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                editMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                editMouseExited(evt);
            }
        });
        jPanel1.add(edit);
        edit.setBounds(100, 15, 40, 40);

        HoverEffect3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/hoverlight.png"))); // NOI18N
        jPanel1.add(HoverEffect3);
        HoverEffect3.setBounds(100, 15, 40, 40);

        tbi.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        tbi.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/dark.png"))); // NOI18N
        tbi.setToolTipText("Theme toggle");
        tbi.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbiMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                tbiMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                tbiMouseExited(evt);
            }
        });
        jPanel1.add(tbi);
        tbi.setBounds(20, 15, 40, 40);

        HoverEffect.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/hoverlight.png"))); // NOI18N
        jPanel1.add(HoverEffect);
        HoverEffect.setBounds(20, 15, 40, 40);

        jPanel2.setMinimumSize(new java.awt.Dimension(615, 271));
        jPanel2.setOpaque(false);
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/quickfetch/linux.png"))); // NOI18N
        jPanel2.add(logo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 190, 190));

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane1.setBorder(null);
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setOpaque(false);

        Content.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        Content.setText("Please wait...");
        Content.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jScrollPane1.setViewportView(Content);

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 10, 440, 280));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 652, Short.MAX_VALUE)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 298, Short.MAX_VALUE)
                .addGap(15, 15, 15)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void uptimeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_uptimeMouseEntered

    }//GEN-LAST:event_uptimeMouseEntered

    private void uptimeMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_uptimeMouseExited

    }//GEN-LAST:event_uptimeMouseExited

    private void uptimeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_uptimeMouseClicked

    }//GEN-LAST:event_uptimeMouseClicked

    private void tbiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbiMouseClicked
        if (forbidani == false) {
            if (!repeatlock && theme == false) {
                AtomicInteger opmax = new AtomicInteger(242);
                repeatlock = true;
                HoverEffect.setIcon(darkh);
                HoverEffect2.setIcon(darkh);
                tbi.setIcon(gray);
                new javax.swing.Timer(10, e -> {
                    if (opmax.get() < 210) {
                        tbi.setIcon(light);
                    }
                    if (opmax.get() > 36) {
                        opmax.addAndGet(-4);
                        repaint();
                    } else {
                        ((javax.swing.Timer) e.getSource()).stop();
                        theme = true;
                        repeatlock = false;

                    }

                    prefs.putBoolean("isdark", true);
                    Colorbar.setBorder(BorderFactory.createLineBorder(Color.WHITE));
                    Content.setForeground(Color.WHITE);
                    uptime.setIcon(new ImageIcon(main.class.getResource("uptime-dark.png")));
                    copy.setIcon(new ImageIcon(main.class.getResource("screenshot-dark.png")));
                    uptime.setForeground(Color.white);
                    HoverEffect3.setIcon(darkh);
                    jScrollPane1.getVerticalScrollBar().setUI(new ThinScrollBarUI(new Color(255, 255, 255, 140)));

                    edit.setIcon(new ImageIcon(main.class.getResource("edit-dark.png")));
                    getContentPane().setBackground(new Color(opmax.get(), opmax.get(), opmax.get()));

                }).start();
            } else if (!repeatlock && theme == true) {
                AtomicInteger opmax = new AtomicInteger(36);
                repeatlock = true;
                HoverEffect.setIcon(lighth);
                HoverEffect2.setIcon(lighth);
                tbi.setIcon(gray);
                new javax.swing.Timer(10, e -> {
                    if (opmax.get() > 66) {
                        tbi.setIcon(dark);
                    }
                    if (opmax.get() < 242) {
                        opmax.addAndGet(4);
                        repaint();
                    } else {
                        ((javax.swing.Timer) e.getSource()).stop();
                        theme = false;
                        repeatlock = false;

                    }

                    prefs.putBoolean("isdark", false);
                    Colorbar.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                    Content.setForeground(Color.BLACK);
                    uptime.setIcon(new ImageIcon(main.class.getResource("uptime.png")));
                    copy.setIcon(new ImageIcon(main.class.getResource("screenshot-light.png")));
                    uptime.setForeground(Color.black);
                    HoverEffect3.setIcon(lighth);
                    edit.setIcon(new ImageIcon(main.class.getResource("edit-light.png")));
                    jScrollPane1.getVerticalScrollBar().setUI(new ThinScrollBarUI(new Color(0, 0, 0, 140)));

                    getContentPane().setBackground(new Color(opmax.get(), opmax.get(), opmax.get()));

                }).start();
            }
        } else {
            if (theme == false) {
                HoverEffect.setIcon(darkh);
                HoverEffect2.setIcon(darkh);
                HoverEffect3.setIcon(darkh);
                prefs.putBoolean("isdark", true);
                Colorbar.setBorder(BorderFactory.createLineBorder(Color.WHITE));
                Content.setForeground(Color.WHITE);
                uptime.setIcon(new ImageIcon(main.class.getResource("uptime-dark.png")));
                copy.setIcon(new ImageIcon(main.class.getResource("screenshot-dark.png")));
                edit.setIcon(new ImageIcon(main.class.getResource("edit-dark.png")));
                uptime.setForeground(Color.white);
                theme = true;
                tbi.setIcon(light);
                getContentPane().setBackground(new Color(34, 34, 34));

            } else {
                HoverEffect.setIcon(lighth);
                HoverEffect2.setIcon(lighth);
                HoverEffect3.setIcon(lighth);
                tbi.setIcon(dark);
                prefs.putBoolean("isdark", false);
                Colorbar.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                Content.setForeground(Color.BLACK);
                uptime.setIcon(new ImageIcon(main.class.getResource("uptime.png")));
                edit.setIcon(new ImageIcon(main.class.getResource("edit-light.png")));
                copy.setIcon(new ImageIcon(main.class.getResource("screenshot-light.png")));
                uptime.setForeground(Color.black);
                theme = false;
                getContentPane().setBackground(new Color(244, 244, 244));

            }
        }
    }//GEN-LAST:event_tbiMouseClicked

    private void tbiMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbiMouseEntered
        HoverEffect.show();
    }//GEN-LAST:event_tbiMouseEntered

    private void tbiMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbiMouseExited
        HoverEffect.hide();
    }//GEN-LAST:event_tbiMouseExited

    private void editMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_editMouseClicked
        jDialog1.getContentPane().setBackground(this.getContentPane().getBackground());
        HoverEffect3.hide();
        Color textColor = theme ? Color.WHITE : Color.BLACK;
        for (java.awt.Component comp : jDialog1.getContentPane().getComponents()) {
            if (comp instanceof javax.swing.JCheckBox) {
                comp.setForeground(textColor);
            }
        }
        jDialog1.setIconImage(new ImageIcon(main.class.getResource("dialog.png")).getImage());
        if (theme == true) { // Dark theme
            applybnt.setIcon(new ImageIcon(main.class.getResource("applydark.png")));
            resetbnt.setIcon(new ImageIcon(main.class.getResource("resetdark.png")));

            for (java.awt.Component comp : jDialog1.getContentPane().getComponents()) {
                if (comp instanceof javax.swing.JCheckBox) {
                    javax.swing.JCheckBox cb = (javax.swing.JCheckBox) comp;
                    cb.setIcon(new ImageIcon(main.class.getResource("unchecked-dark.png")));
                    cb.setRolloverIcon(new ImageIcon(main.class.getResource("unchecked-dark-hov.png")));
                    cb.setRolloverEnabled(true);
                    cb.setFocusPainted(false);
                    cb.setOpaque(false);
                    cb.setIconTextGap(9);
                }
            }
        } else {             // Light theme
            applybnt.setIcon(new ImageIcon(main.class.getResource("applylight.png")));
            resetbnt.setIcon(new ImageIcon(main.class.getResource("resetlight.png")));
            for (java.awt.Component comp : jDialog1.getContentPane().getComponents()) {
                if (comp instanceof javax.swing.JCheckBox) {
                    javax.swing.JCheckBox cb = (javax.swing.JCheckBox) comp;
                    cb.setIcon(new ImageIcon(main.class.getResource("unchecked-light.png")));
                    cb.setRolloverIcon(new ImageIcon(main.class.getResource("unchecked-light-hov.png")));
                    cb.setRolloverEnabled(true);
                    cb.setFocusPainted(false);
                    cb.setOpaque(false);
                    cb.setIconTextGap(9);
                }
            }
        }

        jDialog1.pack();
        jDialog1.setLocation(this.getLocation().x + (this.getWidth() / 4), this.getLocation().y + 45);
        // 2. Open the modal dialog LAST
        jDialog1.setVisible(true);


    }//GEN-LAST:event_editMouseClicked

    private void editMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_editMouseEntered
        HoverEffect3.show();
    }//GEN-LAST:event_editMouseEntered

    private void editMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_editMouseExited
        HoverEffect3.hide();
    }//GEN-LAST:event_editMouseExited

    private void copyMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_copyMouseExited
        HoverEffect2.hide();
    }//GEN-LAST:event_copyMouseExited

    private void copyMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_copyMouseEntered
        HoverEffect2.show();
    }//GEN-LAST:event_copyMouseEntered

    private void copyMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_copyMouseClicked
        if (theme == false) {
            ConfigurePictureBoxWH(copy, "check-light.png", "SMOOTH", 19, 19, true);
        } else {
            ConfigurePictureBoxWH(copy, "check-dark.png", "SMOOTH", 19, 19, true);
        }
        if (forbidani == false) {
            JAnimator chekani = new JAnimator(copy, 30, 0, JAnimator.AnimationType.ZOOM, true);
            chekani.playIn();
        } else {
            copy.setVisible(true);
        }
        BufferedImage buff = buildFlexImage();
        Transferable imgsel = new Transferable() {
            private final Image img = buff;

            @Override
            public DataFlavor[] getTransferDataFlavors() {
                return new DataFlavor[]{DataFlavor.imageFlavor};
            }

            @Override
            public boolean isDataFlavorSupported(DataFlavor flavor) {
                return DataFlavor.imageFlavor.equals(flavor);
            }

            @Override
            public Object getTransferData(DataFlavor flavor) throws UnsupportedFlavorException {
                if (!isDataFlavorSupported(flavor)) {
                    throw new UnsupportedFlavorException(flavor);
                }
                return img;
            }
        };
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(imgsel, null);

        boolean notified = false;
        if (!System.getProperty("os.name").toLowerCase().contains("linux") && SystemTray.isSupported()) {
            try {
                SystemTray tray = SystemTray.getSystemTray();
                Image trayImg = new ImageIcon(main.class.getResource("icon.png")).getImage();
                TrayIcon trayicon = new TrayIcon(trayImg, "JFetch");
                trayicon.setImageAutoSize(true);
                tray.add(trayicon);
                trayicon.displayMessage("Specs screenshot taken", "Your screenshot of this window is taken. You can officially now flex on forums or share it!", TrayIcon.MessageType.INFO);
                notified = true;
            } catch (AWTException ex) {
                // Fall back to notify-send below
            }
        }

        if (!notified) {
            try {
                Runtime.getRuntime().exec(new String[]{
                    "notify-send", "-a", "Quick Fetch", "Specs screenshot taken", "Your screenshot of this window is taken. You can officially now flex on forums or share it!"
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        new Thread(() -> {
            try {
                Thread.sleep(1100);
            } catch (InterruptedException ex) {
                Logger.getLogger(main.class.getName()).log(Level.SEVERE, null, ex);
            }
            SwingUtilities.invokeLater(() -> {
                if (theme == false) {
                    ConfigurePictureBoxWH(copy, "screenshot-light.png", "SMOOTH", 28, 28, true);
                } else {
                    ConfigurePictureBoxWH(copy, "screenshot-dark.png", "SMOOTH", 28, 28, true);
                }
            });
        }).start();

    }//GEN-LAST:event_copyMouseClicked

    private void applybntMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_applybntMouseEntered
        if (theme == true) {
            applybnt.setIcon(new ImageIcon(main.class.getResource("applydark-hov.png")));
        } else {
            applybnt.setIcon(new ImageIcon(main.class.getResource("applylight-hov.png")));
        }
    }//GEN-LAST:event_applybntMouseEntered

    private void applybntMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_applybntMouseExited
        if (theme == true) {
            applybnt.setIcon(new ImageIcon(main.class.getResource("applydark.png")));
        } else {
            applybnt.setIcon(new ImageIcon(main.class.getResource("applylight.png")));
        }
    }//GEN-LAST:event_applybntMouseExited

    private void resetbntMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_resetbntMouseExited
        if (theme == true) {
            resetbnt.setIcon(new ImageIcon(main.class.getResource("resetdark.png")));
        } else {
            resetbnt.setIcon(new ImageIcon(main.class.getResource("resetlight.png")));
        }
    }//GEN-LAST:event_resetbntMouseExited

    private void resetbntMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_resetbntMouseEntered
        if (theme == true) {
            resetbnt.setIcon(new ImageIcon(main.class.getResource("resetdark-hov.png")));
        } else {
            resetbnt.setIcon(new ImageIcon(main.class.getResource("resetlight-hov.png")));
        }
    }//GEN-LAST:event_resetbntMouseEntered

    private void jDialog1MouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jDialog1MouseMoved

    }//GEN-LAST:event_jDialog1MouseMoved

    private void formMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMouseMoved

    }//GEN-LAST:event_formMouseMoved

    private void applybntMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_applybntMouseClicked
        Toolkit.getDefaultToolkit().beep();
        saveCheckboxStates();
        refreshContent();
        jDialog1.dispose();
    }//GEN-LAST:event_applybntMouseClicked

    private void resetbntMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_resetbntMouseClicked
        variant.setSelected(false);
        URL.setSelected(false);
        DE.setSelected(false);
        codename.setSelected(false);
        pkg.setSelected(false);
        BIOSVer.setSelected(false);
        detheme.setSelected(false);
        icontheme.setSelected(false);
        saveCheckboxStates();
        refreshContent();
        Toolkit.getDefaultToolkit().beep();
    }//GEN-LAST:event_resetbntMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    new main(args).setVisible(true);
                } catch (ClassNotFoundException ex) {
                    Logger.getLogger(main.class.getName()).log(Level.SEVERE, null, ex);
                } catch (InstantiationException ex) {
                    Logger.getLogger(main.class.getName()).log(Level.SEVERE, null, ex);
                } catch (IllegalAccessException ex) {
                    Logger.getLogger(main.class.getName()).log(Level.SEVERE, null, ex);
                } catch (UnsupportedLookAndFeelException ex) {
                    Logger.getLogger(main.class.getName()).log(Level.SEVERE, null, ex);
                } catch (IOException ex) {
                    Logger.getLogger(main.class.getName()).log(Level.SEVERE, null, ex);
                } catch (MalformedObjectNameException ex) {
                    Logger.getLogger(main.class.getName()).log(Level.SEVERE, null, ex);
                } catch (MBeanException ex) {
                    Logger.getLogger(main.class.getName()).log(Level.SEVERE, null, ex);
                } catch (AttributeNotFoundException ex) {
                    Logger.getLogger(main.class.getName()).log(Level.SEVERE, null, ex);
                } catch (InstanceNotFoundException ex) {
                    Logger.getLogger(main.class.getName()).log(Level.SEVERE, null, ex);
                } catch (ReflectionException ex) {
                    Logger.getLogger(main.class.getName()).log(Level.SEVERE, null, ex);
                } catch (FontFormatException ex) {
                    Logger.getLogger(main.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });
    }

    private static class ThinScrollBarUI extends javax.swing.plaf.basic.BasicScrollBarUI {

        private final Color thumbColor;

        public ThinScrollBarUI(Color thumbColor) {
            this.thumbColor = thumbColor;
        }

        @Override
        protected void configureScrollBarColors() {
            this.trackColor = new Color(0, 0, 0, 0);
        }

        @Override
        protected javax.swing.JButton createDecreaseButton(int orientation) {
            return createZeroButton();
        }

        @Override
        protected javax.swing.JButton createIncreaseButton(int orientation) {
            return createZeroButton();
        }

        private javax.swing.JButton createZeroButton() {
            javax.swing.JButton btn = new javax.swing.JButton();
            btn.setPreferredSize(new java.awt.Dimension(0, 0));
            btn.setMinimumSize(new java.awt.Dimension(0, 0));
            btn.setMaximumSize(new java.awt.Dimension(0, 0));
            return btn;
        }

        @Override
        protected void paintTrack(java.awt.Graphics g, javax.swing.JComponent c, java.awt.Rectangle trackBounds) {
        }

        @Override
        protected void paintThumb(java.awt.Graphics g, javax.swing.JComponent c, java.awt.Rectangle thumbBounds) {
            if (thumbBounds.isEmpty() || !scrollbar.isEnabled()) {
                return;
            }
            java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
            g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(thumbColor);

            int width = 6; // Thicker bar
            int x = thumbBounds.x + (thumbBounds.width - width) / 2;
            int y = thumbBounds.y + 4; // Padding so top round corner isn't cut
            int height = Math.max(width, thumbBounds.height - 8); // Padding for bottom round corner

            g2.fillRoundRect(x, y, width, height, width, width);
            g2.dispose();
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JCheckBox BIOSVer;
    private javax.swing.JLabel Colorbar;
    private javax.swing.JLabel Content;
    private javax.swing.JCheckBox DE;
    private javax.swing.JLabel HoverEffect;
    private javax.swing.JLabel HoverEffect2;
    private javax.swing.JLabel HoverEffect3;
    private javax.swing.JCheckBox URL;
    private javax.swing.JLabel applybnt;
    private javax.swing.JCheckBox codename;
    private javax.swing.JLabel copy;
    private javax.swing.JCheckBox cpu;
    private javax.swing.JCheckBox detheme;
    private javax.swing.JCheckBox disk;
    private javax.swing.JLabel edit;
    private javax.swing.JCheckBox host;
    private javax.swing.JCheckBox icontheme;
    private javax.swing.JDialog jDialog1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JCheckBox kernel;
    private javax.swing.JLabel logo;
    private javax.swing.JCheckBox osname;
    private javax.swing.JCheckBox pkg;
    private javax.swing.JCheckBox ram;
    private javax.swing.JLabel resetbnt;
    private javax.swing.JCheckBox scrres;
    private javax.swing.JLabel separator;
    private javax.swing.JCheckBox shell;
    private javax.swing.JLabel tbi;
    private javax.swing.JLabel uptime;
    private javax.swing.JCheckBox variant;
    // End of variables declaration//GEN-END:variables
}
