package com.bytedance.minigame.bdp.unitycontainer.utils;

import X.AbstractC481060Imz;
import X.C481050Imy;
import X.C491680J9v;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.brotli.Brotli;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

/* loaded from: classes4.dex */
public class ZipUtils {
    public static String TAG = "ZipUtils";
    public static String brCostKey = "unity_package_decompress_br_cost";

    public enum BrotliDetectFlag {
        UNCHECKED,
        IS_BROTLI,
        NOT_BROTLI
    }

    public static boolean hasBrotliUnityMarker(byte[] bArr) {
        int i;
        int length = bArr.length;
        if (length == 0) {
            return false;
        }
        byte b = bArr[0];
        if ((b & 1) != 0) {
            if ((b & 14) != 0) {
                i = 4;
            } else {
                i = 7;
            }
        } else {
            i = 1;
        }
        int i2 = b & ((1 << i) - 1);
        int iLog = (((int) (Math.log(35) / Math.log(2.0d))) >> 3) + 1;
        int i3 = ((((((i + 1) + 2) + 1) + 2) + (iLog << 3)) + 7) >> 3;
        if (i2 == 17 || i3 > length) {
            return false;
        }
        int i4 = i2 + ((((iLog << 4) + 6) + 2240) << i);
        int i5 = 0;
        while (i5 < i3) {
            if ((bArr[i5] & 255) != (i4 & 255)) {
                return false;
            }
            i5++;
            i4 >>>= 8;
        }
        return new String(bArr, i3, 36).equals("UnityWeb Compressed Content (brotli)");
    }

