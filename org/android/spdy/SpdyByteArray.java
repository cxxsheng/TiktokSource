package org.android.spdy;

import java.util.Arrays;

/* loaded from: classes3.dex */
public class SpdyByteArray implements Comparable<SpdyByteArray> {
    public byte[] byteArray;
    public int dataLength;
    public int length;

    public SpdyByteArray() {
    }

    public byte[] getByteArray() {
        return this.byteArray;
    }

    public int getDataLength() {
        return this.dataLength;
    }

    public void recycle() {
        Arrays.fill(this.byteArray, (byte) 0);
        this.dataLength = 0;
        SpdyBytePool.getInstance().recycle(this);
    }

    public void setByteArrayDataLength(int i) {
        this.dataLength = i;
    }

    public SpdyByteArray(int i) {
        this.byteArray = new byte[i];
        this.length = i;
    }

    @Override // java.lang.Comparable
    public int compareTo(SpdyByteArray spdyByteArray) {
        int i = this.length;
        int i2 = spdyByteArray.length;
        if (i == i2) {
            if (this.byteArray == null) {
                return -1;
            }
            if (spdyByteArray.byteArray == null) {
                return 1;
            }
            return hashCode() - spdyByteArray.hashCode();
        }
        return i - i2;
    }
}
