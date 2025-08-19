package com.huawei.secure.android.common.encrypt.hash;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes3.dex */
public abstract class HMACSHA256 {
    public static String hmacSHA256Encrypt(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return hmacSHA256Encrypt(str, HexUtil.hexStr2ByteArray(str2));
        }
        return "";
    }

    public static String hmacSHA256Encrypt(String str, byte[] bArr) throws NoSuchAlgorithmException, InvalidKeyException {
        if (!TextUtils.isEmpty(str) && bArr != null) {
            if (bArr.length < 32) {
                b.b("HMACSHA256", "hmac key length is not right");
                return "";
            }
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "HmacSHA256");
                Mac mac = Mac.getInstance(secretKeySpec.getAlgorithm());
                mac.init(secretKeySpec);
                return HexUtil.byteArray2HexStr(mac.doFinal(str.getBytes("UTF-8")));
            } catch (UnsupportedEncodingException | InvalidKeyException | NoSuchAlgorithmException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hmacsha256 encrypt exception");
                sb.append(e.getMessage());
                b.b("HMACSHA256", StringBuilderCache.release(sb));
            }
        }
        return "";
    }
}
