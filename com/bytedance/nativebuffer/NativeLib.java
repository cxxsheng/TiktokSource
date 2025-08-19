package com.bytedance.nativebuffer;

import X.InterfaceC1290930jaa;
import com.GlobalProxyLancet;

/* loaded from: classes21.dex */
public class NativeLib {
    public InterfaceC1290930jaa listener;
    public long nativePtr;

    public static native void nativeAppendData(long j, byte[] bArr, int i, int i2);

    public static native long nativeCreate();

    public static native void nativeDestroy(long j);

    public static native int nativeGetBits(long j, byte[] bArr, int i, int i2);

    public static native int nativeGetDataPosition(long j);

    public static native byte[] nativeMarshall(long j);

    public static native byte nativeReadByte(long j, NativeLib nativeLib);

    public static native double nativeReadDouble(long j, NativeLib nativeLib);

    public static native float nativeReadFloat(long j, NativeLib nativeLib);

    public static native int nativeReadInt(long j, NativeLib nativeLib);

    public static native long nativeReadLong(long j, NativeLib nativeLib);

    public static native String nativeReadString(long j, NativeLib nativeLib);

    public static native void nativeSetDataPosition(long j, int i);

    public static native void nativeUnmarshall(long j, byte[] bArr, int i, int i2);

    public static native int nativeWriteByte(long j, byte b);

    public static native int nativeWriteDouble(long j, double d);

    public static native int nativeWriteFloat(long j, float f);

    public static native int nativeWriteInt(long j, int i);

    public static native int nativeWriteLong(long j, long j2);

    public static native int nativeWriteString(long j, String str);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("nativebuffer");
    }

    public int getDataPosition() {
        return nativeGetDataPosition(this.nativePtr);
    }

    public byte[] marshall() {
        return nativeMarshall(this.nativePtr);
    }

    public byte readByte() {
        return nativeReadByte(this.nativePtr, this);
    }

    public double readDouble() {
        return nativeReadDouble(this.nativePtr, this);
    }

    public float readFloat() {
        return nativeReadFloat(this.nativePtr, this);
    }

    public int readInt() {
        return nativeReadInt(this.nativePtr, this);
    }

    public long readLong() {
        return nativeReadLong(this.nativePtr, this);
    }

    public String readString() {
        return nativeReadString(this.nativePtr, this);
    }

    public static NativeLib create() {
        NativeLib nativeLib = new NativeLib();
        nativeLib.nativePtr = nativeCreate();
        return nativeLib;
    }

    private void onDataLess() {
        if (this.listener == null) {
        } else {
            throw new IllegalStateException("can not read more data");
        }
    }

    public void destroy() {
        long j = this.nativePtr;
        if (j != 0) {
            nativeDestroy(j);
            this.nativePtr = 0L;
        }
    }

    public void setDataLessListener(InterfaceC1290930jaa interfaceC1290930jaa) {
        this.listener = interfaceC1290930jaa;
    }

    public void setDataPosition(int i) {
        nativeSetDataPosition(this.nativePtr, i);
    }

    public int writeByte(byte b) {
        return nativeWriteByte(this.nativePtr, b);
    }

    public int writeDouble(double d) {
        return nativeWriteDouble(this.nativePtr, d);
    }

    public int writeFloat(float f) {
        return nativeWriteFloat(this.nativePtr, f);
    }

    public int writeInt(int i) {
        return nativeWriteInt(this.nativePtr, i);
    }

    public int writeLong(long j) {
        return nativeWriteLong(this.nativePtr, j);
    }

    public int writeString(String str) {
        return nativeWriteString(this.nativePtr, str);
    }

    public void appendData(byte[] bArr, int i, int i2) {
        nativeAppendData(this.nativePtr, bArr, i, i2);
    }

    public int getBits(byte[] bArr, int i, int i2) {
        return nativeGetBits(this.nativePtr, bArr, i, i2);
    }

    public void unmarshall(byte[] bArr, int i, int i2) {
        nativeUnmarshall(this.nativePtr, bArr, i, i2);
    }
}
