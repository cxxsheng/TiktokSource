package com.bytedance.minigame.merge.app.miniapp.core.launch;

import android.content.Context;
import android.util.Base64;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class OutProcessDecryptUtils {
    public static final OutProcessDecryptUtils INSTANCE = new OutProcessDecryptUtils();
    public static volatile PrivateKey privateKey;

    private final PrivateKey readPrivateKey() {
        if (privateKey == null) {
            byte[] bytes = "MIIBOwIBAAJBALo9WqslO45/EjPWz6YMAu8PBgzV9Ujk3TSQSgebYdNPLJ2u0Y69\neSj5DRk7uVplC+WkdEJGznST4OXTRZyKI9ECAwEAAQJALZlED89H67W1ETgxEyix\ntzJoetAQBE700h/Z4E7s/r1iNw5O+IVOc1qQimg8Wn4xFbfqpZ8gZ/BTOuTGY33f\nIQIhAPWdLfp7N45x2itEqdQrhvsPq5GwKLxyDIUZTlVqddA1AiEAwh1vi6HEBtkO\nCUkN+W7mDLBunuaVDkqhN7DzUgWosK0CIQCG5S7NdUMMDue9/9YuW0GlPfQC7fdR\nmGnb6AwnyXKvSQIgULA/r8EcZORQy1dMscSBaADm2rJqfzhSb33khtHHXzkCIQDz\nFxEvRREeWC/EQ8LDDSx+r8iogK/M0fww0OxS5qbxDw==".getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            privateKey = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(bytes, 0)));
        }
        PrivateKey privateKey2 = privateKey;
        Intrinsics.checkNotNull(privateKey2);
        return privateKey2;
    }

    private final byte[] decrypt(byte[] bArr) {
        try {
            return decrypt(readPrivateKey(), bArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.m.co.lau.OutProcessDecryptUtils", "dec1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    private final byte[] decrypt(PrivateKey privateKey2, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(2, privateKey2);
        return cipher.doFinal(bArr);
    }

    public final TTCode deserializeTTCode(Context context, String content) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        byte[] decodeContent = Base64.decode(content, 2);
        Intrinsics.checkNotNullExpressionValue(decodeContent, "decodeContent");
        byte[] bArrDecrypt = decrypt(decodeContent);
        if (bArrDecrypt == null || bArrDecrypt.length == 0) {
            return null;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) new String(bArrDecrypt, Charsets.UTF_8), new String[]{"#"}, false, 0, 6, (Object) null);
        if (listSplit$default.isEmpty()) {
            return null;
        }
        TTCode tTCode = new TTCode();
        tTCode.code = content;
        tTCode.i = (String) listSplit$default.get(0);
        tTCode.v = (String) listSplit$default.get(1);
        return tTCode;
    }
}
