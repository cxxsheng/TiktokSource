package com.bytedance.crash.util;

import X.C1265480ivX;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class FileUtils {
    public static String LIZJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return LIZIZ(new File(str));
    }

    public static JSONArray LJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return LIZLLL(new File(str));
    }

    public static String LIZIZ(File file) {
        BufferedReader bufferedReader;
        if (file != null && file.exists()) {
            StringBuilder sb = new StringBuilder();
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            if (sb.length() != 0) {
                                sb.append("\n");
                            }
                            sb.append(line);
                        } else {
                            C1265480ivX.LIZ(bufferedReader);
                            return sb.toString();
                        }
                    } catch (Throwable th) {
                        th = th;
                        C1265480ivX.LIZ(bufferedReader);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } else {
            return "";
        }
    }

    public static JSONArray LIZLLL(File file) throws Throwable {
        BufferedReader bufferedReader;
        JSONArray jSONArray = new JSONArray();
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        jSONArray.put(line);
                    } else {
                        C1265480ivX.LIZ(bufferedReader);
                        return jSONArray;
                    }
                } catch (Throwable th) {
                    th = th;
                    C1265480ivX.LIZ(bufferedReader);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }

    public static boolean deleteFile(File file) {
        boolean zDeleteFile;
        boolean z = true;
        if (!file.exists()) {
            return true;
        }
        if (!file.canWrite()) {
            return false;
        }
        if (file.isFile()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        if (!file.isDirectory()) {
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (int i = 0; i < fileArrListFiles.length; i++) {
                if (fileArrListFiles[i].isFile()) {
                    if (fileArrListFiles[i].canWrite()) {
                        zDeleteFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles[i]);
                    } else {
                        z = false;
                    }
                } else {
                    zDeleteFile = deleteFile(fileArrListFiles[i]);
                }
                z &= zDeleteFile;
            }
        }
        return z & GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    public static void LJII(File file, JSONArray jSONArray) {
        BufferedWriter bufferedWriter;
        file.getParentFile().mkdirs();
        try {
            bufferedWriter = new BufferedWriter(new FileWriter(file, false));
        } catch (Throwable th) {
            th = th;
            bufferedWriter = null;
        }
        try {
            new JSONWriter(bufferedWriter).LIZ(jSONArray);
            bufferedWriter.flush();
        } catch (Throwable th2) {
            th = th2;
            try {
                CatcherTrace.reportThrowable(th, "c.b.cr.uti.FileUtils", "wrfi", "java/lang/Throwable", ProfileManager.VERSION);
            } finally {
                C1265480ivX.LIZ(bufferedWriter);
            }
        }
    }

    public static void LJIIIIZZ(File file, JSONObject jSONObject) {
        BufferedWriter bufferedWriter;
        if (jSONObject == null) {
            return;
        }
        file.getParentFile().mkdirs();
        try {
            bufferedWriter = new BufferedWriter(new FileWriter(file, false));
            try {
                new JSONWriter(bufferedWriter).LIZJ(jSONObject);
                bufferedWriter.flush();
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.cr.uti.FileUtils", "wrfi", "java/lang/Throwable", ProfileManager.VERSION);
                } finally {
                    C1265480ivX.LIZ(bufferedWriter);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter = null;
        }
    }

    public static void LJIIJ(String str, String str2) throws Throwable {
        ZipOutputStream zipOutputStream;
        File file = new File(str);
        try {
            new File(str2).getParentFile().mkdirs();
            zipOutputStream = new ZipOutputStream(new FileOutputStream(str2));
        } catch (Throwable th) {
            th = th;
            zipOutputStream = null;
        }
        try {
            LJIIIZ(file, zipOutputStream, "");
            C1265480ivX.LIZ(zipOutputStream);
        } catch (Throwable th2) {
            th = th2;
            C1265480ivX.LIZ(zipOutputStream);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.BufferedWriter, java.io.Writer] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    public static void LJFF(File file, JSONArray jSONArray) {
        ?? bufferedWriter;
        if (file == null) {
            return;
        }
        file.getParentFile().mkdirs();
        try {
            if (jSONArray == null) {
                bufferedWriter = new FileOutputStream(file, false);
                try {
                    bufferedWriter.write("".getBytes());
                    bufferedWriter.flush();
                    bufferedWriter = bufferedWriter;
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.cr.uti.FileUtils", "safeWriteFile", "java/lang/Throwable", ProfileManager.VERSION);
                    } finally {
                        C1265480ivX.LIZ(bufferedWriter);
                    }
                }
            } else {
                bufferedWriter = new BufferedWriter(new FileWriter(file, false));
                try {
                    new JSONWriter(bufferedWriter).LIZ(jSONArray);
                    bufferedWriter.flush();
                    bufferedWriter = bufferedWriter;
                } catch (Throwable th2) {
                    th = th2;
                    CatcherTrace.reportThrowable(th, "c.b.cr.uti.FileUtils", "safeWriteFile", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedWriter = 0;
        }
    }

    public static void LJI(File file, String str, boolean z) {
        FileOutputStream fileOutputStream;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        file.getParentFile().mkdirs();
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file, z);
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileOutputStream.write(str.getBytes());
            fileOutputStream.flush();
            C1265480ivX.LIZ(fileOutputStream);
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            C1265480ivX.LIZ(fileOutputStream2);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(File file, File file2, boolean z) throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        if (file.exists()) {
            if (file2.exists() && !z) {
                return;
            }
            FileOutputStream fileOutputStream2 = null;
            try {
                file2.getParentFile().mkdirs();
                fileInputStream = new FileInputStream(file);
                try {
                    fileOutputStream = new FileOutputStream(file2, z);
                } catch (Exception e) {
                    e = e;
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
                fileOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = null;
            }
            try {
                byte[] bArr = new byte[8192];
                int i = 0;
                do {
                    int i2 = fileInputStream.read(bArr);
                    if (i2 <= 0) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i2);
                    i += i2;
                } while (i < Integer.MAX_VALUE);
                C1265480ivX.LIZ(fileInputStream);
            } catch (Exception e3) {
                e = e3;
                fileOutputStream2 = fileOutputStream;
                fileOutputStream = fileOutputStream2;
                fileOutputStream2 = fileInputStream;
                try {
                    CatcherTrace.reportThrowable(e, "c.b.cr.uti.FileUtils", "cop", "java/lang/Exception", ProfileManager.VERSION);
                    C1265480ivX.LIZ(fileOutputStream2);
                    C1265480ivX.LIZ(fileOutputStream);
                } catch (Throwable th3) {
                    th = th3;
                    C1265480ivX.LIZ(fileOutputStream2);
                    C1265480ivX.LIZ(fileOutputStream);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream2 = fileOutputStream;
                fileOutputStream = fileOutputStream2;
                fileOutputStream2 = fileInputStream;
                C1265480ivX.LIZ(fileOutputStream2);
                C1265480ivX.LIZ(fileOutputStream);
                throw th;
            }
            C1265480ivX.LIZ(fileOutputStream);
        }
    }

    public static void LJIIIZ(File file, ZipOutputStream zipOutputStream, String str) throws Throwable {
        FileInputStream fileInputStream;
        String strRelease;
        if (!file.exists()) {
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("/");
            zipOutputStream.putNextEntry(new ZipEntry(StringBuilderCache.release(sb)));
            if (str.length() == 0) {
                strRelease = "";
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append("/");
                strRelease = StringBuilderCache.release(sb2);
            }
            for (File file2 : fileArrListFiles) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append(file2.getName());
                LJIIIZ(file2, zipOutputStream, StringBuilderCache.release(sb3));
            }
            return;
        }
        zipOutputStream.putNextEntry(new ZipEntry(str));
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Throwable th) {
            th = th;
            fileInputStream = null;
        }
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (-1 != i) {
                    zipOutputStream.write(bArr, 0, i);
                } else {
                    C1265480ivX.LIZ(fileInputStream);
                    return;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            C1265480ivX.LIZ(fileInputStream);
            throw th;
        }
    }
}
