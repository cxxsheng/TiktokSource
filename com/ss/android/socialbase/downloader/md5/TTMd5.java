package com.ss.android.socialbase.downloader.md5;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.security.MessageDigest;

/* loaded from: classes35.dex */
public class TTMd5 {
    public static final char[] HEX_CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static class TTMd5Args {
        public String realMd5;
        public int sampleCount;
        public long sampleSize;
        public int versionMain;
        public int versionSub;

        public TTMd5Args() {
        }
    }

    public static class FileRandomAccess implements IRandomAccess {
        public final RandomAccessFile accessFile;

        @Override // com.ss.android.socialbase.downloader.md5.IRandomAccess
        public void close() throws IOException {
            this.accessFile.close();
        }

        @Override // com.ss.android.socialbase.downloader.md5.IRandomAccess
        public long length() {
            return this.accessFile.length();
        }

        public FileRandomAccess(File file) {
            this.accessFile = new RandomAccessFile(file, "r");
        }

        @Override // com.ss.android.socialbase.downloader.md5.IRandomAccess
        public void seek(long j, long j2) throws IOException {
            this.accessFile.seek(j);
        }

        @Override // com.ss.android.socialbase.downloader.md5.IRandomAccess
        public int read(byte[] bArr, int i, int i2) {
            return this.accessFile.read(bArr, i, i2);
        }
    }

    public static String md5(File file) {
        return ttmd5(file, -1, -1L);
    }

    public static String encryptionNum(long j) {
        return Long.toHexString((j << 4) + 31);
    }

    public static String ttmd5(File file) {
        return ttmd5(file, 9, 8192L);
    }

    public static String ttmd5(IRandomAccess iRandomAccess) {
        return ttmd5(iRandomAccess, 9, 8192L);
    }

    public static long decryptNum(String str) {
        try {
            return (Long.parseLong(str, 16) - 31) >> 4;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.md5.TTMd5", "decryptNum", "java/lang/Throwable", ProfileManager.VERSION);
            throw new RuntimeException(O.C("ttmd5 decryptNum error, num = ", str));
        }
    }

    public static String toHexString(byte[] bArr) {
        if (bArr != null) {
            int length = bArr.length * 2;
            char[] cArr = new char[length];
            int i = 0;
            for (byte b : bArr) {
                int i2 = b & 255;
                int i3 = i + 1;
                char[] cArr2 = HEX_CHARS;
                cArr[i] = cArr2[i2 >> 4];
                i = i3 + 1;
                cArr[i3] = cArr2[i2 & 15];
            }
            return new String(cArr, 0, length);
        }
        throw new NullPointerException("bytes is null");
    }

    public static TTMd5Args parserTTMd5Args(String str) throws NumberFormatException {
        if (!str.startsWith("ttmd5:")) {
            return null;
        }
        String[] strArrSplit = str.split(";");
        String[] strArrSplit2 = strArrSplit[0].split(Constants.COLON_SEPARATOR);
        TTMd5Args tTMd5Args = new TTMd5Args();
        int i = Integer.parseInt(strArrSplit2[1]);
        tTMd5Args.versionMain = i;
        if (i > 1) {
            return tTMd5Args;
        }
        tTMd5Args.versionSub = Integer.parseInt(strArrSplit2[2]);
        String[] strArrSplit3 = strArrSplit2[3].split("g");
        tTMd5Args.sampleCount = (int) decryptNum(strArrSplit3[0]);
        tTMd5Args.sampleSize = decryptNum(strArrSplit3[1]);
        tTMd5Args.realMd5 = strArrSplit[1];
        return tTMd5Args;
    }

    public static int checkMd5(String str, File file) {
        return checkMd5(str, file, null);
    }

    public static String ttmd5(IRandomAccess iRandomAccess, int i) {
        return ttmd5(iRandomAccess, i, 8192L);
    }

    public static int checkMd5(File file, File file2) {
        if (file != null && file2 != null) {
            try {
                if (file.exists() && file2.exists()) {
                    if (file == file2) {
                        return 0;
                    }
                    if (_ttmd5(file, 9, 8192L).equals(_ttmd5(file2, 9, 8192L))) {
                        return 0;
                    }
                    return 1;
                }
                return 5;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.md5.TTMd5", "checkMd5", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return 99;
            }
        }
        return 5;
    }

    public static String generateTTMd5Tag(int i, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttmd5:1:1:");
        sb.append(encryptionNum(i));
        sb.append("g");
        sb.append(encryptionNum(j));
        return StringBuilderCache.release(sb);
    }

    public static String ttmd5(File file, int i) {
        return ttmd5(file, i, 8192L);
    }

    public static String _ttmd5(File file, int i, long j) {
        return _ttmd5(new FileRandomAccess(file), i, j);
    }

