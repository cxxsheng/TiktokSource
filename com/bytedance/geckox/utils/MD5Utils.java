package com.bytedance.geckox.utils;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes21.dex */
public final class MD5Utils {
    public static final MD5Utils INSTANCE = new MD5Utils();
    public static final char[] HEX_CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public final String getMD5(InputStream inputStream) {
        return getHash(inputStream, "MD5");
    }

    public final String getMD5$geckox_noasanRelease(File file) {
        return getHash(file, "MD5");
    }

    @JvmStatic
    public static final String stringToMd5(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
        messageDigest.update(bytes);
        byte[] bArrDigest = messageDigest.digest();
        return INSTANCE.toHexString(bArrDigest, 0, bArrDigest.length);
    }

    private final String getHash(File file, String str) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Throwable th) {
            th = th;
        }
        try {
            String hash = getHash(fileInputStream, str);
            CloseableUtils.close(fileInputStream);
            return hash;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            CloseableUtils.close(fileInputStream2);
            throw th;
        }
    }

    public final void check$geckox_noasanRelease(InputStream inputStream, String str) {
        if (str != null) {
            String md5 = getMD5(inputStream);
            if (!(!Intrinsics.areEqual(md5, str))) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("md5 check failed file: local md5:");
            sb.append(md5);
            sb.append(" expect md5:");
            sb.append(str);
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
        throw new RuntimeException("md5 check failed: md5 == null");
    }

    private final String getHash(InputStream inputStream, String str) throws IOException {
        byte[] bArr = new byte[8192];
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(str);
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i != -1) {
                        messageDigest.update(bArr, 0, i);
                    } else {
                        byte[] bArrDigest = messageDigest.digest();
                        return toHexString(bArrDigest, 0, bArrDigest.length);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gec5.ut.MD5Utils", "getHash", "java/lang/Exception", ProfileManager.VERSION);
                new StringBuilder();
                throw new RuntimeException(O.C("getHash error: ", e.getMessage()));
            }
        } finally {
            CloseableUtils.close(inputStream);
        }
    }

    public final void check$geckox_noasanRelease(File file, String str) {
        if (file.isFile() && str != null) {
            String mD5$geckox_noasanRelease = getMD5$geckox_noasanRelease(file);
            if (!(!Intrinsics.areEqual(mD5$geckox_noasanRelease, str))) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("md5 check failed file:");
            sb.append(file.getPath());
            sb.append(", local md5:");
            sb.append(mD5$geckox_noasanRelease);
            sb.append(", expect md5:");
            sb.append(str);
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
        throw new RuntimeException("md5 check failed: file.isFile() == false || md5 == null");
    }

    private final String toHexString(byte[] bArr, int i, int i2) {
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
}
