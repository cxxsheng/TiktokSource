package com.huawei.secure.android.common.encrypt.keystore.rsa;

import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;

/* loaded from: classes3.dex */
public abstract class RSAEncryptKS {
    public static boolean a() {
        return true;
    }

    public static boolean b(String str) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (keyStore.getKey(str, null) == null) {
                return false;
            }
            return true;
        } catch (IOException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IOException: ");
            sb.append(e.getMessage());
            b.b("RSAEncryptKS", StringBuilderCache.release(sb));
            return false;
        } catch (KeyStoreException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("KeyStoreException: ");
            sb2.append(e2.getMessage());
            b.b("RSAEncryptKS", StringBuilderCache.release(sb2));
            return false;
        } catch (NoSuchAlgorithmException e3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("NoSuchAlgorithmException: ");
            sb3.append(e3.getMessage());
            b.b("RSAEncryptKS", StringBuilderCache.release(sb3));
            return false;
        } catch (UnrecoverableKeyException e4) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("UnrecoverableKeyException: ");
            sb4.append(e4.getMessage());
            b.b("RSAEncryptKS", StringBuilderCache.release(sb4));
            return false;
        } catch (CertificateException e5) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("CertificateException: ");
            sb5.append(e5.getMessage());
            b.b("RSAEncryptKS", StringBuilderCache.release(sb5));
            return false;
        } catch (Exception e6) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("Exception: ");
            sb6.append(e6.getMessage());
            b.b("RSAEncryptKS", StringBuilderCache.release(sb6));
            return false;
        }
    }

    public static Certificate c(String str) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        Certificate certificate = null;
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            certificate = keyStore.getCertificate(str);
            return certificate;
        } catch (IOException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IOException: ");
            sb.append(e.getMessage());
            b.b("RSAEncryptKS", StringBuilderCache.release(sb));
            return certificate;
        } catch (KeyStoreException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("KeyStoreException: ");
            sb2.append(e2.getMessage());
            b.b("RSAEncryptKS", StringBuilderCache.release(sb2));
            return certificate;
        } catch (NoSuchAlgorithmException e3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("NoSuchAlgorithmException: ");
            sb3.append(e3.getMessage());
            b.b("RSAEncryptKS", StringBuilderCache.release(sb3));
            return certificate;
        } catch (CertificateException e4) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("CertificateException: ");
            sb4.append(e4.getMessage());
            b.b("RSAEncryptKS", StringBuilderCache.release(sb4));
            return certificate;
        } catch (Exception e5) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("Exception: ");
            sb5.append(e5.getMessage());
            b.b("RSAEncryptKS", StringBuilderCache.release(sb5));
            return certificate;
        }
    }

    public static PrivateKey a(String str) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        if (!b(str)) {
            return null;
        }
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            return (PrivateKey) keyStore.getKey(str, null);
        } catch (IOException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IOException: ");
            sb.append(e.getMessage());
            b.b("RSAEncryptKS", StringBuilderCache.release(sb));
            return null;
        } catch (KeyStoreException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("KeyStoreException: ");
            sb2.append(e2.getMessage());
            b.b("RSAEncryptKS", StringBuilderCache.release(sb2));
            return null;
        } catch (NoSuchAlgorithmException e3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("NoSuchAlgorithmException: ");
            sb3.append(e3.getMessage());
            b.b("RSAEncryptKS", StringBuilderCache.release(sb3));
            return null;
        } catch (UnrecoverableKeyException e4) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("UnrecoverableKeyException: ");
            sb4.append(e4.getMessage());
            b.b("RSAEncryptKS", StringBuilderCache.release(sb4));
            return null;
        } catch (CertificateException e5) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("CertificateException: ");
            sb5.append(e5.getMessage());
            b.b("RSAEncryptKS", StringBuilderCache.release(sb5));
            return null;
        } catch (Exception e6) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("Exception: ");
            sb6.append(e6.getMessage());
            b.b("RSAEncryptKS", StringBuilderCache.release(sb6));
            return null;
        }
    }

    public static byte[] decrpytNew(String str, byte[] bArr) {
        return decrpyt(str, bArr);
    }

    public static byte[] encrypt(String str, byte[] bArr) {
        return a(str, bArr, false);
    }

    public static byte[] encryptNew(String str, byte[] bArr) {
        return a(str, bArr, true);
    }

    public static PublicKey b(String str, boolean z) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        if (!b(str)) {
            a(str, z);
        }
        Certificate certificateC = c(str);
        if (certificateC != null) {
            return certificateC.getPublicKey();
        }
        return null;
    }

    public static String encrypt(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            try {
                return Base64.encodeToString(encrypt(str, str2.getBytes("UTF-8")), 0);
            } catch (UnsupportedEncodingException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UnsupportedEncodingException: ");
                sb.append(e.getMessage());
                b.b("RSAEncryptKS", StringBuilderCache.release(sb));
                return "";
            }
        }
        return "";
    }

    public static String encryptNew(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            try {
                return Base64.encodeToString(encryptNew(str, str2.getBytes("UTF-8")), 0);
            } catch (UnsupportedEncodingException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UnsupportedEncodingException: ");
                sb.append(e.getMessage());
                b.b("RSAEncryptKS", StringBuilderCache.release(sb));
                return "";
            }
        }
        return "";
    }

    public static String decrpyt(String str, String str2) {
        try {
            return new String(decrpyt(str, Base64.decode(str2, 0)), "UTF-8");
        } catch (UnsupportedEncodingException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UnsupportedEncodingException: ");
            sb.append(e.getMessage());
            b.b("RSAEncryptKS", StringBuilderCache.release(sb));
            return "";
        } catch (Exception e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Exception: ");
            sb2.append(e2.getMessage());
            b.b("RSAEncryptKS", StringBuilderCache.release(sb2));
            return "";
        }
    }

    public static String decrpytNew(String str, String str2) {
        try {
            return new String(decrpytNew(str, Base64.decode(str2, 0)), "UTF-8");
        } catch (UnsupportedEncodingException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UnsupportedEncodingException: ");
            sb.append(e.getMessage());
            b.b("RSAEncryptKS", StringBuilderCache.release(sb));
            return "";
        } catch (Exception e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Exception: ");
            sb2.append(e2.getMessage());
            b.b("RSAEncryptKS", StringBuilderCache.release(sb2));
            return "";
        }
    }

    public static byte[] decrpyt(String str, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, IOException, InvalidKeyException, KeyStoreException, CertificateException, InvalidAlgorithmParameterException {
        byte[] bArr2 = new byte[0];
        if (!TextUtils.isEmpty(str) && bArr != null) {
            if (!a()) {
                b.b("RSAEncryptKS", "sdk version is too low");
                return bArr2;
            }
            PrivateKey privateKeyA = a(str);
            if (privateKeyA == null) {
                b.b("RSAEncryptKS", "Private key is null");
                return bArr2;
            }
            try {
                Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
                cipher.init(2, privateKeyA, new OAEPParameterSpec("SHA-256", "MGF1", new MGF1ParameterSpec("SHA-1"), PSource.PSpecified.DEFAULT));
                return cipher.doFinal(bArr);
            } catch (InvalidAlgorithmParameterException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InvalidAlgorithmParameterException: ");
                sb.append(e.getMessage());
                b.b("RSAEncryptKS", StringBuilderCache.release(sb));
                return bArr2;
            } catch (InvalidKeyException e2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("InvalidKeyException: ");
                sb2.append(e2.getMessage());
                b.b("RSAEncryptKS", StringBuilderCache.release(sb2));
                return bArr2;
            } catch (NoSuchAlgorithmException e3) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("NoSuchAlgorithmException: ");
                sb3.append(e3.getMessage());
                b.b("RSAEncryptKS", StringBuilderCache.release(sb3));
                return bArr2;
            } catch (BadPaddingException e4) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("BadPaddingException: ");
                sb4.append(e4.getMessage());
                b.b("RSAEncryptKS", StringBuilderCache.release(sb4));
                return bArr2;
            } catch (IllegalBlockSizeException e5) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("IllegalBlockSizeException: ");
                sb5.append(e5.getMessage());
                b.b("RSAEncryptKS", StringBuilderCache.release(sb5));
                return bArr2;
            } catch (NoSuchPaddingException e6) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("NoSuchPaddingException: ");
                sb6.append(e6.getMessage());
                b.b("RSAEncryptKS", StringBuilderCache.release(sb6));
                return bArr2;
            } catch (Exception e7) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("Exception: ");
                sb7.append(e7.getMessage());
                b.b("RSAEncryptKS", StringBuilderCache.release(sb7));
                return bArr2;
            }
        }
        b.b("RSAEncryptKS", "alias or encrypted content is null");
        return bArr2;
    }

    public static synchronized KeyPair a(String str, boolean z) {
        KeyPair keyPairGenerateKeyPair = null;
        if (b(str)) {
            b.b("RSAEncryptKS", "Key pair exits");
            return null;
        }
        b.c("RSAEncryptKS", "generate key pair.");
        try {
            try {
                try {
                    KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                    if (!z) {
                        keyPairGenerator.initialize(new KeyGenParameterSpec.Builder(str, 2).setDigests("SHA-256", "SHA-512").setEncryptionPaddings("OAEPPadding").setKeySize(2048).build());
                    } else {
                        keyPairGenerator.initialize(new KeyGenParameterSpec.Builder(str, 2).setDigests("SHA-256", "SHA-512").setEncryptionPaddings("OAEPPadding").setKeySize(3072).build());
                    }
                    keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                } catch (NoSuchAlgorithmException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("NoSuchAlgorithmException: ");
                    sb.append(e.getMessage());
                    b.b("RSAEncryptKS", StringBuilderCache.release(sb));
                }
            } catch (InvalidAlgorithmParameterException e2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("InvalidAlgorithmParameterException: ");
                sb2.append(e2.getMessage());
                b.b("RSAEncryptKS", StringBuilderCache.release(sb2));
            }
        } catch (NoSuchProviderException e3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("NoSuchProviderException: ");
            sb3.append(e3.getMessage());
            b.b("RSAEncryptKS", StringBuilderCache.release(sb3));
        } catch (Exception e4) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Exception: ");
            sb4.append(e4.getMessage());
            b.b("RSAEncryptKS", StringBuilderCache.release(sb4));
        }
        return keyPairGenerateKeyPair;
    }

    public static byte[] a(String str, byte[] bArr, boolean z) throws NoSuchPaddingException, NoSuchAlgorithmException, IOException, InvalidKeyException, KeyStoreException, CertificateException, InvalidAlgorithmParameterException {
        byte[] bArr2 = new byte[0];
        if (!TextUtils.isEmpty(str) && bArr != null) {
            if (!a()) {
                b.b("RSAEncryptKS", "sdk version is too low");
                return bArr2;
            }
            PublicKey publicKeyB = b(str, z);
            if (publicKeyB == null) {
                b.b("RSAEncryptKS", "Public key is null");
                return bArr2;
            }
            try {
                Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
                cipher.init(1, publicKeyB, new OAEPParameterSpec("SHA-256", "MGF1", new MGF1ParameterSpec("SHA-1"), PSource.PSpecified.DEFAULT));
                return cipher.doFinal(bArr);
            } catch (InvalidAlgorithmParameterException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InvalidAlgorithmParameterException: ");
                sb.append(e.getMessage());
                b.b("RSAEncryptKS", StringBuilderCache.release(sb));
                return bArr2;
            } catch (InvalidKeyException e2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("InvalidKeyException: ");
                sb2.append(e2.getMessage());
                b.b("RSAEncryptKS", StringBuilderCache.release(sb2));
                return bArr2;
            } catch (NoSuchAlgorithmException e3) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("NoSuchAlgorithmException: ");
                sb3.append(e3.getMessage());
                b.b("RSAEncryptKS", StringBuilderCache.release(sb3));
                return bArr2;
            } catch (BadPaddingException e4) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("BadPaddingException: ");
                sb4.append(e4.getMessage());
                b.b("RSAEncryptKS", StringBuilderCache.release(sb4));
                return bArr2;
            } catch (IllegalBlockSizeException e5) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("IllegalBlockSizeException: ");
                sb5.append(e5.getMessage());
                b.b("RSAEncryptKS", StringBuilderCache.release(sb5));
                return bArr2;
            } catch (NoSuchPaddingException e6) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("NoSuchPaddingException: ");
                sb6.append(e6.getMessage());
                b.b("RSAEncryptKS", StringBuilderCache.release(sb6));
                return bArr2;
            } catch (Exception e7) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("Exception: ");
                sb7.append(e7.getMessage());
                b.b("RSAEncryptKS", StringBuilderCache.release(sb7));
                return bArr2;
            }
        }
        b.b("RSAEncryptKS", "alias or content is null");
        return bArr2;
    }
}
