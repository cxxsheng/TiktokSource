package com.ss.android.ugc.aweme.utils;

import O.O;
import android.os.StatFs;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.codec.binary.Base64;

/* loaded from: classes3.dex */
public class FileUtils {
    public static boolean LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    public static void LIZIZ(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.FileUtils", "cloqui1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJIIIZ(String str) {
        File[] fileArrListFiles;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                LJIIIZ(file2.getPath());
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public static String LIZLLL(String str) {
        File file = new File(str);
        FileInputStream fileInputStream = new FileInputStream(file);
        int length = (int) file.length();
        byte[] bArr = new byte[length];
        int i = 0;
        while (i < length) {
            int i2 = fileInputStream.read(bArr, i, length - i);
            if (i2 < 0) {
                break;
            }
            i += i2;
        }
        if (i >= length) {
            fileInputStream.close();
            return new String(Base64.encodeBase64(bArr));
        }
        try {
            fileInputStream.close();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.FileUtils", "lofi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        throw new IOException(O.C("Could not completely read file ", file.getName()));
    }

    public static long LJFF(File file) {
        try {
            StatFs statFs = new StatFs(file.getAbsolutePath());
            if (!HeliosOptimize.shouldSkip(104013, statFs)) {
                Object[] objArr = new Object[0];
                if (!HeliosOptimize.shouldSkip(104013, statFs, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()J");
                    extraInfo.setHashTokenValue(780691172);
                    extraInfo.psm = 1;
                    Result resultPreInvoke = heliosApiHook.preInvoke(104013, "android/os/StatFs", "getAvailableBytes", statFs, objArr, "long", extraInfo);
                    if (resultPreInvoke.isIntercept()) {
                        heliosApiHook.postInvoke(104013, "android/os/StatFs", "getAvailableBytes", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                        return ((Long) resultPreInvoke.getReturnValue()).longValue();
                    }
                    long availableBytes = statFs.getAvailableBytes();
                    heliosApiHook.postInvoke(104013, "android/os/StatFs", "getAvailableBytes", statFs, objArr, Long.valueOf(availableBytes), extraInfo, true);
                    return availableBytes;
                }
            }
            return statFs.getAvailableBytes();
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.FileUtils", "getAvailableSize", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            return 0L;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.Closeable] */
    public static List<String> LJII(String str) throws Throwable {
        ArrayList arrayList = new ArrayList();
        try {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(new File((String) str)));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            if (!StringUtils.isEmpty(line)) {
                                arrayList.add(line);
                            }
                        } else {
                            IOUtils.close(bufferedReader);
                            return arrayList;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.FileUtils", "readFileLines", "java/lang/Exception", ProfileManager.VERSION);
                        throw new IOException(e);
                    }
                }
            } catch (Throwable th) {
                th = th;
                IOUtils.close((Closeable) str);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
        } catch (Throwable th2) {
            th = th2;
            str = 0;
            IOUtils.close((Closeable) str);
            throw th;
        }
    }

    public static String LJIIIIZZ(String str) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            String hexString = Integer.toHexString((((((fileInputStream.read() << 8) ^ fileInputStream.read()) << 8) ^ fileInputStream.read()) << 8) ^ fileInputStream.read());
            try {
                fileInputStream.close();
                return hexString;
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.FileUtils", "reafimagnum", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return hexString;
            }
        } catch (Exception e3) {
            e = e3;
            fileInputStream2 = fileInputStream;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.FileUtils", "reafimagnum", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                    return "";
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ut.FileUtils", "reafimagnum", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    return "";
                }
            }
            return "";
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                    throw th;
                } catch (IOException e5) {
                    CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.ut.FileUtils", "reafimagnum", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static String LJ(File file, String str) {
        try {
            return LJI(new FileInputStream(file), str);
        } catch (FileNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.FileUtils", "file2String", "java/io/FileNotFoundException", ProfileManager.VERSION);
            return null;
        }
    }

    public static File LIZJ(String str, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (!file.exists()) {
                if (!z) {
                    file.mkdirs();
                } else {
                    try {
                        File parentFile = file.getParentFile();
                        if (!parentFile.exists()) {
                            parentFile.mkdirs();
                        }
                        file.createNewFile();
                        return file;
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.FileUtils", "cfi", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return file;
                    }
                }
            }
            return file;
        }
        return null;
    }

    public static boolean copyStream(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[8192];
        while (true) {
            try {
                try {
                    int i = inputStream.read(bArr);
                    if (i != -1) {
                        outputStream.write(bArr, 0, i);
                    } else {
                        outputStream.flush();
                        LIZIZ(inputStream);
                        LIZIZ(outputStream);
                        return true;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.FileUtils", "copstr1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    LIZIZ(inputStream);
                    LIZIZ(outputStream);
                    return false;
                }
            } catch (Throwable th) {
                LIZIZ(inputStream);
                LIZIZ(outputStream);
                throw th;
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0062: MOVE (r9 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:33882210), block:B:30:0x0062 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0022 A[Catch: Exception -> 0x0049, all -> 0x0064, TryCatch #7 {Exception -> 0x0049, all -> 0x0064, blocks: (B:4:0x0010, B:6:0x001c, B:7:0x0022), top: B:47:0x0010 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJI(java.io.InputStream r10, java.lang.String r11) throws java.lang.Throwable {
        /*
            java.io.StringWriter r8 = new java.io.StringWriter
            r8.<init>()
            java.lang.String r6 = "java/io/IOException"
            java.lang.String r5 = "1"
            java.lang.String r4 = "inpstr9str"
            java.lang.String r3 = "c.s.a.u.aw.ut.FileUtils"
            r9 = 0
            if (r11 == 0) goto L22
            java.lang.String r1 = ""
            java.lang.String r0 = r11.trim()     // Catch: java.lang.Exception -> L49 java.lang.Throwable -> L64
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> L49 java.lang.Throwable -> L64
            if (r0 != 0) goto L22
            java.io.InputStreamReader r7 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> L49 java.lang.Throwable -> L64
            r7.<init>(r10, r11)     // Catch: java.lang.Exception -> L49 java.lang.Throwable -> L64
            goto L27
        L22:
            java.io.InputStreamReader r7 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> L49 java.lang.Throwable -> L64
            r7.<init>(r10)     // Catch: java.lang.Exception -> L49 java.lang.Throwable -> L64
        L27:
            r0 = 8192(0x2000, float:1.14794E-41)
            char[] r2 = new char[r0]     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L61
        L2b:
            int r1 = r7.read(r2)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L61
            r0 = -1
            if (r0 == r1) goto L37
            r0 = 0
            r8.write(r2, r0, r1)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L61
            goto L2b
        L37:
            r7.close()     // Catch: java.io.IOException -> L3b
            goto L42
        L3b:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L42:
            java.lang.String r0 = r8.toString()
            return r0
        L47:
            r1 = move-exception
            goto L4b
        L49:
            r1 = move-exception
            r7 = r9
        L4b:
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)     // Catch: java.lang.Throwable -> L61
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> L61
            if (r7 == 0) goto L60
            r7.close()     // Catch: java.io.IOException -> L59
            return r9
        L59:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L60:
            return r9
        L61:
            r1 = move-exception
            r9 = r7
            goto L65
        L64:
            r1 = move-exception
        L65:
            if (r9 == 0) goto L72
            r9.close()     // Catch: java.io.IOException -> L6b
            throw r1
        L6b:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L72:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.FileUtils.LJI(java.io.InputStream, java.lang.String):java.lang.String");
    }
}
