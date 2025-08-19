package com.huawei.secure.android.common.encrypt.rsa;

import O.O;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;

/* loaded from: classes3.dex */
public abstract class RSASign {
    public static boolean isBuildVersionHigherThan23() {
        if (Build.VERSION.SDK_INT > 23) {
            return true;
        }
        return false;
    }

    public static String sign(String str, String str2) {
        return a(str, str2, false);
    }

    public static String sign(String str, PrivateKey privateKey) {
        return a(str, privateKey, false);
    }

    public static String newSign(String str, String str2) {
        if (!isBuildVersionHigherThan23()) {
            b.b("RSASign", "sdk version is too low");
            return "";
        }
        return a(str, str2, true);
    }

    public static String newSign(String str, PrivateKey privateKey) {
        if (!isBuildVersionHigherThan23()) {
            b.b("RSASign", "sdk version is too low");
            return "";
        }
        return a(str, privateKey, true);
    }

    public static boolean verifySign(String str, String str2, String str3) {
        return a(str, str2, str3, false);
    }

    public static boolean verifySign(String str, String str2, PublicKey publicKey) {
        return a(str, str2, publicKey, false);
    }

    public static boolean newVerifySign(String str, String str2, PublicKey publicKey) {
        if (!isBuildVersionHigherThan23()) {
            b.b("RSASign", "sdk version is too low");
            return false;
        }
        return a(str, str2, publicKey, true);
    }

    public static String a(String str, String str2, boolean z) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            PrivateKey privateKey = EncryptUtil.getPrivateKey(str2);
            if (z) {
                return newSign(str, privateKey);
            }
            return sign(str, privateKey);
        }
        b.b("RSASign", "sign content or key is null");
        return "";
    }

    public static boolean newVerifySign(String str, String str2, String str3) {
        if (!isBuildVersionHigherThan23()) {
            b.b("RSASign", "sdk version is too low");
            return false;
        }
        return a(str, str2, str3, true);
    }

    public static byte[] sign(byte[] bArr, PrivateKey privateKey, boolean z) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, InvalidAlgorithmParameterException {
        Signature signature;
        byte[] bArrSign = new byte[0];
        if (bArr != null && privateKey != null && RSAEncrypt.isPrivateKeyLengthRight((RSAPrivateKey) privateKey)) {
            try {
                if (z) {
                    signature = Signature.getInstance("SHA256WithRSA/PSS");
                    signature.setParameter(new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                } else {
                    signature = Signature.getInstance("SHA256WithRSA");
                }
                signature.initSign(privateKey);
                signature.update(bArr);
                bArrSign = signature.sign();
                return bArrSign;
            } catch (InvalidAlgorithmParameterException e) {
                b.b("RSASign", O.C("sign InvalidAlgorithmParameterException: ", e.getMessage()));
                return bArrSign;
            } catch (InvalidKeyException e2) {
                b.b("RSASign", O.C("sign InvalidKeyException: ", e2.getMessage()));
                return bArrSign;
            } catch (NoSuchAlgorithmException e3) {
                b.b("RSASign", O.C("sign NoSuchAlgorithmException: ", e3.getMessage()));
                return bArrSign;
            } catch (SignatureException e4) {
                b.b("RSASign", O.C("sign SignatureException: ", e4.getMessage()));
                return bArrSign;
            } catch (Exception e5) {
                b.b("RSASign", O.C("sign Exception: ", e5.getMessage()));
                return bArrSign;
            }
        }
        b.b("RSASign", "content or privateKey is null , or length is too short");
        return bArrSign;
    }

    public static String a(String str, PrivateKey privateKey, boolean z) {
        try {
            return Base64.encodeToString(sign(str.getBytes("UTF-8"), privateKey, z), 0);
        } catch (UnsupportedEncodingException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sign UnsupportedEncodingException: ");
            sb.append(e.getMessage());
            b.b("RSASign", StringBuilderCache.release(sb));
            return "";
        }
    }

    public static boolean a(String str, String str2, String str3, boolean z) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str2)) {
            RSAPublicKey publicKey = EncryptUtil.getPublicKey(str3);
            if (z) {
                return newVerifySign(str, str2, publicKey);
            }
            return verifySign(str, str2, publicKey);
        }
        b.b("RSASign", "content or public key or sign value is null");
        return false;
    }

    public static boolean verifySign(byte[] bArr, byte[] bArr2, PublicKey publicKey, boolean z) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, InvalidAlgorithmParameterException {
        Signature signature;
        if (bArr != null && publicKey != null && bArr2 != null && RSAEncrypt.isPublicKeyLengthRight((RSAPublicKey) publicKey)) {
            try {
                if (z) {
                    signature = Signature.getInstance("SHA256WithRSA/PSS");
                    signature.setParameter(new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                } else {
                    signature = Signature.getInstance("SHA256WithRSA");
                }
                signature.initVerify(publicKey);
                signature.update(bArr);
                return signature.verify(bArr2);
            } catch (GeneralSecurityException e) {
                b.b("RSASign", O.C("check sign exception: ", e.getMessage()));
                return false;
            } catch (Exception e2) {
                b.b("RSASign", O.C("exception : ", e2.getMessage()));
                return false;
            }
        }
        b.b("RSASign", "content or publicKey is null , or length is too short");
        return false;
    }

    public static boolean a(String str, String str2, PublicKey publicKey, boolean z) {
        try {
            return verifySign(str.getBytes("UTF-8"), Base64.decode(str2, 0), publicKey, z);
        } catch (UnsupportedEncodingException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("verifySign UnsupportedEncodingException: ");
            sb.append(e.getMessage());
            b.b("RSASign", StringBuilderCache.release(sb));
            return false;
        } catch (Exception e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("base64 decode Exception : ");
            sb2.append(e2.getMessage());
            b.b("RSASign", StringBuilderCache.release(sb2));
            return false;
        }
    }
}
