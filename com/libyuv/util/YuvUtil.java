package com.libyuv.util;

/* loaded from: classes30.dex */
public class YuvUtil {
    public static native void RGBAToI420(byte[] bArr, int i, int i2, byte[] bArr2, boolean z);

    public static native void yuvARGBMacToI420(byte[] bArr, int i, int i2, byte[] bArr2);

    public static native void yuvCompress(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4, int i5, int i6, boolean z);

    public static native void yuvCropI420(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4, int i5, int i6);

    public static native void yuvI420ToARGB(byte[] bArr, int i, int i2, int i3, byte[] bArr2);

    public static native void yuvI420ToARGBMac(byte[] bArr, int i, int i2, int i3, byte[] bArr2);

    public static native void yuvI420ToRGBAIPhone(byte[] bArr, int i, int i2, int i3, byte[] bArr2);

    public static native void yuvI420ToRGBAMac(byte[] bArr, int i, int i2, int i3, byte[] bArr2);

    public static native void yuvMirrorI420(byte[] bArr, int i, int i2, byte[] bArr2);

    public static native void yuvMirrorI420LeftRight(byte[] bArr, int i, int i2, byte[] bArr2);

    public static native void yuvMirrorI420UpDown(byte[] bArr, int i, int i2, byte[] bArr2);

    public static native void yuvRotateI420(byte[] bArr, int i, int i2, byte[] bArr2, int i3);

    public static native void yuvScaleI420(byte[] bArr, int i, int i2, byte[] bArr2, int i3, int i4, int i5);
}
