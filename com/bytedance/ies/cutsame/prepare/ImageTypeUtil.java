package com.bytedance.ies.cutsame.prepare;

/* loaded from: classes30.dex */
public final class ImageTypeUtil {
    public static final byte[] LIZ = {71, 73, 70, 56, 55, 97};
    public static final byte[] LIZIZ = {71, 73, 70, 56, 57, 97};
    public static final byte[] LIZJ = {-1, -40, -1};
    public static final byte[] LIZLLL = {-119, 80, 78, 71, 13, 10, 26, 10};

    public enum ImageType {
        UNKNOWN,
        JPG,
        PNG,
        GIF
    }

    public static boolean LIZ(byte[] bArr, byte[] bArr2) {
        for (int i = 0; i < bArr2.length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }
}
