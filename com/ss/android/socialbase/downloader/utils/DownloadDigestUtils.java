package com.ss.android.socialbase.downloader.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes3.dex */
public class DownloadDigestUtils {
    public static final char[] HEX_CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String toHexString(byte[] bArr) {
        if (bArr != null) {
            return toHexString(bArr, 0, bArr.length);
        }
        throw new NullPointerException("bytes is null");
    }

    public static String md5Hex(byte[] bArr) throws NoSuchAlgorithmException {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.update(bArr);
                    return toHexString(messageDigest.digest());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadDigestUtils", "mdhex", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static byte[] hexStringToBytes(String str) {
        if (str != null && str.length() % 2 != 1) {
            char[] charArray = str.toCharArray();
            int length = charArray.length;
            byte[] bArr = new byte[length / 2];
            for (int i = 0; i < length; i += 2) {
                bArr[i / 2] = (byte) ((Character.digit(charArray[i], 16) << 4) + Character.digit(charArray[i + 1], 16));
            }
            return bArr;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hexBinary needs to be even-length: ");
        sb.append(str);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static String md5Hex(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            if (messageDigest == null) {
                DownloadUtils.safeClose(null);
                return null;
            }
            fileInputStream = new FileInputStream(file);
            try {
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i = fileInputStream.read(bArr, 0, 8192);
                        if (i > 0) {
                            messageDigest.update(bArr, 0, i);
                        } else {
                            String hexString = toHexString(messageDigest.digest());
                            DownloadUtils.safeClose(fileInputStream);
                            return hexString;
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadDigestUtils", "mdhex", "java/lang/Exception", ProfileManager.VERSION);
                    DownloadUtils.safeClose(fileInputStream);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
                DownloadUtils.safeClose(fileInputStream2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            DownloadUtils.safeClose(fileInputStream2);
            throw th;
        }
    }

    public static String md5Hex(String str) throws NoSuchAlgorithmException {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.update(str.getBytes("UTF-8"));
                    return toHexString(messageDigest.digest());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadDigestUtils", "mdhex", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static String toHexString(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            if (i >= 0 && i + i2 <= bArr.length) {
                int i3 = i2 * 2;
                char[] cArr = new char[i3];
                int i4 = 0;
                for (int i5 = 0; i5 < i2; i5++) {
                    int i6 = bArr[i5 + i] & 255;
                    int i7 = i4 + 1;
                    char[] cArr2 = HEX_CHARS;
                    cArr[i4] = cArr2[i6 >> 4];
                    i4 = i7 + 1;
                    cArr[i7] = cArr2[i6 & 15];
                }
                return new String(cArr, 0, i3);
            }
            throw new IndexOutOfBoundsException();
        }
        throw new NullPointerException("bytes is null");
    }

    public static String md5Hex(byte[] bArr, int i, int i2) throws NoSuchAlgorithmException {
        if (bArr != null && i >= 0 && i2 > 0) {
            try {
                if (i + i2 <= bArr.length) {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.update(bArr, i, i2);
                    return toHexString(messageDigest.digest());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.DownloadDigestUtils", "mdhex", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