    public static String ttmd5(File file, int i, long j) {
        if (file != null) {
            try {
                if (file.exists()) {
                    return _ttmd5(file, i, j);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.md5.TTMd5", "ttmd5", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return "";
    }

    public static String _ttmd5(IRandomAccess iRandomAccess, int i, long j) throws Throwable {
        int i2 = i;
        long j2 = j;
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        if (messageDigest == null) {
            return "";
        }
        try {
            long length = iRandomAccess.length();
            if (i2 <= 0 || j2 <= 0 || i2 * j2 > (8 * length) / 10) {
                j2 = length;
                i2 = 1;
            }
            byte[] bArr = new byte[8192];
            long j3 = 0;
            updateSample(iRandomAccess, messageDigest, bArr, 0L, j2);
            if (i2 > 2) {
                int i3 = i2 - 1;
                try {
                    long j4 = (length - (i2 * j2)) / i3;
                    for (int i4 = 1; i4 < i3; i4++) {
                        j3 += j2 + j4;
                        updateSample(iRandomAccess, messageDigest, bArr, j3, j2);
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        iRandomAccess.close();
                        throw th;
                    } finally {
                        CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.md5.TTMd5", "_ttmd5", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
            if (i2 > 1) {
                updateSample(iRandomAccess, messageDigest, bArr, length - j2, j2);
            }
            try {
                String hexString = toHexString(messageDigest.digest());
                if (i2 == 1 && j2 == length) {
                    try {
                        iRandomAccess.close();
                        return hexString;
                    } catch (Throwable th2) {
                        return hexString;
                    }
                }
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(generateTTMd5Tag(i2, j2));
                    sb.append(";");
                    sb.append(hexString);
                    String strRelease = StringBuilderCache.release(sb);
                    try {
                        iRandomAccess.close();
                        return strRelease;
                    } catch (Throwable th22) {
                        return strRelease;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    iRandomAccess.close();
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public static int checkMd5(String str, File file, IRandomAccess iRandomAccess) {
        int i;
        long j;
        String str_ttmd5;
        if (str != null && str.length() != 0) {
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.md5.TTMd5", "checkMd5", "java/lang/Throwable", ProfileManager.VERSION);
                return 99;
            }
            if (iRandomAccess != null) {
                if (iRandomAccess.length() <= 0) {
                    try {
                        iRandomAccess.close();
                        return 5;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.soc26.dow.md5.TTMd5", "checkMd5", "java/lang/Throwable", ProfileManager.VERSION);
                        return 5;
                    }
                }
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.md5.TTMd5", "checkMd5", "java/lang/Throwable", ProfileManager.VERSION);
                return 99;
            }
            if (file == null || !file.exists()) {
                return 5;
            }
            try {
                TTMd5Args tTMd5Args = parserTTMd5Args(str);
                if (tTMd5Args != null) {
                    if (tTMd5Args.versionMain > 1) {
                        return 3;
                    }
                    i = tTMd5Args.sampleCount;
                    j = tTMd5Args.sampleSize;
                } else {
                    i = -1;
                    j = -1;
                }
                try {
                    if (iRandomAccess != null) {
                        str_ttmd5 = _ttmd5(iRandomAccess, i, j);
                    } else {
                        str_ttmd5 = _ttmd5(file, i, j);
                    }
                    if (str_ttmd5 != null && str_ttmd5.length() != 0) {
                        if (tTMd5Args == null || (tTMd5Args.versionMain == 1 && tTMd5Args.versionSub == 1)) {
                            if (str_ttmd5.equals(str)) {
                                return 0;
                            }
                        } else if (tTMd5Args.realMd5 != null) {
                            try {
                                TTMd5Args tTMd5Args2 = parserTTMd5Args(str_ttmd5);
                                if (tTMd5Args2 != null && tTMd5Args.sampleCount == tTMd5Args2.sampleCount && tTMd5Args.sampleSize == tTMd5Args2.sampleSize && tTMd5Args.realMd5.equals(tTMd5Args2.realMd5)) {
                                    return 0;
                                }
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.s.a.soc26.dow.md5.TTMd5", "checkMd5", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                        return 1;
                    }
                    return 6;
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.s.a.soc26.dow.md5.TTMd5", "checkMd5", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
                    return 6;
                }
            } catch (Throwable th5) {
                CatcherTrace.reportThrowable(th5, "c.s.a.soc26.dow.md5.TTMd5", "checkMd5", "java/lang/Throwable", ProfileManager.VERSION);
                return 4;
            }
        }
        return 2;
    }

    public static String ttmd5(IRandomAccess iRandomAccess, int i, long j) {
        if (iRandomAccess == null) {
            return "";
        }
        try {
            return _ttmd5(iRandomAccess, i, j);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.md5.TTMd5", "ttmd5", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return "";
        }
    }

    public static void updateSample(IRandomAccess iRandomAccess, MessageDigest messageDigest, byte[] bArr, long j, long j2) throws IOException {
        iRandomAccess.seek(j, j2);
        long j3 = 0;
        while (j3 < j2) {
            int i = iRandomAccess.read(bArr, 0, (int) Math.min(j2 - j3, bArr.length));
            if (i > 0) {
                messageDigest.update(bArr, 0, i);
                j3 += i;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateSample unexpected readCount <= 0, readCount = ");
                sb.append(i);
                sb.append(", readTotalCount = ");
                sb.append(j3);
                sb.append(", sampleSize = ");
                sb.append(j2);
                throw new IOException(StringBuilderCache.release(sb));
            }
        }
    }
}
