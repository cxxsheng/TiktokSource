package com.huawei.secure.android.common.encrypt.keystore.rsa;

import O.O;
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
import java.security.Signature;
import java.security.SignatureException;
import java.security.UnrecoverableEntryException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;

/* loaded from: classes3.dex */
public abstract class RSASignKS {
    public static boolean isBuildVersionHigherThan22() {
        return true;
    }

    public static boolean a(String str) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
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
            b.b("RSASignKS", StringBuilderCache.release(sb));
            return false;
        } catch (KeyStoreException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("KeyStoreException: ");
            sb2.append(e2.getMessage());
            b.b("RSASignKS", StringBuilderCache.release(sb2));
            return false;
        } catch (NoSuchAlgorithmException e3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("NoSuchAlgorithmException: ");
            sb3.append(e3.getMessage());
            b.b("RSASignKS", StringBuilderCache.release(sb3));
            return false;
        } catch (UnrecoverableKeyException e4) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("UnrecoverableKeyException: ");
            sb4.append(e4.getMessage());
            b.b("RSASignKS", StringBuilderCache.release(sb4));
            return false;
        } catch (CertificateException e5) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("CertificateException: ");
            sb5.append(e5.getMessage());
            b.b("RSASignKS", StringBuilderCache.release(sb5));
            return false;
        }
    }

    public static byte[] sign(String str, byte[] bArr) {
        return a(str, bArr, false);
    }

    public static byte[] signNew(String str, byte[] bArr) {
        return a(str, bArr, true);
    }

    public static String sign(String str, String str2) {
        try {
            return Base64.encodeToString(sign(str, str2.getBytes("UTF-8")), 0);
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    public static String signNew(String str, String str2) {
        try {
            return Base64.encodeToString(signNew(str, str2.getBytes("UTF-8")), 0);
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    public static synchronized KeyPair a(String str, boolean z) {
        KeyPair keyPairGenerateKeyPair = null;
        if (a(str)) {
            b.b("RSASignKS", "Key pair exits");
            return null;
        }
        try {
            try {
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                if (!z) {
                    keyPairGenerator.initialize(new KeyGenParameterSpec.Builder(str, 12).setDigests("SHA-256", "SHA-512").setSignaturePaddings("PSS").setKeySize(2048).build());
                } else {
                    keyPairGenerator.initialize(new KeyGenParameterSpec.Builder(str, 12).setDigests("SHA-256", "SHA-512").setSignaturePaddings("PSS").setKeySize(3072).build());
                }
                keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            } catch (NoSuchProviderException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("NoSuchProviderException: ");
                sb.append(e.getMessage());
                b.b("RSASignKS", StringBuilderCache.release(sb));
            }
        } catch (InvalidAlgorithmParameterException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("InvalidAlgorithmParameterException: ");
            sb2.append(e2.getMessage());
            b.b("RSASignKS", StringBuilderCache.release(sb2));
        } catch (NoSuchAlgorithmException e3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("NoSuchAlgorithmException: ");
            sb3.append(e3.getMessage());
            b.b("RSASignKS", StringBuilderCache.release(sb3));
        }
        return keyPairGenerateKeyPair;
    }

    public static KeyStore.Entry b(String str, boolean z) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, UnrecoverableEntryException {
        if (!a(str)) {
            a(str, z);
        }
        KeyStore.Entry entry = null;
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            entry = keyStore.getEntry(str, null);
            return entry;
        } catch (IOException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IOException: ");
            sb.append(e.getMessage());
            b.b("RSASignKS", StringBuilderCache.release(sb));
            return entry;
        } catch (KeyStoreException e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("KeyStoreException: ");
            sb2.append(e2.getMessage());
            b.b("RSASignKS", StringBuilderCache.release(sb2));
            return entry;
        } catch (NoSuchAlgorithmException e3) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("NoSuchAlgorithmException: ");
            sb3.append(e3.getMessage());
            b.b("RSASignKS", StringBuilderCache.release(sb3));
            return entry;
        } catch (UnrecoverableEntryException e4) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("UnrecoverableEntryException: ");
            sb4.append(e4.getMessage());
            b.b("RSASignKS", StringBuilderCache.release(sb4));
            return entry;
        } catch (CertificateException e5) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("CertificateException: ");
            sb5.append(e5.getMessage());
            b.b("RSASignKS", StringBuilderCache.release(sb5));
            return entry;
        }
    }

    public static boolean verifySign(String str, byte[] bArr, byte[] bArr2) {
        return a(str, bArr, bArr2, false);
    }

    public static boolean verifySignNew(String str, byte[] bArr, byte[] bArr2) {
        return a(str, bArr, bArr2, true);
    }

    public static boolean verifySign(String str, String str2, String str3) {
        try {
            return verifySign(str, str2.getBytes("UTF-8"), Base64.decode(str3, 0));
        } catch (UnsupportedEncodingException unused) {
            return false;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("base64 decode Exception");
            sb.append(e.getMessage());
            b.b("RSASignKS", StringBuilderCache.release(sb));
            return false;
        }
    }

    public static boolean verifySignNew(String str, String str2, String str3) {
        try {
            return verifySignNew(str, str2.getBytes("UTF-8"), Base64.decode(str3, 0));
        } catch (UnsupportedEncodingException unused) {
            return false;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("base64 decode Exception");
            sb.append(e.getMessage());
            b.b("RSASignKS", StringBuilderCache.release(sb));
            return false;
        }
    }

    public static byte[] a(String str, byte[] bArr, boolean z) throws NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, KeyStoreException, CertificateException, UnrecoverableEntryException {
        byte[] bArr2 = new byte[0];
        if (!TextUtils.isEmpty(str) && bArr != null) {
            if (!isBuildVersionHigherThan22()) {
                b.b("RSASignKS", "sdk version is too low");
                return bArr2;
            }
            KeyStore.Entry entryB = b(str, z);
            if (!(entryB instanceof KeyStore.PrivateKeyEntry)) {
                b.b("RSASignKS", "Not an instance of a PrivateKeyEntry");
                return bArr2;
            }
            try {
                Signature signature = Signature.getInstance("SHA256withRSA/PSS");
                signature.initSign(((KeyStore.PrivateKeyEntry) entryB).getPrivateKey());
                signature.update(bArr);
                return signature.sign();
            } catch (InvalidKeyException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InvalidKeyException: ");
                sb.append(e.getMessage());
                b.b("RSASignKS", StringBuilderCache.release(sb));
                return bArr2;
            } catch (NoSuchAlgorithmException e2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("NoSuchAlgorithmException: ");
                sb2.append(e2.getMessage());
                b.b("RSASignKS", StringBuilderCache.release(sb2));
                return bArr2;
            } catch (SignatureException e3) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("SignatureException: ");
                sb3.append(e3.getMessage());
                b.b("RSASignKS", StringBuilderCache.release(sb3));
                return bArr2;
            } catch (Exception e4) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Exception: ");
                sb4.append(e4.getMessage());
                b.b("RSASignKS", StringBuilderCache.release(sb4));
                return bArr2;
            }
        }
        b.b("RSASignKS", "alias or content is null");
        return bArr2;
    }

    public static boolean a(String str, byte[] bArr, byte[] bArr2, boolean z) throws NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, KeyStoreException, CertificateException, UnrecoverableEntryException {
        boolean zVerify = false;
        if (!TextUtils.isEmpty(str) && bArr != null && bArr2 != null) {
            if (!isBuildVersionHigherThan22()) {
                b.b("RSASignKS", "sdk version is too low");
                return false;
            }
            KeyStore.Entry entryB = b(str, z);
            if (!(entryB instanceof KeyStore.PrivateKeyEntry)) {
                b.b("RSASignKS", "Not an instance of a PrivateKeyEntry");
                return false;
            }
            try {
                Signature signature = Signature.getInstance("SHA256withRSA/PSS");
                signature.initVerify(((KeyStore.PrivateKeyEntry) entryB).getCertificate());
                signature.update(bArr);
                zVerify = signature.verify(bArr2);
                return zVerify;
            } catch (InvalidKeyException e) {
                b.b("RSASignKS", O.C("InvalidKeyException: ", e.getMessage()));
                return zVerify;
            } catch (NoSuchAlgorithmException e2) {
                b.b("RSASignKS", O.C("NoSuchAlgorithmException: ", e2.getMessage()));
                return zVerify;
            } catch (SignatureException e3) {
                b.b("RSASignKS", O.C("SignatureException: ", e3.getMessage()));
                return zVerify;
            } catch (Exception e4) {
                b.b("RSASignKS", O.C("Exception: ", e4.getMessage()));
                return zVerify;
            }
        }
        b.b("RSASignKS", "alias or content or sign value is null");
        return false;
    }
}
