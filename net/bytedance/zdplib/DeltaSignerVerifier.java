package net.bytedance.zdplib;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* loaded from: classes13.dex */
public class DeltaSignerVerifier {
    public final long LIZ;
    public final byte[] LIZIZ;

    public static native void free(long j);

    public static native int generatePrivateKey(byte[] bArr);

    public static native int getPublicKey(byte[] bArr, long j);

    public static native int getPublicKeyUncompressed(byte[] bArr, long j);

    public static native long initPrivateKey(byte[] bArr);

    public static native int sign(byte[] bArr, long j, byte[] bArr2);

    public static native int verify(byte[] bArr, byte[] bArr2, byte[] bArr3);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("delta");
    }

    public static String LIZ() throws Exception {
        byte[] bArr = new byte[32];
        int iGeneratePrivateKey = generatePrivateKey(bArr);
        if (iGeneratePrivateKey >= 0) {
            return Delta.LIZLLL(bArr);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneratePrivateKey  error ");
        sb.append(iGeneratePrivateKey);
        throw new Exception(StringBuilderCache.release(sb));
    }

    public final String LIZJ() throws Exception {
        byte[] bArr = new byte[65];
        int publicKeyUncompressed = getPublicKeyUncompressed(bArr, this.LIZ);
        if (publicKeyUncompressed == 0) {
            return Delta.LIZLLL(bArr);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPublicKey error ");
        sb.append(publicKeyUncompressed);
        throw new Exception(StringBuilderCache.release(sb));
    }

    public DeltaSignerVerifier(String str) throws Exception {
        byte[] bArrLJ = Delta.LJ(str);
        if (bArrLJ.length == 32) {
            this.LIZ = initPrivateKey(bArrLJ);
            this.LIZIZ = bArrLJ;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid private key :");
            sb.append(str);
            throw new Exception(StringBuilderCache.release(sb));
        }
    }

    public final byte[] LIZIZ(byte[] bArr) throws Exception {
        byte[] bArr2 = new byte[72];
        int iSign = sign(bArr2, this.LIZ, bArr);
        if (iSign >= 0) {
            return Arrays.copyOfRange(bArr2, 0, iSign);
        }
        throw new Exception(String.format("sign error ret=%d", Integer.valueOf(iSign)));
    }
}
