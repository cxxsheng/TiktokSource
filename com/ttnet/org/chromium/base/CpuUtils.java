package com.ttnet.org.chromium.base;

import android.text.TextUtils;
import com.ttnet.org.chromium.base.CpuUtils;
import java.io.File;
import java.io.FileFilter;

/* loaded from: classes3.dex */
public class CpuUtils {
    public static int sCpuCores;
    public static boolean sInitialized;
    public static String TAG = "CpuUtils";
    public static String sCpuInfoPath = "/proc/cpuinfo";
    public static String sCpuPossiblePath = "/sys/devices/system/cpu/possible";
    public static String sCpuPresentPath = "/sys/devices/system/cpu/present";
    public static String sCpuDirectory = "/sys/devices/system/cpu/";
    public static String sCpuModelTitle = "Hardware";
    public static String sCpuVendorTag = "vendor";
    public static String sModel = "unknown";
    public static final Object sModelLock = new Object();
    public static final Object sCpuCoresLock = new Object();
    public static final FileFilter CPU_FILTER = new FileFilter() { // from class: X.0HIo
        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            return CpuUtils.lambda$static$0(file);
        }
    };

    public static String getCPUCores() {
        String strValueOf;
        synchronized (sCpuCoresLock) {
            strValueOf = String.valueOf(sCpuCores);
        }
        return strValueOf;
    }

    public static String getCPUModel() {
        String str;
        synchronized (sModelLock) {
            str = sModel;
        }
        return str;
    }

    public static boolean fetchCPUCores() {
        if (!fetchCoresFromFile(sCpuPossiblePath) && !fetchCoresFromFile(sCpuPresentPath) && !fetchCoresFromFileList()) {
            return false;
        }
        return true;
    }

    public static boolean fetchCoresFromFileList() {
        File[] fileArrListFiles = new File(sCpuDirectory).listFiles(CPU_FILTER);
        if (fileArrListFiles != null) {
            synchronized (sCpuCoresLock) {
                sCpuCores = fileArrListFiles.length;
            }
            return true;
        }
        return false;
    }

    public static void initialize() {
        if (sInitialized) {
            return;
        }
        if (!fetchCPUModel() && !fetchCPUCores()) {
            return;
        }
        sInitialized = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        r4 = r1.substring(r1.indexOf(58) + 1).trim();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r4 == null) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
    
        if (r4.contains(com.ttnet.org.chromium.base.CpuUtils.sCpuVendorTag) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003e, code lost:
    
        r4 = r4.substring((r4.indexOf(com.ttnet.org.chromium.base.CpuUtils.sCpuVendorTag) + com.ttnet.org.chromium.base.CpuUtils.sCpuVendorTag.length()) + 1).trim();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
    
        if (r4 == null) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
    
        r1 = com.ttnet.org.chromium.base.CpuUtils.sModelLock;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
    
        monitor-enter(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005a, code lost:
    
        com.ttnet.org.chromium.base.CpuUtils.sModel = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
    
        monitor-exit(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean fetchCPUModel() throws java.lang.Throwable {
        /*
            r4 = 0
            java.io.FileReader r3 = new java.io.FileReader     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> L9b
            java.lang.String r0 = com.ttnet.org.chromium.base.CpuUtils.sCpuInfoPath     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> L9b
            r3.<init>(r0)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> L9b
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> L94
            r2.<init>(r3)     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> L94
        Ld:
            java.lang.String r1 = r2.readLine()     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7d
            r5 = 1
            if (r1 == 0) goto L61
            java.lang.String r0 = com.ttnet.org.chromium.base.CpuUtils.sCpuModelTitle     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7d
            boolean r0 = r1.contains(r0)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7d
            if (r0 == 0) goto Ld
            java.lang.String r0 = ":"
            boolean r0 = r1.contains(r0)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7d
            if (r0 == 0) goto Ld
            r0 = 58
            int r0 = r1.indexOf(r0)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7d
            int r0 = r0 + 1
            java.lang.String r0 = r1.substring(r0)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7d
            java.lang.String r4 = r0.trim()     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7d
            if (r4 == 0) goto L61
            java.lang.String r0 = com.ttnet.org.chromium.base.CpuUtils.sCpuVendorTag     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7d
            boolean r0 = r4.contains(r0)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7d
            if (r0 == 0) goto L57
            java.lang.String r0 = com.ttnet.org.chromium.base.CpuUtils.sCpuVendorTag     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7d
            int r1 = r4.indexOf(r0)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7d
            java.lang.String r0 = com.ttnet.org.chromium.base.CpuUtils.sCpuVendorTag     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7d
            int r0 = r0.length()     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7d
            int r1 = r1 + r0
            int r0 = r1 + 1
            java.lang.String r0 = r4.substring(r0)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7d
            java.lang.String r4 = r0.trim()     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L7d
            if (r4 == 0) goto L61
        L57:
            java.lang.Object r1 = com.ttnet.org.chromium.base.CpuUtils.sModelLock
            monitor-enter(r1)
            com.ttnet.org.chromium.base.CpuUtils.sModel = r4     // Catch: java.lang.Throwable -> L5e
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5e
            goto L61
        L5e:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5e
            throw r0
        L61:
            r2.close()     // Catch: java.lang.Exception -> L64
        L64:
            r3.close()     // Catch: java.lang.Exception -> L67
        L67:
            return r5
        L68:
            r0 = move-exception
            if (r4 == 0) goto L75
            java.lang.Object r1 = com.ttnet.org.chromium.base.CpuUtils.sModelLock
            monitor-enter(r1)
            com.ttnet.org.chromium.base.CpuUtils.sModel = r4     // Catch: java.lang.Throwable -> L72
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L72
            goto L75
        L72:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L72
            throw r0
        L75:
            if (r2 == 0) goto L7a
            r2.close()     // Catch: java.lang.Exception -> L7a
        L7a:
            if (r3 == 0) goto L9c
            goto L95
        L7d:
            if (r4 == 0) goto L89
            java.lang.Object r1 = com.ttnet.org.chromium.base.CpuUtils.sModelLock
            monitor-enter(r1)
            com.ttnet.org.chromium.base.CpuUtils.sModel = r4     // Catch: java.lang.Throwable -> L86
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L86
            goto L89
        L86:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L86
            throw r0
        L89:
            if (r2 == 0) goto L8e
            r2.close()     // Catch: java.lang.Exception -> L8e
        L8e:
            if (r3 == 0) goto L99
        L90:
            r3.close()     // Catch: java.lang.Exception -> L99
            goto L99
        L94:
            r0 = move-exception
        L95:
            r3.close()     // Catch: java.lang.Exception -> L9c
            throw r0
        L99:
            r0 = 0
            return r0
        L9b:
            r0 = move-exception
        L9c:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ttnet.org.chromium.base.CpuUtils.fetchCPUModel():boolean");
    }

    public static int getFirstInteger(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        int i2 = 0;
        while (true) {
            if (i2 < str.length()) {
                if (Character.isDigit(str.charAt(i2))) {
                    i = i2 + 1;
                    while (i < str.length() && Character.isDigit(str.charAt(i))) {
                        i++;
                    }
                } else {
                    i2++;
                }
            } else {
                i2 = 0;
                i = 0;
                break;
            }
        }
        try {
            return Integer.parseInt(str.substring(i2, i));
        } catch (Exception unused) {
            return 0;
        }
    }

    public static /* synthetic */ boolean lambda$static$0(File file) {
        String name = file.getName();
        if (!name.startsWith("cpu")) {
            return false;
        }
        for (int i = 3; i < name.length(); i++) {
            if (!Character.isDigit(name.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0052 A[Catch: Exception -> 0x0055, TRY_ENTER, TRY_LEAVE, TryCatch #8 {Exception -> 0x0055, blocks: (B:3:0x0001, B:33:0x0052), top: B:52:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean fetchCoresFromFile(java.lang.String r6) throws java.lang.Throwable {
        /*
            r0 = 0
            java.io.FileReader r5 = new java.io.FileReader     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L57
            r5.<init>(r6)     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L57
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L4b
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L4b
            java.lang.String r3 = r4.readLine()     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L44
            boolean r0 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L44
            r2 = 1
            r1 = -1
            if (r0 != 0) goto L36
            java.lang.String r0 = "0-"
            boolean r0 = r3.startsWith(r0)     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L44
            if (r0 == 0) goto L36
            r0 = 2
            java.lang.String r0 = r3.substring(r0)     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L44
            int r0 = getFirstInteger(r0)     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L44
            int r0 = r0 + 1
            if (r0 == r1) goto L36
            java.lang.Object r1 = com.ttnet.org.chromium.base.CpuUtils.sCpuCoresLock
            monitor-enter(r1)
            com.ttnet.org.chromium.base.CpuUtils.sCpuCores = r0     // Catch: java.lang.Throwable -> L33
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L33
            goto L36
        L33:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L33
            throw r0
        L36:
            r4.close()     // Catch: java.lang.Exception -> L39
        L39:
            r5.close()     // Catch: java.lang.Exception -> L3c
        L3c:
            return r2
        L3d:
            r0 = move-exception
            r4.close()     // Catch: java.lang.Exception -> L41
        L41:
            if (r5 == 0) goto L58
            goto L47
        L44:
            r0 = r4
            goto L4d
        L46:
            r0 = move-exception
        L47:
            r5.close()     // Catch: java.lang.Exception -> L58
            throw r0
        L4b:
            if (r0 == 0) goto L50
        L4d:
            r0.close()     // Catch: java.lang.Exception -> L50
        L50:
            if (r5 == 0) goto L55
            r5.close()     // Catch: java.lang.Exception -> L55
        L55:
            r0 = 0
            return r0
        L57:
            r0 = move-exception
        L58:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ttnet.org.chromium.base.CpuUtils.fetchCoresFromFile(java.lang.String):boolean");
    }
}
