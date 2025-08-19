package com.hihonor.mcs.media.datacenter.livephoto;

/* loaded from: classes41.dex */
public class JpegSection {
    public byte[] data;
    public int dataAvlLength;
    public int marker;
    public int markerLength;
    public int offset;

    public int getDataAvlLength() {
        return this.dataAvlLength;
    }

    public final int getMarker() {
        return this.marker;
    }

    public final int getMarkerLength() {
        return this.markerLength;
    }

    public final byte[] getData() {
        byte[] bArr = this.data;
        if (bArr != null) {
            return bArr;
        }
        return null;
    }

    public final void setData(byte[] bArr) {
        this.data = bArr;
    }

    public void setDataAvlLength(int i) {
        this.dataAvlLength = i;
    }

    public final void setMarker(int i) {
        this.marker = i;
    }

    public final void setMarkerLength(int i) {
        this.markerLength = i;
    }

    public final void setOffset(int i) {
        this.offset = i;
    }
}
