package com.huawei.secure.android.common.encrypt.keystore.aes;

import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

/* loaded from: classes3.dex */
public class AesCbcKS {
    public static Map<String, SecretKey> g = new HashMap();

    public static boolean a() {
        return true;
    }

    public static SecretKey b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (g.get(str) == null) {
            a(str);
        }
        return g.get(str);
    }

    public static synchronized SecretKey a(String str) {
        SecretKey secretKeyGenerateKey;
        b.c("AesCbcKS", "load key");
        secretKeyGenerateKey = null;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                                    keyStore.load(null);
                                    Key key = keyStore.getKey(str, null);
                                    if (key != null && (key instanceof SecretKey)) {
                                        secretKeyGenerateKey = (SecretKey) key;
                                    } else {
                                        b.c("AesCbcKS", "generate key");
                                        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                                        keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("CBC").setEncryptionPaddings("PKCS7Padding").setKeySize(256).build());
                                        secretKeyGenerateKey = keyGenerator.generateKey();
                                    }
                                } catch (Exception e) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("Exception: ");
                                    sb.append(e.getMessage());
                                    b.b("AesCbcKS", StringBuilderCache.release(sb));
                                }
                            } catch (NoSuchAlgorithmException e2) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("NoSuchAlgorithmException: ");
                                sb2.append(e2.getMessage());
                                b.b("AesCbcKS", StringBuilderCache.release(sb2));
                            }
                        } catch (NoSuchProviderException e3) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("NoSuchProviderException: ");
                            sb3.append(e3.getMessage());
                            b.b("AesCbcKS", StringBuilderCache.release(sb3));
                        }
                    } catch (CertificateException e4) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("CertificateException: ");
                        sb4.append(e4.getMessage());
                        b.b("AesCbcKS", StringBuilderCache.release(sb4));
                    }
                } catch (InvalidAlgorithmParameterException e5) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("InvalidAlgorithmParameterException: ");
                    sb5.append(e5.getMessage());
                    b.b("AesCbcKS", StringBuilderCache.release(sb5));
                }
            } catch (UnrecoverableKeyException e6) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("UnrecoverableKeyException: ");
                sb6.append(e6.getMessage());
                b.b("AesCbcKS", StringBuilderCache.release(sb6));
            }
        } catch (IOException e7) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("IOException: ");
            sb7.append(e7.getMessage());
            b.b("AesCbcKS", StringBuilderCache.release(sb7));
        } catch (KeyStoreException e8) {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("KeyStoreException: ");
            sb8.append(e8.getMessage());
            b.b("AesCbcKS", StringBuilderCache.release(sb8));
        }
        g.put(str, secretKeyGenerateKey);
        return secretKeyGenerateKey;
    }

    public static String decrypt(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                return new String(decrypt(str, HexUtil.hexStr2ByteArray(str2)), "UTF-8");
            } catch (UnsupportedEncodingException unused) {
                b.b("AesCbcKS", "encrypt: UnsupportedEncodingException");
                return "";
            }
        }
        b.b("AesCbcKS", "alias or encrypt content is null");
        return "";
    }

    public static String encrypt(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            b.b("AesCbcKS", "encrypt: content is null");
            return "";
        }
        try {
            return HexUtil.byteArray2HexStr(encrypt(str, str2.getBytes("UTF-8")));
        } catch (UnsupportedEncodingException unused) {
            b.b("AesCbcKS", "encrypt: UnsupportedEncodingException");
            return "";
        }
    }

    public static byte[] decrypt(String str, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArr2 = new byte[0];
        if (!TextUtils.isEmpty(str) && bArr != null) {
            if (!a()) {
                b.b("AesCbcKS", "sdk version is too low");
                return bArr2;
            }
            if (bArr.length <= 16) {
                b.b("AesCbcKS", "Decrypt source data is invalid.");
                return bArr2;
            }
            SecretKey secretKeyB = b(str);
            if (secretKeyB == null) {
                b.b("AesCbcKS", "decrypt secret key is null");
                return bArr2;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 16);
            try {
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
                cipher.init(2, secretKeyB, new IvParameterSpec(bArrCopyOf));
                return cipher.doFinal(bArr, 16, bArr.length - 16);
            } catch (InvalidAlgorithmParameterException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InvalidAlgorithmParameterException: ");
                sb.append(e.getMessage());
                b.b("AesCbcKS", StringBuilderCache.release(sb));
                return bArr2;
            } catch (InvalidKeyException e2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("InvalidKeyException: ");
                sb2.append(e2.getMessage());
                b.b("AesCbcKS", StringBuilderCache.release(sb2));
                return bArr2;
            } catch (NoSuchAlgorithmException e3) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("NoSuchAlgorithmException: ");
                sb3.append(e3.getMessage());
                b.b("AesCbcKS", StringBuilderCache.release(sb3));
                return bArr2;
            } catch (BadPaddingException e4) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("BadPaddingException: ");
                sb4.append(e4.getMessage());
                b.b("AesCbcKS", StringBuilderCache.release(sb4));
                return bArr2;
            } catch (IllegalBlockSizeException e5) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("IllegalBlockSizeException: ");
                sb5.append(e5.getMessage());
                b.b("AesCbcKS", StringBuilderCache.release(sb5));
                return bArr2;
            } catch (NoSuchPaddingException e6) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("NoSuchPaddingException: ");
                sb6.append(e6.getMessage());
                b.b("AesCbcKS", StringBuilderCache.release(sb6));
                return bArr2;
            } catch (Exception e7) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("Exception: ");
                sb7.append(e7.getMessage());
                b.b("AesCbcKS", StringBuilderCache.release(sb7));
                return bArr2;
            }
        }
        b.b("AesCbcKS", "alias or encrypt content is null");
        return bArr2;
    }

    public static byte[] encrypt(String str, byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArr2 = new byte[0];
        if (!TextUtils.isEmpty(str) && bArr != null) {
            if (!a()) {
                b.b("AesCbcKS", "sdk version is too low");
                return bArr2;
            }
            try {
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
                SecretKey secretKeyB = b(str);
                if (secretKeyB == null) {
                    b.b("AesCbcKS", "encrypt secret key is null");
                    return bArr2;
                }
                cipher.init(1, secretKeyB);
                byte[] bArrDoFinal = cipher.doFinal(bArr);
                byte[] iv = cipher.getIV();
                if (iv != null && iv.length == 16) {
                    byte[] bArrCopyOf = Arrays.copyOf(iv, iv.length + bArrDoFinal.length);
                    System.arraycopy(bArrDoFinal, 0, bArrCopyOf, iv.length, bArrDoFinal.length);
                    return bArrCopyOf;
                }
                b.b("AesCbcKS", "IV is invalid.");
                return bArr2;
            } catch (InvalidKeyException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InvalidKeyException: ");
                sb.append(e.getMessage());
                b.b("AesCbcKS", StringBuilderCache.release(sb));
                return bArr2;
            } catch (NoSuchAlgorithmException e2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("NoSuchAlgorithmException: ");
                sb2.append(e2.getMessage());
                b.b("AesCbcKS", StringBuilderCache.release(sb2));
                return bArr2;
            } catch (BadPaddingException e3) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("BadPaddingException: ");
                sb3.append(e3.getMessage());
                b.b("AesCbcKS", StringBuilderCache.release(sb3));
                return bArr2;
            } catch (IllegalBlockSizeException e4) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("IllegalBlockSizeException: ");
                sb4.append(e4.getMessage());
                b.b("AesCbcKS", StringBuilderCache.release(sb4));
                return bArr2;
            } catch (NoSuchPaddingException e5) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("NoSuchPaddingException: ");
                sb5.append(e5.getMessage());
                b.b("AesCbcKS", StringBuilderCache.release(sb5));
                return bArr2;
            } catch (Exception e6) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("Exception: ");
                sb6.append(e6.getMessage());
                b.b("AesCbcKS", StringBuilderCache.release(sb6));
                return bArr2;
            }
        }
        b.b("AesCbcKS", "alias or encrypt content is null");
        return bArr2;
    }
}
