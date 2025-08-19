package com.bytedance.nativebuffer;

import X.InterfaceC1290930jaa;

/* loaded from: classes21.dex */
public class SuperBuffer {
    public NativeLib nativeLib;

    public void destroy() {
        NativeLib nativeLib = this.nativeLib;
        if (nativeLib != null) {
            nativeLib.destroy();
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
        destroy();
    }

    public int getDataPosition() {
        return this.nativeLib.getDataPosition();
    }

    public byte readByte() {
        return this.nativeLib.readByte();
    }

    public double readDouble() {
        return this.nativeLib.readDouble();
    }

    public float readFloat() {
        return this.nativeLib.readFloat();
    }

    public int readInt() {
        return this.nativeLib.readInt();
    }

    public long readLong() {
        return this.nativeLib.readLong();
    }

    public String readString() {
        return this.nativeLib.readString();
    }

    public void create() {
        NativeLib nativeLibCreate = NativeLib.create();
        this.nativeLib = nativeLibCreate;
        nativeLibCreate.setDataLessListener(new InterfaceC1290930jaa() { // from class: X.0jaZ
        });
    }

    public byte[] getBits() {
        return this.nativeLib.marshall();
    }

    public boolean readBool() {
        if (this.nativeLib.readByte() == 1) {
            return true;
        }
        return false;
    }

    public void setDataLessListener(InterfaceC1290930jaa interfaceC1290930jaa) {
        this.nativeLib.setDataLessListener(interfaceC1290930jaa);
    }

    public void setDataPosition(int i) {
        this.nativeLib.setDataPosition(i);
    }

    public void writeBool(boolean z) {
        this.nativeLib.writeByte(z ? (byte) 1 : (byte) 0);
    }

    public void writeByte(byte b) {
        this.nativeLib.writeByte(b);
    }

    public void writeDouble(double d) {
        this.nativeLib.writeDouble(d);
    }

    public void writeFloat(float f) {
        this.nativeLib.writeFloat(f);
    }

    public void writeInt(int i) {
        this.nativeLib.writeInt(i);
    }

    public void writeLong(long j) {
        this.nativeLib.writeLong(j);
    }

    public void writeString(String str) {
        if (str != null) {
            this.nativeLib.writeString(str);
            return;
        }
        throw new IllegalArgumentException("string can not null");
    }

    public void appendBits(byte[] bArr, int i, int i2) {
        this.nativeLib.appendData(bArr, i, i2);
    }

    public void fromBits(byte[] bArr, int i, int i2) {
        this.nativeLib.unmarshall(bArr, i, i2);
    }

    public int getBits(byte[] bArr, int i, int i2) {
        return this.nativeLib.getBits(bArr, i, i2);
    }
}
