package com.bytedance.codecx.base;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;

/* loaded from: classes3.dex */
public class CodecXDeviceInfoAndroid {
    public static final FileFilter CPU_FILTER = new FileFilter() { // from class: com.bytedance.codecx.base.CodecXDeviceInfoAndroid.1
        @Override // java.io.FileFilter
        public boolean accept(File file) {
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
    };
    public static String RomVersion = "";
    public static String sCpuModel = "";

    public static String getAndroidBuildId() {
        return Build.ID;
    }

    public static String getBrand() {
        return Build.BRAND;
    }

    public static String getBuildRelease() {
        return Build.VERSION.RELEASE;
    }

    public static String getBuildType() {
        return Build.TYPE;
    }

    public static String getDevice() {
        return Build.DEVICE;
    }

    public static String getDeviceManufacturer() {
        return Build.MANUFACTURER;
    }

    public static String getProduct() {
        return Build.PRODUCT;
    }

    public static String GetDeviceBrand() {
        String str = Build.MANUFACTURER;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static String GetDeviceModel() {
        String str = Build.MODEL;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static int getCpuThreads() {
        return getNumberOfCPUCores();
    }

    public static String getSdkVersion() {
        return String.valueOf(Build.VERSION.SDK_INT);
    }

    public static String getGpuName() throws Throwable {
        String gPURenderer = GPUUtil.getGPURenderer();
        if (gPURenderer == null) {
            return "null-null";
        }
        return gPURenderer;
    }

    public static String getSystemDefaultLanguage() {
        return Locale.getDefault().getLanguage();
    }

    public static String getRomVersionName() {
        if (TextUtils.isEmpty(RomVersion)) {
            RomVersion = CodecXDeviceUtil.getPhoneSystem(Build.BRAND);
        }
        return RomVersion;
    }

    public static String getAppRootPath() {
        String absolutePath = "";
        try {
            Context applicationContext = CodecXContextUtils.getApplicationContext();
            if (applicationContext == null) {
                return "";
            }
            absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath();
            return absolutePath;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.ba.CodecXDeviceInfoAndroid", "getAppRootPath", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return absolutePath;
        }
    }

    public static int getNumberOfCPUCores() throws Throwable {
        int length = -1;
        try {
            int coresFromFileInfo = getCoresFromFileInfo("/sys/devices/system/cpu/possible");
            if (coresFromFileInfo == -1) {
                coresFromFileInfo = getCoresFromFileInfo("/sys/devices/system/cpu/present");
            }
            if (coresFromFileInfo == -1) {
                File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(CPU_FILTER);
                if (fileArrListFiles == null) {
                    return -1;
                }
                length = fileArrListFiles.length;
                return length;
            }
            return coresFromFileInfo;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.ba.CodecXDeviceInfoAndroid", "getNumberOfCPUCores", "java/lang/NullPointerException", ProfileManager.VERSION);
            return length;
        } catch (SecurityException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.codecx.ba.CodecXDeviceInfoAndroid", "getNumberOfCPUCores", "java/lang/SecurityException", ProfileManager.VERSION);
            return length;
        }
    }

    public static String getCpuName() throws Throwable {
        String strGetCpuModel = GetCpuModel();
        if (strGetCpuModel != null && !strGetCpuModel.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strGetCpuModel);
            sb.append(";");
            sb.append(Build.HARDWARE);
            return StringBuilderCache.release(sb);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(Build.SOC_MODEL);
            sb2.append(";");
            sb2.append(Build.HARDWARE);
            return StringBuilderCache.release(sb2);
        }
        return Build.HARDWARE;
    }

    public static int getMemSize() {
        try {
            Context applicationContext = CodecXContextUtils.getApplicationContext();
            if (applicationContext == null) {
                return -1;
            }
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ActivityManager activityManager = (ActivityManager) applicationContext.getSystemService("activity");
            if (activityManager == null) {
                return -1;
            }
            activityManager.getMemoryInfo(memoryInfo);
            return (int) Math.ceil((((memoryInfo.totalMem * 1.024d) / 1024.0d) / 1024.0d) / 1024.0d);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.ba.CodecXDeviceInfoAndroid", "getMemSize", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return (int) Math.ceil(((((-1) * 1.024d) / 1024.0d) / 1024.0d) / 1024.0d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0082 -> B:70:0x0085). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String GetCpuModel() throws java.lang.Throwable {
        /*
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r4 = "1"
            java.lang.String r3 = "GetCpuModel"
            java.lang.String r2 = "c.b.codecx.ba.CodecXDeviceInfoAndroid"
            java.lang.String r0 = com.bytedance.codecx.base.CodecXDeviceInfoAndroid.sCpuModel
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L13
            java.lang.String r0 = com.bytedance.codecx.base.CodecXDeviceInfoAndroid.sCpuModel
            return r0
        L13:
            java.lang.String r9 = ""
            r6 = 0
            java.lang.ProcessBuilder r7 = new java.lang.ProcessBuilder     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L6a
            java.lang.String r1 = "/system/bin/cat"
            java.lang.String r0 = "/proc/cpuinfo"
            java.lang.String[] r0 = new java.lang.String[]{r1, r0}     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L6a
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L6a
            java.lang.Process r8 = r7.start()     // Catch: java.lang.Throwable -> L67 java.io.IOException -> L6a
            java.io.InputStream r6 = r8.getInputStream()     // Catch: java.io.IOException -> L65 java.lang.Throwable -> L96
            if (r6 == 0) goto L57
            java.util.Scanner r7 = new java.util.Scanner     // Catch: java.io.IOException -> L65 java.lang.Throwable -> L96
            java.lang.String r0 = "UTF-8"
            r7.<init>(r6, r0)     // Catch: java.io.IOException -> L65 java.lang.Throwable -> L96
            java.lang.String r1 = "Hardware[\\s]*:[\\s]*([\\S\\s]*)\n"
            r0 = 3000(0xbb8, float:4.204E-42)
            java.lang.String r0 = r7.findWithinHorizon(r1, r0)     // Catch: java.io.IOException -> L65 java.lang.Throwable -> L96
            if (r0 == 0) goto L54
            java.util.regex.MatchResult r1 = r7.match()     // Catch: java.io.IOException -> L65 java.lang.Throwable -> L96
            int r0 = r1.groupCount()     // Catch: java.io.IOException -> L65 java.lang.Throwable -> L96
            if (r0 <= 0) goto L54
            r0 = 1
            java.lang.String r9 = r1.group(r0)     // Catch: java.lang.NumberFormatException -> L4e java.io.IOException -> L65 java.lang.Throwable -> L96
            goto L54
        L4e:
            r1 = move-exception
            java.lang.String r0 = "java/lang/NumberFormatException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)     // Catch: java.io.IOException -> L65 java.lang.Throwable -> L96
        L54:
            r7.close()     // Catch: java.io.IOException -> L65 java.lang.Throwable -> L96
        L57:
            if (r6 == 0) goto L61
            r6.close()     // Catch: java.lang.Exception -> L5d
            goto L61
        L5d:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
        L61:
            r8.destroy()     // Catch: java.lang.Exception -> L81
            goto L85
        L65:
            r1 = move-exception
            goto L6c
        L67:
            r1 = move-exception
            r8 = r6
            goto L97
        L6a:
            r1 = move-exception
            r8 = r6
        L6c:
            java.lang.String r0 = "java/io/IOException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)     // Catch: java.lang.Throwable -> L96
            if (r6 == 0) goto L7b
            r6.close()     // Catch: java.lang.Exception -> L77
            goto L7b
        L77:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
        L7b:
            if (r8 == 0) goto L85
            r8.destroy()     // Catch: java.lang.Exception -> L81
            goto L85
        L81:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
        L85:
            boolean r0 = r9.isEmpty()
            if (r0 == 0) goto L93
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 31
            if (r1 < r0) goto L93
            java.lang.String r9 = android.os.Build.SOC_MODEL
        L93:
            com.bytedance.codecx.base.CodecXDeviceInfoAndroid.sCpuModel = r9
            return r9
        L96:
            r1 = move-exception
        L97:
            if (r6 == 0) goto La1
            r6.close()     // Catch: java.lang.Exception -> L9d
            goto La1
        L9d:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
        La1:
            if (r8 == 0) goto Lab
            r8.destroy()     // Catch: java.lang.Exception -> La7
            throw r1
        La7:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
        Lab:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.codecx.base.CodecXDeviceInfoAndroid.GetCpuModel():java.lang.String");
    }

    public static int getCPUMaxFrequency() throws IOException {
        int i;
        int i2 = -1;
        int iIntValue = -1;
        for (int i3 = 0; i3 < getNumberOfCPUCores(); i3++) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("/sys/devices/system/cpu/cpu");
                sb.append(i3);
                sb.append("/cpufreq/cpuinfo_max_freq");
                File file = new File(StringBuilderCache.release(sb));
                if (file.exists() && file.canRead()) {
                    byte[] bArr = new byte[128];
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        try {
                            i = fileInputStream.read(bArr);
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.b.codecx.ba.CodecXDeviceInfoAndroid", "getCPUMaxFrequency", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        }
                        if (i != -1 && i <= 128) {
                            int i4 = 0;
                            while (Character.isDigit(bArr[i4]) && i4 < 128) {
                                i4++;
                            }
                            Integer numValueOf = Integer.valueOf(Integer.parseInt(new String(bArr, 0, i4, "UTF-8")));
                            if (numValueOf.intValue() > iIntValue) {
                                iIntValue = numValueOf.intValue();
                            }
                        } else {
                            throw new NumberFormatException();
                        }
                    } finally {
                        fileInputStream.close();
                    }
                }
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.codecx.ba.CodecXDeviceInfoAndroid", "getCPUMaxFrequency", "java/io/IOException", ProfileManager.VERSION);
            }
        }
        if (iIntValue == -1) {
            FileInputStream fileInputStream2 = new FileInputStream("/proc/cpuinfo");
            try {
                int fileForValue = parseFileForValue("cpu MHz", fileInputStream2) * 1000;
                if (fileForValue > iIntValue) {
                    iIntValue = fileForValue;
                }
                fileInputStream2.close();
            } catch (Throwable th) {
                fileInputStream2.close();
                throw th;
            }
        }
        i2 = iIntValue;
        return i2 / 1000;
    }

    public static int getCoresFromFileString(String str) {
        if (str != null && str.matches("0-[\\d]+$")) {
            return Integer.valueOf(str.substring(2)).intValue() + 1;
        }
        return -1;
    }

    public static int getCoresFromFileInfo(String str) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(str);
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
            if (fileInputStream2 != null) {
            }
            throw th;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, "UTF-8"));
            String line = bufferedReader.readLine();
            bufferedReader.close();
            int coresFromFileString = getCoresFromFileString(line);
            try {
                fileInputStream.close();
                return coresFromFileString;
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.codecx.ba.CodecXDeviceInfoAndroid", "getCoresFromFileInfo", "java/io/IOException", ProfileManager.VERSION);
                return coresFromFileString;
            }
        } catch (IOException e3) {
            e = e3;
            fileInputStream2 = fileInputStream;
            CatcherTrace.reportThrowable(e, "c.b.codecx.ba.CodecXDeviceInfoAndroid", "getCoresFromFileInfo", "java/io/IOException", ProfileManager.VERSION);
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                    return -1;
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.codecx.ba.CodecXDeviceInfoAndroid", "getCoresFromFileInfo", "java/io/IOException", ProfileManager.VERSION);
                    return -1;
                }
            }
            return -1;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            try {
                fileInputStream2.close();
                throw th;
            } catch (IOException e5) {
                CatcherTrace.reportThrowable(e5, "c.b.codecx.ba.CodecXDeviceInfoAndroid", "getCoresFromFileInfo", "java/io/IOException", ProfileManager.VERSION);
                throw th;
            }
        }
    }

    public static int extractValue(byte[] bArr, int i) {
        byte b;
        while (i < bArr.length && (b = bArr[i]) != 10) {
            if (Character.isDigit(b)) {
                int i2 = i + 1;
                while (i2 < bArr.length && Character.isDigit(bArr[i2])) {
                    i2++;
                }
                return Integer.parseInt(new String(bArr, 0, i, i2 - i));
            }
            i++;
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x003b, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0021 A[Catch: NumberFormatException -> 0x003e, IOException -> 0x0045, TryCatch #2 {IOException -> 0x0045, NumberFormatException -> 0x003e, blocks: (B:3:0x000b, B:5:0x0012, B:12:0x0021, B:14:0x002b, B:16:0x0033, B:18:0x0038, B:19:0x003b, B:9:0x001c), top: B:26:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c A[Catch: NumberFormatException -> 0x003e, IOException -> 0x0045, TryCatch #2 {IOException -> 0x0045, NumberFormatException -> 0x003e, blocks: (B:3:0x000b, B:5:0x0012, B:12:0x0021, B:14:0x002b, B:16:0x0033, B:18:0x0038, B:19:0x003b, B:9:0x001c), top: B:26:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int parseFileForValue(java.lang.String r10, java.io.FileInputStream r11) throws java.io.IOException {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "pafifova"
            java.lang.String r4 = "c.b.codecx.ba.CodecXDeviceInfoAndroid"
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r9 = new byte[r0]
            int r8 = r11.read(r9)     // Catch: java.lang.NumberFormatException -> L3e java.io.IOException -> L45
            r7 = 0
        L10:
            if (r7 >= r8) goto L4b
            r1 = r9[r7]     // Catch: java.lang.NumberFormatException -> L3e java.io.IOException -> L45
            r0 = 10
            if (r1 == r0) goto L1c
            if (r7 != 0) goto L3b
            if (r1 != r0) goto L1e
        L1c:
            int r7 = r7 + 1
        L1e:
            r3 = r7
        L1f:
            if (r3 >= r8) goto L3b
            int r2 = r3 - r7
            r1 = r9[r3]     // Catch: java.lang.NumberFormatException -> L3e java.io.IOException -> L45
            char r0 = r10.charAt(r2)     // Catch: java.lang.NumberFormatException -> L3e java.io.IOException -> L45
            if (r1 != r0) goto L3b
            int r0 = r10.length()     // Catch: java.lang.NumberFormatException -> L3e java.io.IOException -> L45
            int r0 = r0 + (-1)
            if (r2 != r0) goto L38
            int r0 = extractValue(r9, r3)     // Catch: java.lang.NumberFormatException -> L3e java.io.IOException -> L45
            return r0
        L38:
            int r3 = r3 + 1
            goto L1f
        L3b:
            int r7 = r7 + 1
            goto L10
        L3e:
            r1 = move-exception
            java.lang.String r0 = "java/lang/NumberFormatException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
            goto L4b
        L45:
            r1 = move-exception
            java.lang.String r0 = "java/io/IOException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
        L4b:
            r0 = -1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.codecx.base.CodecXDeviceInfoAndroid.parseFileForValue(java.lang.String, java.io.FileInputStream):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
    
        r11 = r7[1];
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getValueFromCpuInfoFile(java.lang.String r10, java.lang.String r11) throws java.lang.Throwable {
        /*
            java.lang.String r9 = ":"
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "getValueFromCpuInfoFile"
            java.lang.String r2 = "c.b.codecx.ba.CodecXDeviceInfoAndroid"
            r7 = 0
            java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L95
            java.lang.String r0 = "/proc/cpuinfo"
            r6.<init>(r0)     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L95
            java.io.BufferedReader r8 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L54 java.lang.Throwable -> L79
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> L54 java.lang.Throwable -> L79
            java.nio.charset.Charset r0 = java.nio.charset.Charset.defaultCharset()     // Catch: java.lang.Exception -> L54 java.lang.Throwable -> L79
            r1.<init>(r6, r0)     // Catch: java.lang.Exception -> L54 java.lang.Throwable -> L79
            r8.<init>(r1)     // Catch: java.lang.Exception -> L54 java.lang.Throwable -> L79
        L20:
            java.lang.String r1 = r8.readLine()     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L51
            if (r1 == 0) goto L3f
            boolean r0 = r1.contains(r9)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L51
            if (r0 == 0) goto L20
            java.lang.String[] r7 = r1.split(r9)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L51
            int r0 = r7.length     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L51
            r1 = 1
            if (r0 <= r1) goto L20
            r0 = 0
            r0 = r7[r0]     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L51
            boolean r0 = r0.contains(r10)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L51
            if (r0 == 0) goto L20
            r11 = r7[r1]     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L51
        L3f:
            r8.close()     // Catch: java.lang.Exception -> L43
            goto L4a
        L43:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L4a:
            r6.close()     // Catch: java.lang.Exception -> L71
            return r11
        L4e:
            r1 = move-exception
            r7 = r8
            goto L7c
        L51:
            r0 = move-exception
            r7 = r8
            goto L58
        L54:
            r0 = move-exception
            goto L58
        L56:
            r0 = move-exception
            r6 = r7
        L58:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L79
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L79
            if (r7 == 0) goto L6b
            r7.close()     // Catch: java.lang.Exception -> L64
            goto L6b
        L64:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L6b:
            if (r6 == 0) goto L78
            r6.close()     // Catch: java.lang.Exception -> L71
            return r11
        L71:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L78:
            return r11
        L79:
            r1 = move-exception
            if (r7 == 0) goto L87
        L7c:
            r7.close()     // Catch: java.lang.Exception -> L80
            goto L87
        L80:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L87:
            if (r6 == 0) goto L96
            r6.close()     // Catch: java.lang.Exception -> L8d
            throw r1
        L8d:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            throw r1
        L95:
            r1 = move-exception
        L96:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.codecx.base.CodecXDeviceInfoAndroid.getValueFromCpuInfoFile(java.lang.String, java.lang.String):java.lang.String");
    }
}
