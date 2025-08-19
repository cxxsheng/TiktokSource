package com.huawei.secure.android.common.encrypt.hash;

import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes3.dex */
public final class SHA {
    public static final String[] d = {"SHA-256", "SHA-384", "SHA-512"};

    public static String sha256Encrypt(String str) {
        return shaEncrypt(str, "SHA-256");
    }

    public static boolean a(String str) {
        for (String str2 : d) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean validateSHA256(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return str2.equals(sha256Encrypt(str));
        }
        return false;
    }

    public static String shaEncrypt(String str, String str2) throws NoSuchAlgorithmException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (!a(str2)) {
                b.b("SHA", "algorithm is not safe or legal");
                return "";
            }
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(str2);
                messageDigest.update(str.getBytes("UTF-8"));
                return HexUtil.byteArray2HexStr(messageDigest.digest());
            } catch (UnsupportedEncodingException unused) {
                b.b("SHA", "Error in generate SHA UnsupportedEncodingException");
                return "";
            } catch (NoSuchAlgorithmException unused2) {
                b.b("SHA", "Error in generate SHA NoSuchAlgorithmException");
                return "";
            }
        }
        b.b("SHA", "content or algorithm is null.");
        return "";
    }

    public static boolean validateSHA(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            return str2.equals(shaEncrypt(str, str3));
        }
        return false;
    }
}