    public static File newFile(File file, String str) throws IOException {
        File file2 = new File(file, str);
        String canonicalPath = file.getCanonicalPath();
        String canonicalPath2 = file2.getCanonicalPath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(canonicalPath);
        sb.append(File.separator);
        if (canonicalPath2.startsWith(StringBuilderCache.release(sb))) {
            return file2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Zip entry is outside of the target dir: ");
        sb2.append(str);
        throw new IOException(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Finally extract failed */
    public static boolean unzipV2(InputStream inputStream, File file) throws IOException {
        File parentFile;
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(inputStream));
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry != null) {
                        if (!TextUtils.isEmpty(nextEntry.getName()) && !nextEntry.getName().contains("__MACOSX")) {
                            File fileNewFile = newFile(file, nextEntry.getName());
                            if (!nextEntry.isDirectory()) {
                                parentFile = fileNewFile.getParentFile();
                            } else {
                                parentFile = fileNewFile;
                            }
                            if (parentFile != null) {
                                if (!parentFile.isDirectory() && !parentFile.mkdirs()) {
                                    String str = TAG;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("Failed to ensure directory: ");
                                    sb.append(parentFile.getAbsolutePath());
                                    BdpLogger.e(str, StringBuilderCache.release(sb));
                                }
                                if (nextEntry.isDirectory()) {
                                    continue;
                                } else {
                                    FileOutputStream fileOutputStream = new FileOutputStream(fileNewFile);
                                    while (true) {
                                        try {
                                            int i = zipInputStream.read(bArr);
                                            if (i == -1) {
                                                break;
                                            }
                                            fileOutputStream.write(bArr, 0, i);
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.mi.bd.uni8.ut.zip", "unzipV2", "java/lang/Throwable", ProfileManager.VERSION);
                                            try {
                                                fileOutputStream.close();
                                            } catch (Throwable th2) {
                                                CatcherTrace.reportThrowable(th2, "c.b.mi.bd.uni8.ut.zip", "unzipV2", "java/lang/Throwable", ProfileManager.VERSION);
                                                th.addSuppressed(th2);
                                            }
                                            throw th;
                                        }
                                    }
                                    fileOutputStream.close();
                                }
                            } else {
                                BdpLogger.e(TAG, "invalid dir path!");
                                zipInputStream.close();
                                return false;
                            }
                        }
                    } else {
                        zipInputStream.close();
                        return true;
                    }
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.mi.bd.uni8.ut.zip", "unzipV2", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    zipInputStream.close();
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.b.mi.bd.uni8.ut.zip", "unzipV2", "java/lang/Throwable", ProfileManager.VERSION);
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.bd.uni8.ut.zip", "unzipV2", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    /* JADX WARN: Finally extract failed */
    public static boolean unzipV2(File file, File file2) throws IOException {
        File parentFile;
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(file)));
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry != null) {
                        if (!TextUtils.isEmpty(nextEntry.getName()) && !nextEntry.getName().contains("__MACOSX")) {
                            File fileNewFile = newFile(file2, nextEntry.getName());
                            if (!nextEntry.isDirectory()) {
                                parentFile = fileNewFile.getParentFile();
                            } else {
                                parentFile = fileNewFile;
                            }
                            if (parentFile != null) {
                                if (!parentFile.isDirectory() && !parentFile.mkdirs()) {
                                    String str = TAG;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("Failed to ensure directory: ");
                                    sb.append(parentFile.getAbsolutePath());
                                    BdpLogger.e(str, StringBuilderCache.release(sb));
                                }
                                if (nextEntry.isDirectory()) {
                                    continue;
                                } else {
                                    FileOutputStream fileOutputStream = new FileOutputStream(fileNewFile);
                                    while (true) {
                                        try {
                                            int i = zipInputStream.read(bArr);
                                            if (i == -1) {
                                                break;
                                            }
                                            fileOutputStream.write(bArr, 0, i);
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.mi.bd.uni8.ut.zip", "unzipV2", "java/lang/Throwable", ProfileManager.VERSION);
                                            try {
                                                fileOutputStream.close();
                                            } catch (Throwable th2) {
                                                CatcherTrace.reportThrowable(th2, "c.b.mi.bd.uni8.ut.zip", "unzipV2", "java/lang/Throwable", ProfileManager.VERSION);
                                                th.addSuppressed(th2);
                                            }
                                            throw th;
                                        }
                                    }
                                    fileOutputStream.close();
                                }
                            } else {
                                BdpLogger.e(TAG, "invalid dir path!");
                                zipInputStream.close();
                                return false;
                            }
                        }
                    } else {
                        zipInputStream.close();
                        return true;
                    }
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.mi.bd.uni8.ut.zip", "unzipV2", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    zipInputStream.close();
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.b.mi.bd.uni8.ut.zip", "unzipV2", "java/lang/Throwable", ProfileManager.VERSION);
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.bd.uni8.ut.zip", "unzipV2", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static boolean unzipDefaultPkg(Context context, String str, String str2) {
        try {
            return unzipV2(context.getAssets().open(str), new File(str2));
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.bd.uni8.ut.zip", "unzipDefaultPkg", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x001f, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x001f, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x001f, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0065, code lost:
    
        r12 = r22.get(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
    
        if (r12 == null) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0079, code lost:
    
        if (r13.getSize() <= 0) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007b, code lost:
    
        r3 = new java.io.File(r12.compatSavePath());
        r2 = r3.getParentFile();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008c, code lost:
    
        if (r2.exists() != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008e, code lost:
    
        r2.mkdirs();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0094, code lost:
    
        com.bytedance.bdp.appbase.base.log.BdpLogger.i(com.bytedance.minigame.bdp.unitycontainer.utils.ZipUtils.TAG, java.lang.String.format("unzip file %s to %s", r12.getFilename(), r3.getPath()));
        r11 = new java.io.BufferedOutputStream(new java.io.FileOutputStream(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bd, code lost:
    
        r4 = r10.getInputStream(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c3, code lost:
    
        r2 = new byte[4096];
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c5, code lost:
    
        r1 = r4.read(r2, 0, 4096);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c9, code lost:
    
        if (r1 < 0) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00cb, code lost:
    
        r11.write(r2, 0, r1);
        r11.flush();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d2, code lost:
    
        r4.close();
        r11.close();
        r17 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00dc, code lost:
    
        r17 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e0, code lost:
    
        r2 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e1, code lost:
    
        r17 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e4, code lost:
    
        r17 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e8, code lost:
    
        r2 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e9, code lost:
    
        r17 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ec, code lost:
    
        r2 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0162 A[Catch: IOException -> 0x016b, TryCatch #6 {IOException -> 0x016b, blocks: (B:62:0x015d, B:64:0x0162, B:66:0x0167), top: B:91:0x015d }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0167 A[Catch: IOException -> 0x016b, TryCatch #6 {IOException -> 0x016b, blocks: (B:62:0x015d, B:64:0x0162, B:66:0x0167), top: B:91:0x015d }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a5 A[Catch: IOException -> 0x01ae, TryCatch #4 {IOException -> 0x01ae, blocks: (B:75:0x01a5, B:77:0x01aa, B:73:0x01a0), top: B:89:0x01a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01aa A[Catch: IOException -> 0x01ae, TryCatch #4 {IOException -> 0x01ae, blocks: (B:75:0x01a5, B:77:0x01aa, B:73:0x01a0), top: B:89:0x01a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a0 A[EXC_TOP_SPLITTER, PHI: r4 r10 r17
      0x01a0: PHI (r4v1 java.io.InputStream) = (r4v4 java.io.InputStream), (r4v12 java.io.InputStream), (r4v14 java.io.InputStream), (r4v16 java.io.InputStream) binds: [B:72:0x019e, B:83:0x01a0, B:38:0x00e4, B:35:0x00dc] A[DONT_GENERATE, DONT_INLINE]
      0x01a0: PHI (r10v2 java.util.zip.ZipFile) = 
      (r10v4 java.util.zip.ZipFile)
      (r10v6 java.util.zip.ZipFile)
      (r10v6 java.util.zip.ZipFile)
      (r10v6 java.util.zip.ZipFile)
     binds: [B:72:0x019e, B:83:0x01a0, B:38:0x00e4, B:35:0x00dc] A[DONT_GENERATE, DONT_INLINE]
      0x01a0: PHI (r17v1 java.io.BufferedOutputStream) = 
      (r17v3 java.io.BufferedOutputStream)
      (r17v9 java.io.BufferedOutputStream)
      (r17v11 java.io.BufferedOutputStream)
      (r17v13 java.io.BufferedOutputStream)
     binds: [B:72:0x019e, B:83:0x01a0, B:38:0x00e4, B:35:0x00dc] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener.UCResult unzipFiles(com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao r20, java.lang.String r21, java.util.List<com.bytedance.minigame.nativegame.downloader.config.SFileInfo> r22) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.bdp.unitycontainer.utils.ZipUtils.unzipFiles(com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao, java.lang.String, java.util.List):com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener$UCResult");
    }

    public static boolean unzipV2AndBrotliDecompress(File file, File file2, boolean z, Map<String, Object> map) {
        byte[] bArr;
        long jCurrentTimeMillis;
        File parentFile;
        boolean z2;
        FileOutputStream fileOutputStream;
        StreamedWasmIntegrityChecker streamedWasmIntegrityChecker = new StreamedWasmIntegrityChecker();
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(file)));
            try {
                bArr = new byte[8192];
                jCurrentTimeMillis = 0;
            } catch (Throwable th) {
                th = th;
            }
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry != null) {
                    if (!TextUtils.isEmpty(nextEntry.getName()) && !nextEntry.getName().contains("__MACOSX")) {
                        file2 = file2;
                        File fileNewFile = newFile(file2, nextEntry.getName());
                        if (!nextEntry.isDirectory()) {
                            parentFile = fileNewFile.getParentFile();
                        } else {
                            parentFile = fileNewFile;
                        }
                        if (parentFile != null) {
                            if (!parentFile.isDirectory()) {
                                try {
                                    if (!parentFile.mkdirs()) {
                                        String str = TAG;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("Failed to ensure directory: ");
                                        sb.append(parentFile.getAbsolutePath());
                                        BdpLogger.e(str, StringBuilderCache.release(sb));
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                            if (nextEntry.isDirectory()) {
                                continue;
                            } else {
                                BrotliDetectFlag brotliDetectFlag = BrotliDetectFlag.UNCHECKED;
                                byte[] bArr2 = new byte[50];
                                FileOutputStream fileOutputStream2 = new FileOutputStream(fileNewFile);
                                int i = 0;
                                while (true) {
                                    try {
                                        int i2 = zipInputStream.read(bArr);
                                        if (i2 != -1) {
                                            if (z && brotliDetectFlag == BrotliDetectFlag.UNCHECKED && i < 50) {
                                                int iMin = Math.min(i2, 50 - i);
                                                try {
                                                    System.arraycopy(bArr, 0, bArr2, i, iMin);
                                                    i += iMin;
                                                    if (i >= 50) {
                                                        if (hasBrotliUnityMarker(bArr2)) {
                                                            brotliDetectFlag = BrotliDetectFlag.IS_BROTLI;
                                                        } else {
                                                            brotliDetectFlag = BrotliDetectFlag.NOT_BROTLI;
                                                        }
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    CatcherTrace.reportThrowable(th, "c.b.mi.bd.uni8.ut.zip", "unzipV2AndBrotliDecompress", "java/lang/Throwable", ProfileManager.VERSION);
                                                    try {
                                                        fileOutputStream2.close();
                                                    } catch (Throwable th4) {
                                                        CatcherTrace.reportThrowable(th4, "c.b.mi.bd.uni8.ut.zip", "unzipV2AndBrotliDecompress", "java/lang/Throwable", ProfileManager.VERSION);
                                                        th.addSuppressed(th4);
                                                    }
                                                    throw th;
                                                }
                                            }
                                            fileOutputStream2.write(bArr, 0, i2);
                                        } else {
                                            try {
                                                break;
                                            } catch (Throwable th5) {
                                                th = th5;
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                    }
                                }
                                fileOutputStream2.close();
                                if (z && brotliDetectFlag == BrotliDetectFlag.IS_BROTLI) {
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    boolean zEndsWith = fileNewFile.getName().toLowerCase().endsWith(".wasm");
                                    if (zEndsWith) {
                                        streamedWasmIntegrityChecker.reset();
                                    }
                                    File fileCreateTempFile = File.createTempFile("brotli_decompress_", ".tmp", file2);
                                    String str2 = TAG;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("brotli pre decompress data v3 from ");
                                    sb2.append(fileCreateTempFile.getAbsolutePath());
                                    sb2.append(" to: ");
                                    sb2.append(fileNewFile.getAbsolutePath());
                                    BdpLogger.d(str2, StringBuilderCache.release(sb2));
                                    try {
                                        fileOutputStream = new FileOutputStream(fileCreateTempFile);
                                    } catch (IOException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.mi.bd.uni8.ut.zip", "unzipV2AndBrotliDecompress", "java/io/IOException", ProfileManager.VERSION);
                                        String str3 = TAG;
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("brotli pre decompress data error: ");
                                        sb3.append(fileNewFile.getName());
                                        BdpLogger.e(str3, StringBuilderCache.release(sb3));
                                        BdpLogger.e(TAG, e);
                                        z2 = true;
                                    }
                                    try {
                                        InputStream inputStreamDecompress = Brotli.decompress(new FileInputStream(fileNewFile));
                                        while (true) {
                                            int i3 = inputStreamDecompress.read(bArr);
                                            if (i3 == -1) {
                                                break;
                                            }
                                            fileOutputStream.write(bArr, 0, i3);
                                            if (zEndsWith) {
                                                streamedWasmIntegrityChecker.parse(bArr, 0, i3);
                                            }
                                        }
                                        inputStreamDecompress.close();
                                        fileOutputStream.close();
                                        z2 = false;
                                        if (zEndsWith) {
                                            z2 |= !streamedWasmIntegrityChecker.isSectionComplete();
                                        }
                                        if (z2) {
                                            if (fileCreateTempFile.exists()) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileCreateTempFile);
                                            }
                                        } else {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileNewFile);
                                            fileCreateTempFile.renameTo(fileNewFile);
                                            String str4 = TAG;
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("brotli pre data success: ");
                                            sb4.append(fileNewFile.getName());
                                            BdpLogger.d(str4, StringBuilderCache.release(sb4));
                                        }
                                        jCurrentTimeMillis += System.currentTimeMillis() - jCurrentTimeMillis2;
                                    } catch (Throwable th7) {
                                        CatcherTrace.reportThrowable(th7, "c.b.mi.bd.uni8.ut.zip", "unzipV2AndBrotliDecompress", "java/lang/Throwable", ProfileManager.VERSION);
                                        try {
                                            fileOutputStream.close();
                                        } catch (Throwable th8) {
                                            CatcherTrace.reportThrowable(th8, "c.b.mi.bd.uni8.ut.zip", "unzipV2AndBrotliDecompress", "java/lang/Throwable", ProfileManager.VERSION);
                                            th7.addSuppressed(th8);
                                        }
                                        throw th7;
                                    }
                                }
                            }
                        } else {
                            BdpLogger.e(TAG, "invalid dir path!");
                            zipInputStream.close();
                            return false;
                        }
                        th = th2;
                        CatcherTrace.reportThrowable(th, "c.b.mi.bd.uni8.ut.zip", "unzipV2AndBrotliDecompress", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            zipInputStream.close();
                        } catch (Throwable th9) {
                            CatcherTrace.reportThrowable(th9, "c.b.mi.bd.uni8.ut.zip", "unzipV2AndBrotliDecompress", "java/lang/Throwable", ProfileManager.VERSION);
                            th.addSuppressed(th9);
                        }
                        throw th;
                    }
                } else {
                    if (map != null && jCurrentTimeMillis > 0) {
                        map.put(brCostKey, Long.valueOf(jCurrentTimeMillis));
                    }
                    zipInputStream.close();
                    return true;
                }
            }
        } catch (IOException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.mi.bd.uni8.ut.zip", "unzipV2AndBrotliDecompress", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0232 A[Catch: IOException -> 0x023b, TryCatch #15 {IOException -> 0x023b, blocks: (B:108:0x022d, B:110:0x0232, B:112:0x0237), top: B:143:0x022d }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0237 A[Catch: IOException -> 0x023b, TRY_LEAVE, TryCatch #15 {IOException -> 0x023b, blocks: (B:108:0x022d, B:110:0x0232, B:112:0x0237), top: B:143:0x022d }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0296 A[Catch: IOException -> 0x029f, TryCatch #29 {IOException -> 0x029f, blocks: (B:123:0x0291, B:125:0x0296, B:127:0x029b), top: B:153:0x0291 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x029b A[Catch: IOException -> 0x029f, TRY_LEAVE, TryCatch #29 {IOException -> 0x029f, blocks: (B:123:0x0291, B:125:0x0296, B:127:0x029b), top: B:153:0x0291 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x022d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0291 A[EXC_TOP_SPLITTER, PHI: r5 r10 r11 r13 r16 r19
      0x0291: PHI (r5v3 int) = (r5v7 int), (r5v20 int), (r5v23 int) binds: [B:122:0x028f, B:43:0x0120, B:65:0x0155] A[DONT_GENERATE, DONT_INLINE]
      0x0291: PHI (r10v4 java.util.zip.ZipFile) = (r10v5 java.util.zip.ZipFile), (r10v8 java.util.zip.ZipFile), (r10v8 java.util.zip.ZipFile) binds: [B:122:0x028f, B:43:0x0120, B:65:0x0155] A[DONT_GENERATE, DONT_INLINE]
      0x0291: PHI (r11v2 java.io.InputStream) = (r11v4 java.io.InputStream), (r11v11 java.io.InputStream), (r11v16 java.io.InputStream) binds: [B:122:0x028f, B:43:0x0120, B:65:0x0155] A[DONT_GENERATE, DONT_INLINE]
      0x0291: PHI (r13v4 char) = (r13v8 char), (r13v16 char), (r13v20 char) binds: [B:122:0x028f, B:43:0x0120, B:65:0x0155] A[DONT_GENERATE, DONT_INLINE]
      0x0291: PHI (r16v2 java.io.BufferedOutputStream) = (r16v4 java.io.BufferedOutputStream), (r16v16 java.io.BufferedOutputStream), (r16v24 java.io.BufferedOutputStream) binds: [B:122:0x028f, B:43:0x0120, B:65:0x0155] A[DONT_GENERATE, DONT_INLINE]
      0x0291: PHI (r19v2 boolean) = (r19v6 boolean), (r19v14 boolean), (r19v23 boolean) binds: [B:122:0x028f, B:43:0x0120, B:65:0x0155] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x007c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener.UCResult unzip_libraries(com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion r25, com.bytedance.bdp.bdpbase.schema.SchemaInfo r26, com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo r27, java.lang.String r28, java.lang.String r29) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 751
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.bdp.unitycontainer.utils.ZipUtils.unzip_libraries(com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion, com.bytedance.bdp.bdpbase.schema.SchemaInfo, com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo, java.lang.String, java.lang.String):com.bytedance.minigame.bdp.unitycontainer.launch.LaunchSchedulerListener$UCResult");
    }

    public static LaunchSchedulerListener.UCResult unzip(GameEngineVersion gameEngineVersion, String str, String str2, String str3, String str4, String str5) throws IOException {
        String parent = str5;
        LaunchSchedulerListener.UCResult uCResult = LaunchSchedulerListener.UCResult.UnzipSuccess;
        try {
            ZipFile zipFile = new ZipFile(str4);
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                if (TextUtils.isEmpty(parent)) {
                    parent = new File(str4).getParent();
                }
                if (!C491680J9v.LJII(parent)) {
                    C491680J9v.LIZIZ(parent);
                }
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    if (!TextUtils.isEmpty(zipEntryNextElement.getName()) && !zipEntryNextElement.getName().contains("__MACOSX")) {
                        if (zipEntryNextElement.isDirectory()) {
                            Map<String, AbstractC481060Imz> map = C481050Imy.LIZ;
                            C491680J9v.LIZIZ(C481050Imy.LIZIZ(gameEngineVersion, str, str2, str3, parent, zipEntryNextElement.getName()));
                        } else {
                            File fileNewFile = newFile(new File(parent), zipEntryNextElement.getName());
                            File file = new File(fileNewFile.getAbsolutePath());
                            if (!file.exists()) {
                                File parentFile = file.getParentFile();
                                if (!parentFile.exists()) {
                                    parentFile.mkdirs();
                                }
                            }
                            BufferedInputStream bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(zipEntryNextElement));
                            FileOutputStream fileOutputStream = new FileOutputStream(fileNewFile);
                            while (bufferedInputStream.available() > 0) {
                                fileOutputStream.write(bufferedInputStream.read());
                            }
                            fileOutputStream.close();
                        }
                    }
                }
                zipFile.close();
                return uCResult;
            } finally {
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.bd.uni8.ut.zip", "unz", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            BdpLogger.e(TAG, e);
            return LaunchSchedulerListener.UCResult.UnzipException;
        }
    }
}
