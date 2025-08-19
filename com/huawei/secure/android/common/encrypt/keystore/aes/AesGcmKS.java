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
import javax.crypto.spec.GCMParameterSpec;

/* loaded from: classes3.dex */
public class AesGcmKS {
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
        b.c("AesGcmKS", "load key");
        secretKeyGenerateKey = null;
        try {
            try {
                try {
                    try {
                        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                        keyStore.load(null);
                        Key key = keyStore.getKey(str, null);
                        if (key instanceof SecretKey) {
                            secretKeyGenerateKey = (SecretKey) key;
                        } else {
                            b.c("AesGcmKS", "generate key");
                            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                            keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
                            secretKeyGenerateKey = keyGenerator.generateKey();
                        }
                    } catch (IOException e) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("IOException : ");
                        sb.append(e.getMessage());
                        b.b("AesGcmKS", StringBuilderCache.release(sb));
                    } catch (NoSuchAlgorithmException e2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("NoSuchAlgorithmException : ");
                        sb2.append(e2.getMessage());
                        b.b("AesGcmKS", StringBuilderCache.release(sb2));
                    }
                } catch (KeyStoreException e3) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("KeyStoreException : ");
                    sb3.append(e3.getMessage());
                    b.b("AesGcmKS", StringBuilderCache.release(sb3));
                } catch (Exception e4) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Exception: ");
                    sb4.append(e4.getMessage());
                    b.b("AesGcmKS", StringBuilderCache.release(sb4));
                }
            } catch (InvalidAlgorithmParameterException e5) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("InvalidAlgorithmParameterException : ");
                sb5.append(e5.getMessage());
                b.b("AesGcmKS", StringBuilderCache.release(sb5));
            } catch (CertificateException e6) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("CertificateException : ");
                sb6.append(e6.getMessage());
                b.b("AesGcmKS", StringBuilderCache.release(sb6));
            }
        } catch (NoSuchProviderException e7) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("NoSuchProviderException : ");
            sb7.append(e7.getMessage());
            b.b("AesGcmKS", StringBuilderCache.release(sb7));
        } catch (UnrecoverableKeyException e8) {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("UnrecoverableKeyException : ");
            sb8.append(e8.getMessage());
            b.b("AesGcmKS", StringBuilderCache.release(sb8));
        }
        g.put(str, secretKeyGenerateKey);
        return secretKeyGenerateKey;
    }

    public static byte[] decrypt(String str, byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (!TextUtils.isEmpty(str) && bArr != null) {
            if (!a()) {
                b.b("AesGcmKS", "sdk version is too low");
                return bArr2;
            }
            if (bArr.length <= 12) {
                b.b("AesGcmKS", "Decrypt source data is invalid.");
                return bArr2;
            }
            return decrypt(b(str), bArr);
        }
        b.b("AesGcmKS", "alias or encrypt content is null");
        return bArr2;
    }

    public static byte[] encrypt(String str, byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (!TextUtils.isEmpty(str) && bArr != null) {
            if (!a()) {
                b.b("AesGcmKS", "sdk version is too low");
                return bArr2;
            }
            return encrypt(b(str), bArr);
        }
        b.b("AesGcmKS", "alias or encrypt content is null");
        return bArr2;
    }

    public static String decrypt(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                return new String(decrypt(str, HexUtil.hexStr2ByteArray(str2)), "UTF-8");
            } catch (UnsupportedEncodingException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("decrypt: UnsupportedEncodingException : ");
                sb.append(e.getMessage());
                b.b("AesGcmKS", StringBuilderCache.release(sb));
                return "";
            }
        }
        b.b("AesGcmKS", "alias or encrypt content is null");
        return "";
    }

    public static String encrypt(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                return HexUtil.byteArray2HexStr(encrypt(str, str2.getBytes("UTF-8")));
            } catch (UnsupportedEncodingException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("encrypt: UnsupportedEncodingException : ");
                sb.append(e.getMessage());
                b.b("AesGcmKS", StringBuilderCache.release(sb));
                return "";
            }
        }
        b.b("AesGcmKS", "alias or encrypt content is null");
        return "";
    }

    public static byte[] decrypt(SecretKey secretKey, byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrDoFinal = new byte[0];
        if (secretKey == null) {
            b.b("AesGcmKS", "Decrypt secret key is null");
            return bArrDoFinal;
        }
        if (bArr == null) {
            b.b("AesGcmKS", "content is null");
            return bArrDoFinal;
        }
        if (!a()) {
            b.b("AesGcmKS", "sdk version is too low");
            return bArrDoFinal;
        }
        if (bArr.length <= 12) {
            b.b("AesGcmKS", "Decrypt source data is invalid.");
            return bArrDoFinal;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 12);
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, secretKey, new GCMParameterSpec(128, bArrCopyOf));
            bArrDoFinal = cipher.doFinal(bArr, 12, bArr.length - 12);
            return bArrDoFinal;
        } catch (InvalidAlgorithmParameterException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InvalidAlgorithmParameterException : ");
            sb.append(e.getMessage());
            b.b("AesGcmKS", StringBuilderCache.release(sb));
            return bArrDoFinal;
        } catch (InvalidKeyException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("InvalidKeyException : ");
            sb2.append(e2.getMessage());
            b.b("AesGcmKS", StringBuilderCache.release(sb2));
            return bArrDoFinal;
        } catch (NoSuchAlgorithmException e3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("NoSuchAlgorithmException : ");
            sb3.append(e3.getMessage());
            b.b("AesGcmKS", StringBuilderCache.release(sb3));
            return bArrDoFinal;
        } catch (BadPaddingException e4) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("BadPaddingException : ");
            sb4.append(e4.getMessage());
            b.b("AesGcmKS", StringBuilderCache.release(sb4));
            return bArrDoFinal;
        } catch (IllegalBlockSizeException e5) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("IllegalBlockSizeException : ");
            sb5.append(e5.getMessage());
            b.b("AesGcmKS", StringBuilderCache.release(sb5));
            return bArrDoFinal;
        } catch (NoSuchPaddingException e6) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("NoSuchPaddingException : ");
            sb6.append(e6.getMessage());
            b.b("AesGcmKS", StringBuilderCache.release(sb6));
            return bArrDoFinal;
        } catch (Exception e7) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("Exception: ");
            sb7.append(e7.getMessage());
            b.b("AesGcmKS", StringBuilderCache.release(sb7));
            return bArrDoFinal;
        }
    }

    public static byte[] encrypt(SecretKey secretKey, byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArr2 = new byte[0];
        if (bArr == null) {
            b.b("AesGcmKS", "content is null");
            return bArr2;
        }
        if (secretKey == null) {
            b.b("AesGcmKS", "secret key is null");
            return bArr2;
        }
        if (!a()) {
            b.b("AesGcmKS", "sdk version is too low");
            return bArr2;
        }
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, secretKey);
            byte[] bArrDoFinal = cipher.doFinal(bArr);
            byte[] iv = cipher.getIV();
            if (iv != null && iv.length == 12) {
                byte[] bArrCopyOf = Arrays.copyOf(iv, iv.length + bArrDoFinal.length);
                System.arraycopy(bArrDoFinal, 0, bArrCopyOf, iv.length, bArrDoFinal.length);
                return bArrCopyOf;
            }
            b.b("AesGcmKS", "IV is invalid.");
            return bArr2;
        } catch (InvalidKeyException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InvalidKeyException : ");
            sb.append(e.getMessage());
            b.b("AesGcmKS", StringBuilderCache.release(sb));
            return bArr2;
        } catch (NoSuchAlgorithmException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("NoSuchAlgorithmException : ");
            sb2.append(e2.getMessage());
            b.b("AesGcmKS", StringBuilderCache.release(sb2));
            return bArr2;
        } catch (BadPaddingException e3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("BadPaddingException : ");
            sb3.append(e3.getMessage());
            b.b("AesGcmKS", StringBuilderCache.release(sb3));
            return bArr2;
        } catch (IllegalBlockSizeException e4) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("IllegalBlockSizeException : ");
            sb4.append(e4.getMessage());
            b.b("AesGcmKS", StringBuilderCache.release(sb4));
            return bArr2;
        } catch (NoSuchPaddingException e5) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("NoSuchPaddingException : ");
            sb5.append(e5.getMessage());
            b.b("AesGcmKS", StringBuilderCache.release(sb5));
            return bArr2;
        } catch (Exception e6) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("Exception: ");
            sb6.append(e6.getMessage());
            b.b("AesGcmKS", StringBuilderCache.release(sb6));
            return bArr2;
        }
    }
}
