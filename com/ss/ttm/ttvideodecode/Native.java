package com.ss.ttm.ttvideodecode;

/* loaded from: classes4.dex */
public class Native {
    public static native byte[] _encryptAesCbc128(byte[] bArr, byte[] bArr2);

    public static native String _getDecodedStr(byte[] bArr, byte[] bArr2);

    public static native byte[] _getSignature(String str);

    public static native int _getSupportedMethod();

    public static native byte[] _transformEncodeV2(byte[] bArr);

    public static int LIZJ() {
        return _getSupportedMethod();
    }

    public static byte[] LIZ(byte[] bArr, byte[] bArr2) {
        return _encryptAesCbc128(bArr, bArr2);
    }

    public static String LIZIZ(byte[] bArr, byte[] bArr2) {
        return _getDecodedStr(bArr, bArr2);
    }
}
