package com.ss.android.ml;

import O.O;
import X.C13A3;
import X.C13AW;
import X.C13C6;
import X.C13JF;
import X.C200073139w;
import X.C20010713Be;
import bytedance.io.BdFile;
import bytedance.io.exception.IllegalPathException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;

/* loaded from: classes36.dex */
public class Utils {
    public static boolean LIZ;
    public static final char[] LIZIZ = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static void LIZIZ(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ml.Utils", "cloqui1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void ensureNotReachHere(Throwable th) {
        C13AW c13aw;
        C20010713Be c20010713Be = C13A3.LIZ().LIZ;
        if (c20010713Be != null && (c13aw = c20010713Be.LJFF) != null) {
            c13aw.ensureNotReachHere(th, "ml-evaluator");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(java.lang.String r7) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            r5 = -1
            java.lang.String r6 = ""
            if (r0 != 0) goto L34
            java.net.URL r0 = new java.net.URL     // Catch: java.net.MalformedURLException -> L21
            r0.<init>(r7)     // Catch: java.net.MalformedURLException -> L21
            java.lang.String r1 = r0.getPath()     // Catch: java.net.MalformedURLException -> L21
            r0 = 47
            int r0 = r1.lastIndexOf(r0)     // Catch: java.net.MalformedURLException -> L21
            if (r0 == r5) goto L34
            int r0 = r0 + 1
            java.lang.String r2 = r1.substring(r0)     // Catch: java.net.MalformedURLException -> L21
            goto L35
        L21:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.ml.Utils"
            java.lang.String r2 = "gna"
            java.lang.String r1 = "java/net/MalformedURLException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "ml#evaluator"
            java.lang.String r0 = "Utils getName error!"
            X.C200073139w.LIZ(r1, r0, r4)
        L34:
            r2 = r6
        L35:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L3c
            return r6
        L3c:
            java.lang.String r0 = "."
            int r1 = r2.indexOf(r0)
            if (r1 != r5) goto L45
            return r6
        L45:
            r0 = 0
            java.lang.String r0 = r2.substring(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ml.Utils.LIZJ(java.lang.String):java.lang.String");
    }

    public static String LIZLLL(String str) {
        String string = null;
        if (str == null) {
            return null;
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                char[] cArr = LIZIZ;
                sb.append(cArr[(b & 240) >> 4]);
                sb.append(cArr[b & 15]);
            }
            string = sb.toString();
            return string;
        } catch (NoSuchAlgorithmException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ml.Utils", "mdhex", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            return string;
        }
    }

    public static File LJ(String str) {
        C20010713Be c20010713Be;
        try {
            C13A3 c13a3LIZ = C13A3.LIZ();
            BdFile bdFile = null;
            if (c13a3LIZ != null) {
                c20010713Be = c13a3LIZ.LIZ;
            } else {
                c20010713Be = null;
            }
            if (c20010713Be != null && c20010713Be.LJI != null) {
                try {
                    bdFile = new BdFile(str);
                } catch (IllegalPathException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.inf1.ml_.mln", "nefi", "bytedance/io/exception/IllegalPathException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, O.C("newFile 1 error path:", str));
                }
                if (bdFile != null) {
                    return bdFile;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ml.Utils", "nefi", "java/lang/Throwable", ProfileManager.VERSION);
            C200073139w.LIZ("ml#evaluator", O.C("newFile(String path) path:", str), th);
        }
        return new File(str);
    }

    public static File LJFF(String str, String str2) {
        C20010713Be c20010713Be;
        C13C6 c13c6;
        try {
            C13A3 c13a3LIZ = C13A3.LIZ();
            if (c13a3LIZ != null) {
                c20010713Be = c13a3LIZ.LIZ;
            } else {
                c20010713Be = null;
            }
            if (c20010713Be != null && (c13c6 = c20010713Be.LJI) != null) {
                BdFile bdFileLIZ = ((C13JF) c13c6).LIZ(str, str2);
                if (bdFileLIZ != null) {
                    return bdFileLIZ;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ml.Utils", "nefi", "java/lang/Throwable", ProfileManager.VERSION);
            C200073139w.LIZ("ml#evaluator", O.C("newFile(String dir, String name) dir:", str, " name:", str2), th);
        }
        return new File(str, str2);
    }

    public static File LJI(File file, ZipEntry zipEntry) throws IOException {
        String name = zipEntry.getName();
        File file2 = new File(file, name);
        String canonicalPath = file2.getCanonicalPath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(file.getCanonicalPath());
        sb.append(File.separator);
        if (canonicalPath.startsWith(StringBuilderCache.release(sb))) {
            return file2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Illegal targetPath:");
        sb2.append(file);
        sb2.append(" name: ");
        sb2.append(name);
        throw new ZipException(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00d6 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r13, java.lang.String r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ml.Utils.LIZ(java.lang.String, java.lang.String):boolean");
    }

    public static void LJII(File file, File file2) throws Throwable {
        ZipFile zipFile;
        ZipFile zipFile2 = null;
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                file2.mkdirs();
                zipFile = new ZipFile(file);
            } catch (Exception e) {
                e = e;
            }
        } finally {
            th = th;
            if (zipFile == null) {
            }
            zipFile.close();
            throw th;
        }
        try {
            byte[] bArr = new byte[2048];
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            BufferedInputStream bufferedInputStream = null;
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                if (!zipEntryNextElement.getName().contains("../")) {
                    File fileLJI = LJI(file2, zipEntryNextElement);
                    if (zipEntryNextElement.isDirectory()) {
                        fileLJI.mkdirs();
                    } else {
                        File parentFile = fileLJI.getParentFile();
                        if (!parentFile.exists()) {
                            parentFile.mkdirs();
                        }
                        fileLJI.createNewFile();
                        try {
                            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(zipFile.getInputStream(zipEntryNextElement));
                            try {
                                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(fileLJI), 2048);
                                while (true) {
                                    try {
                                        int i = bufferedInputStream2.read(bArr, 0, 2048);
                                        if (i == -1) {
                                            break;
                                        } else {
                                            bufferedOutputStream2.write(bArr, 0, i);
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        bufferedOutputStream = bufferedOutputStream2;
                                        bufferedInputStream = bufferedInputStream2;
                                        if (bufferedOutputStream != null) {
                                            bufferedOutputStream.close();
                                        }
                                        if (bufferedInputStream != null) {
                                            bufferedInputStream.close();
                                        }
                                        throw th;
                                    }
                                }
                                bufferedOutputStream2.flush();
                                bufferedOutputStream2.close();
                                bufferedInputStream2.close();
                                bufferedOutputStream = bufferedOutputStream2;
                                bufferedInputStream = bufferedInputStream2;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                }
            }
            zipFile.close();
            file2.getPath();
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.a.ml.Utils", "unz", "java/lang/Exception", ProfileManager.VERSION);
            if (e instanceof IOException) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                throw e;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            throw new IOException("Error when decompressing zip file.", e);
        } catch (Throwable th4) {
            th = th4;
            zipFile.close();
            throw th;
        }
    }
}
