package net.bytedance.zdplib;

import X.C813500Vov;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes13.dex */
public class Delta {
    public final byte[] LIZ;
    public final long LIZIZ;
    public final C813500Vov LIZJ = new ThreadLocal<MessageDigest>() { // from class: X.0Vov
        @Override // java.lang.ThreadLocal
        public final MessageDigest initialValue() {
            try {
                return MessageDigest.getInstance("SHA-256");
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    };

    public static native int decrypt(byte[] bArr, byte[] bArr2, byte[] bArr3);

    public static native int encrypt(byte[] bArr, byte[] bArr2, byte[] bArr3);

    public static native void free(long j);

    public static native int generateAesKey(byte[] bArr, long j, long j2);

    public static native int generatePrivateKey(byte[] bArr);

    public static native int getDecryptedLen(int i);

    public static native int getEncryptedLen(int i);

    public static native int getPublicKey(byte[] bArr, long j);

    public static native long initPrivateKey(byte[] bArr);

    public static native long initPubKey(byte[] bArr);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("delta");
    }

    public final String LIZJ() throws Exception {
        byte[] bArr = new byte[33];
        int publicKey = getPublicKey(bArr, this.LIZIZ);
        if (publicKey == 0) {
            return LIZLLL(bArr);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPublicKey error ");
        sb.append(publicKey);
        throw new Exception(StringBuilderCache.release(sb));
    }

    public static byte[] LJ(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
        }
        return bArr;
    }

    public final byte[] LIZ(byte[] bArr) throws Exception {
        if (this.LIZ != null) {
            int decryptedLen = getDecryptedLen(bArr.length);
            if (decryptedLen >= 0) {
                byte[] bArr2 = new byte[decryptedLen];
                int iDecrypt = decrypt(bArr2, bArr, this.LIZ);
                if (iDecrypt >= 0) {
                    return bArr2;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("decrypt error ");
                sb.append(iDecrypt);
                throw new Exception(StringBuilderCache.release(sb));
            }
            throw new Exception("encryptedMessage is too short");
        }
        throw new Exception("invalid aes key");
    }

    public final byte[] LIZIZ(byte[] bArr) throws Exception {
        if (this.LIZ != null) {
            int encryptedLen = getEncryptedLen(bArr.length);
            byte[] bArr2 = new byte[encryptedLen];
            int iEncrypt = encrypt(bArr2, bArr, this.LIZ);
            if (iEncrypt >= 0) {
                if (iEncrypt == encryptedLen) {
                    return bArr2;
                }
                throw new Exception("data length error");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("encrypt error ");
            sb.append(iEncrypt);
            throw new Exception(StringBuilderCache.release(sb));
        }
        throw new Exception("invalid aes key");
    }

    public static String LIZLLL(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            cArr2[i3] = cArr[i2 >>> 4];
            cArr2[i3 + 1] = cArr[i2 & 15];
        }
        return new String(cArr2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Vov] */
    public Delta(byte[] bArr, String str) throws Exception {
        byte[] bArrLJ = LJ(str);
        if (bArrLJ.length != 33 && bArrLJ.length != 65) {
            throw new Exception("other public key length error");
        }
        long jInitPubKey = initPubKey(bArrLJ);
        if (jInitPubKey != 0) {
            long jInitPrivateKey = initPrivateKey(bArr);
            this.LIZIZ = jInitPrivateKey;
            byte[] bArr2 = new byte[32];
            this.LIZ = bArr2;
            int iGenerateAesKey = generateAesKey(bArr2, jInitPrivateKey, jInitPubKey);
            if (iGenerateAesKey == 0) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("generateAesKey error ");
            sb.append(iGenerateAesKey);
            throw new Exception(StringBuilderCache.release(sb));
        }
        throw new Exception("other public key invalid");
    }
}
