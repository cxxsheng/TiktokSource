package com.bytedance.mira.multidex;

import X.C458640Hrv;
import X.C458680Hrz;
import X.C458690Hs0;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.log.MiraLogger;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* loaded from: classes3.dex */
public final class PluginMultiDexCompat {
    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJII() throws java.lang.NumberFormatException {
        /*
            java.lang.String r0 = "java.vm.version"
            java.lang.String r5 = java.lang.System.getProperty(r0)
            r4 = 1
            if (r5 == 0) goto L32
            java.lang.String r0 = "(\\d+)\\.(\\d+)(\\.\\d+)?"
            java.util.regex.Pattern r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(r0)
            java.util.regex.Matcher r3 = r0.matcher(r5)
            boolean r0 = r3.matches()
            if (r0 == 0) goto L32
            java.lang.String r0 = r3.group(r4)     // Catch: java.lang.NumberFormatException -> L32
            int r2 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L32
            r1 = 2
            java.lang.String r0 = r3.group(r1)     // Catch: java.lang.NumberFormatException -> L32
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L32
            if (r2 > r1) goto L30
            if (r2 != r1) goto L32
            if (r0 < r4) goto L32
        L30:
            r2 = 1
            goto L33
        L32:
            r2 = 0
        L33:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Plugin-MultiDex VM with version "
            r1.append(r0)
            r1.append(r5)
            if (r2 == 0) goto L52
            java.lang.String r0 = " has multidex support"
        L43:
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "mira/install"
            com.bytedance.mira.log.MiraLogger.LIZJ(r0, r1)
            r0 = r2 ^ 1
            return r0
        L52:
            java.lang.String r0 = " does not have multidex support"
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.mira.multidex.PluginMultiDexCompat.LJII():boolean");
    }

    public static long LJI(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            C458680Hrz c458680HrzLIZ = C458690Hs0.LIZ(randomAccessFile);
            CRC32 crc32 = new CRC32();
            long j = c458680HrzLIZ.LIZIZ;
            randomAccessFile.seek(c458680HrzLIZ.LIZ);
            int iMin = (int) Math.min(16384L, j);
            byte[] bArr = new byte[16384];
            while (true) {
                int i = randomAccessFile.read(bArr, 0, iMin);
                if (i == -1) {
                    break;
                }
                crc32.update(bArr, 0, i);
                j -= i;
                if (j == 0) {
                    break;
                }
                iMin = (int) Math.min(16384L, j);
            }
            long value = crc32.getValue();
            randomAccessFile.close();
            if (value == -1) {
                return value - 1;
            }
            return value;
        } catch (Throwable th) {
            randomAccessFile.close();
            throw th;
        }
    }

    public static void LIZIZ(File file) {
        if (!file.exists()) {
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Plugin-MultiDex Trying to delete old file ");
                sb.append(file2.getPath());
                sb.append(" of size ");
                sb.append(file2.length());
                MiraLogger.LIZJ("mira/install", StringBuilderCache.release(sb));
                if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Plugin-MultiDex Failed to delete old file ");
                    sb2.append(file2.getPath());
                    MiraLogger.LJ("mira/install", StringBuilderCache.release(sb2));
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Plugin-MultiDex Deleted old file ");
                    sb3.append(file2.getPath());
                    MiraLogger.LIZJ("mira/install", StringBuilderCache.release(sb3));
                }
            }
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Plugin-MultiDex Failed to list secondary dex dir content (");
        sb4.append(file.getPath());
        sb4.append(").");
        MiraLogger.LJ("mira/install", StringBuilderCache.release(sb4));
    }

    public static class ExtractedDex extends File {
        public long crc;

        public ExtractedDex(File file, String str) {
            super(file, str);
            this.crc = -1L;
        }
    }

    public static int LJ(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(".dex.number");
        return KevaSpAopHook.getSharedPreferences(Mira.LIZ, "plugin-multidex.version", 0).getInt(StringBuilderCache.release(sb2), 0);
    }

    public static String LJFF(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(".name");
        return KevaSpAopHook.getSharedPreferences(Mira.LIZ, "plugin-multidex.version", 0).getString(StringBuilderCache.release(sb2), "");
    }

    public static String LIZ(int i, String str) {
        String strLJFF = LJFF(i, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJFF);
        sb.append(".classes");
        String strRelease = StringBuilderCache.release(sb);
        int iLJ = LJ(i, str);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C458640Hrv.LJIIL(i, str));
        sb2.append(Constants.COLON_SEPARATOR);
        for (int i2 = 2; i2 <= iLJ + 1; i2++) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(i2);
            sb3.append(".zip");
            sb2.append(new ExtractedDex(new File(C458640Hrv.LJIIJJI(i, str)), StringBuilderCache.release(sb3)).getAbsolutePath());
            sb2.append(Constants.COLON_SEPARATOR);
        }
        sb2.delete(sb2.length() - 1, sb2.length());
        return sb2.toString();
    }

    public static boolean LJIIIIZZ(int i, String str) {
        long jLJI;
        long jLJI2;
        String strLJIIL = C458640Hrv.LJIIL(i, str);
        File file = new File(strLJIIL);
        int i2 = 0;
        Throwable th = null;
        if (!file.exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Plugin-MultiDex Failed to find source file ");
            sb.append(strLJIIL);
            MiraLogger.LIZIZ("mira/load", StringBuilderCache.release(sb), null);
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb2.append(i);
        String strRelease = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(".crc");
        long j = KevaSpAopHook.getSharedPreferences(Mira.LIZ, "plugin-multidex.version", 0).getLong(StringBuilderCache.release(sb3), 0L);
        try {
            jLJI = LJI(file);
        } catch (IOException unused) {
            jLJI = Long.MIN_VALUE;
        }
        if (j != jLJI) {
            MiraLogger.LIZIZ("mira/load", "Plugin-MultiDex Failed to match source file crc [old] >>> " + j + "[current] >>> " + jLJI, null);
            return false;
        }
        String strLJFF = LJFF(i, str);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strLJFF);
        sb4.append(".classes");
        String strRelease2 = StringBuilderCache.release(sb4);
        int iLJ = LJ(i, str);
        int i3 = 2;
        while (i3 <= iLJ + 1) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease2);
            sb5.append(i3);
            sb5.append(".zip");
            ExtractedDex extractedDex = new ExtractedDex(new File(C458640Hrv.LJIIJJI(i, str)), StringBuilderCache.release(sb5));
            if (!extractedDex.exists()) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("Plugin-MultiDex Failed to find dex file ");
                sb6.append(extractedDex.getAbsolutePath());
                MiraLogger.LIZIZ("mira/load", StringBuilderCache.release(sb6), th);
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(str);
            sb7.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb7.append(i);
            String strRelease3 = StringBuilderCache.release(sb7);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(strRelease3);
            sb8.append(".dex.crc.");
            sb8.append(i3);
            long j2 = KevaSpAopHook.getSharedPreferences(Mira.LIZ, "plugin-multidex.version", i2).getLong(StringBuilderCache.release(sb8), 0L);
            try {
                jLJI2 = LJI(extractedDex);
            } catch (IOException unused2) {
                jLJI2 = Long.MIN_VALUE;
            }
            if (j2 != jLJI2) {
                MiraLogger.LIZIZ("mira/load", "Plugin-MultiDex Failed to match dex file crc dexIndex >>> " + i3 + "[old] >>> " + j2 + "[current] >>> " + jLJI2, null);
                return false;
            }
            th = null;
            i3++;
            i2 = 0;
        }
        return true;
    }

    public static void LIZJ(File file, String str, int i) {
        ZipFile zipFile;
        boolean z;
        String str2;
        if (file != null && file.exists() && str != null) {
            try {
                zipFile = new ZipFile(file);
            } catch (Exception unused) {
                zipFile = null;
            }
            if (zipFile != null) {
                try {
                    ArrayList arrayList = new ArrayList();
                    File file2 = new File(C458640Hrv.LJIIJJI(i, str));
                    LIZIZ(file2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(file.getName());
                    sb.append(".classes");
                    String strRelease = StringBuilderCache.release(sb);
                    int i2 = 2;
                    while (true) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("classes");
                        sb2.append(i2);
                        sb2.append(".dex");
                        ZipEntry entry = zipFile.getEntry(StringBuilderCache.release(sb2));
                        if (entry == null) {
                            LJIIIZ(LJI(file), str, file.getName(), i, arrayList);
                            try {
                                zipFile.close();
                                return;
                            } catch (Exception e) {
                                MiraLogger.LIZIZ("mira/install", "Plugin-MultiDex Failed to close resource", e);
                                return;
                            }
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(strRelease);
                        sb3.append(i2);
                        sb3.append(".zip");
                        ExtractedDex extractedDex = new ExtractedDex(file2, StringBuilderCache.release(sb3));
                        int i3 = 0;
                        while (true) {
                            try {
                                LIZLLL(zipFile, entry, extractedDex, strRelease);
                                extractedDex.crc = LJI(extractedDex);
                                z = true;
                            } catch (IOException e2) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("Plugin-MultiDex Failed to extract entry from ");
                                sb4.append(extractedDex.getAbsolutePath());
                                MiraLogger.LIZIZ("mira/install", StringBuilderCache.release(sb4), e2);
                                z = false;
                            }
                            i3++;
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append("Plugin-MultiDex Extraction ");
                            if (!z) {
                                str2 = "failed";
                            } else {
                                str2 = "succeeded";
                            }
                            sb5.append(str2);
                            sb5.append(" '");
                            sb5.append(extractedDex.getAbsolutePath());
                            sb5.append("': length ");
                            sb5.append(extractedDex.length());
                            sb5.append(" - crc: ");
                            sb5.append(extractedDex.crc);
                            MiraLogger.LIZJ("mira/install", sb5.toString());
                            if (!z) {
                                extractedDex.delete();
                                if (extractedDex.exists()) {
                                    MiraLogger.LJ("mira/install", "Plugin-MultiDex Failed to delete corrupted secondary dex '" + extractedDex.getPath() + "'");
                                }
                            }
                            if (i3 < 3) {
                                if (!z) {
                                }
                            } else if (!z) {
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("Could not create zip file ");
                                sb6.append(extractedDex.getAbsolutePath());
                                sb6.append(" for secondary dex (");
                                sb6.append(i2);
                                sb6.append(")");
                                throw new IOException(StringBuilderCache.release(sb6));
                            }
                        }
                        arrayList.add(extractedDex);
                        i2++;
                    }
                } catch (Throwable th) {
                    try {
                        zipFile.close();
                        throw th;
                    } catch (Exception e3) {
                        MiraLogger.LIZIZ("mira/install", "Plugin-MultiDex Failed to close resource", e3);
                        throw th;
                    }
                }
            } else {
                throw new IOException("Could not create zip file " + file.getAbsolutePath());
            }
        } else {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("Could not check apk info ");
            sb7.append(file.getAbsolutePath());
            throw new IOException(StringBuilderCache.release(sb7));
        }
    }

    public static void LIZLLL(ZipFile zipFile, ZipEntry zipEntry, ExtractedDex extractedDex, String str) throws IOException {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tmp-");
        sb.append(str);
        File fileCreateTempFile = File.createTempFile(StringBuilderCache.release(sb), ".zip", extractedDex.getParentFile());
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(fileCreateTempFile)));
            try {
                ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                zipEntry2.setTime(zipEntry.getTime());
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[16384];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        zipOutputStream.write(bArr, 0, i);
                    }
                }
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                if (fileCreateTempFile.setReadOnly()) {
                    if (fileCreateTempFile.renameTo(extractedDex)) {
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Failed to rename \"");
                    sb2.append(fileCreateTempFile.getAbsolutePath());
                    sb2.append("\" to \"");
                    sb2.append(extractedDex.getAbsolutePath());
                    sb2.append("\"");
                    throw new IOException(StringBuilderCache.release(sb2));
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Failed to mark readonly \"");
                sb3.append(fileCreateTempFile.getAbsolutePath());
                sb3.append("\" (tmp of \"");
                sb3.append(extractedDex.getAbsolutePath());
                sb3.append("\")");
                throw new IOException(StringBuilderCache.release(sb3));
            } catch (Throwable th) {
                zipOutputStream.close();
                throw th;
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException e) {
                MiraLogger.LIZIZ("mira/install", "Plugin-MultiDex Failed to close resource", e);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileCreateTempFile);
        }
    }

    public static void LJIIIZ(long j, String str, String str2, int i, List list) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(Mira.LIZ, "plugin-multidex.version", 0).edit();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(".crc");
        editorEdit.putLong(StringBuilderCache.release(sb2), j);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(".name");
        editorEdit.putString(StringBuilderCache.release(sb3), str2);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease);
        sb4.append(".dex.number");
        ArrayList arrayList = (ArrayList) list;
        editorEdit.putInt(StringBuilderCache.release(sb4), arrayList.size());
        Iterator it = arrayList.iterator();
        int i2 = 2;
        while (it.hasNext()) {
            ExtractedDex extractedDex = (ExtractedDex) it.next();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease);
            sb5.append(".dex.crc.");
            sb5.append(i2);
            editorEdit.putLong(StringBuilderCache.release(sb5), extractedDex.crc);
            i2++;
        }
        editorEdit.commit();
    }
}
