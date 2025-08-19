package org.apache.commons.imaging.formats.psd;

/* loaded from: classes41.dex */
public class ImageResourceBlock {
    public final byte[] data;
    public final int id;
    public final byte[] nameData;

    public ImageResourceBlock(int i, byte[] bArr, byte[] bArr2) {
        this.id = i;
        this.nameData = bArr;
        this.data = bArr2;
    }
}
