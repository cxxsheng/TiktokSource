package com.ss.android.socialbase.appdownloader.util.parser.manifest;

import java.io.DataInput;
import java.io.IOException;

/* loaded from: classes41.dex */
public abstract class DataInputDelegate implements DataInput {
    public final DataInput mDelegate;

    @Override // java.io.DataInput
    public boolean readBoolean() {
        return this.mDelegate.readBoolean();
    }

    @Override // java.io.DataInput
    public byte readByte() {
        return this.mDelegate.readByte();
    }

    @Override // java.io.DataInput
    public char readChar() {
        return this.mDelegate.readChar();
    }

    @Override // java.io.DataInput
    public double readDouble() {
        return this.mDelegate.readDouble();
    }

    @Override // java.io.DataInput
    public float readFloat() {
        return this.mDelegate.readFloat();
    }

    @Override // java.io.DataInput
    public int readInt() {
        return this.mDelegate.readInt();
    }

    @Override // java.io.DataInput
    public String readLine() {
        return this.mDelegate.readLine();
    }

    @Override // java.io.DataInput
    public long readLong() {
        return this.mDelegate.readLong();
    }

    @Override // java.io.DataInput
    public short readShort() {
        return this.mDelegate.readShort();
    }

    @Override // java.io.DataInput
    public String readUTF() {
        return this.mDelegate.readUTF();
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() {
        return this.mDelegate.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() {
        return this.mDelegate.readUnsignedShort();
    }

    public DataInputDelegate(DataInput dataInput) {
        this.mDelegate = dataInput;
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr) throws IOException {
        this.mDelegate.readFully(bArr);
    }

    @Override // java.io.DataInput
    public int skipBytes(int i) {
        return this.mDelegate.skipBytes(i);
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr, int i, int i2) throws IOException {
        this.mDelegate.readFully(bArr, i, i2);
    }
}
