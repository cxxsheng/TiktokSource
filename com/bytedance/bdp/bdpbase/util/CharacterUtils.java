package com.bytedance.bdp.bdpbase.util;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.lang.Character;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes3.dex */
public class CharacterUtils {
    public static final char[] LIZ = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String empty() {
        return "";
    }

    public static String null2Empty(String str) {
        if (str == null) {
            return empty();
        }
        return str;
    }

    public static String toHexString(int i) {
        return Integer.toHexString(i);
    }

    public static int length(String str) {
        if (str == null) {
            return 0;
        }
        return str.length();
    }

    public static final int getStringLength(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        int i2 = 0;
        for (char c : str.toCharArray()) {
            if (isChinese(c)) {
                i = 2;
            } else {
                i = 1;
            }
            i2 += i;
        }
        return i2;
    }

    public static final boolean isChinese(char c) {
        Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(c);
        if (unicodeBlockOf != Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS && unicodeBlockOf != Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS && unicodeBlockOf != Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A && unicodeBlockOf != Character.UnicodeBlock.GENERAL_PUNCTUATION && unicodeBlockOf != Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION && unicodeBlockOf != Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS) {
            return false;
        }
        return true;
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
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.cha30", "mdhex", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static String replaceBlank(String str) {
        String strReplaceAll = "";
        if (str != null) {
            try {
                strReplaceAll = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\s*|\t|\r|\n").matcher(str).replaceAll("");
                return strReplaceAll;
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.cha30", "replaceBlank", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            }
        }
        return strReplaceAll;
    }

    public static String splitCharByPoints(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            sb.append(charArray[i]);
            if (i != charArray.length - 1) {
                sb.append(".");
            }
        }
        return sb.toString();
    }

    public static String md5Hex(File file) throws Throwable {
        FileInputStream fileInputStream;
        byte[] bArrObtainBytes = TmpBufPool.obtainBytes(8192);
        FileInputStream fileInputStream2 = null;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            if (messageDigest == null) {
                TmpBufPool.recycleBytes(bArrObtainBytes);
                IOUtils.close((Closeable) null);
                return null;
            }
            fileInputStream = new FileInputStream(file);
            while (true) {
                try {
                    try {
                        int i = fileInputStream.read(bArrObtainBytes, 0, bArrObtainBytes.length);
                        if (i > 0) {
                            messageDigest.update(bArrObtainBytes, 0, i);
                        } else {
                            String hexString = toHexString(messageDigest.digest());
                            TmpBufPool.recycleBytes(bArrObtainBytes);
                            IOUtils.close(fileInputStream);
                            return hexString;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.cha30", "mdhex", "java/lang/Exception", ProfileManager.VERSION);
                        TmpBufPool.recycleBytes(bArrObtainBytes);
                        IOUtils.close(fileInputStream);
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    TmpBufPool.recycleBytes(bArrObtainBytes);
                    IOUtils.close(fileInputStream2);
                    throw th;
                }
            }
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            TmpBufPool.recycleBytes(bArrObtainBytes);
            IOUtils.close(fileInputStream2);
            throw th;
        }
    }

    public static String toAndroidStyleColor(String str) {
        int length = str.length();
        if (length != 7 && length == 4 && str.charAt(0) == '#') {
            return "#" + str.charAt(1) + str.charAt(1) + str.charAt(2) + str.charAt(2) + str.charAt(3) + str.charAt(3);
        }
        return str;
    }

    public static String toHexString(byte... bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        char[] cArr2 = new char[bArr.length * 2];
        int i = 0;
        for (int i2 : bArr) {
            if (i2 < 0) {
                i2 += 256;
            }
            int i3 = i + 1;
            cArr2[i] = cArr[i2 >>> 4];
            i = i3 + 1;
            cArr2[i3] = cArr[i2 & 15];
        }
        return new String(cArr2);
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
                    char[] cArr2 = LIZ;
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

    public static final String trimString(String str, int i, boolean z, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        for (int i2 = 0; i2 < length; i2++) {
            char c = charArray[i2];
            if (i >= 2) {
                sb.append(c);
            } else {
                if (i != 1) {
                    break;
                }
                if (!isChinese(c) || z) {
                    sb.append(c);
                }
            }
            i = isChinese(c) ? i - 2 : i - 1;
        }
        String string = sb.toString();
        if (!string.contentEquals(str) && str2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(string);
            sb2.append(str2);
            return StringBuilderCache.release(sb2);
        }
        return string;
    }
}
