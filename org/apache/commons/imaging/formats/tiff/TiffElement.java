package org.apache.commons.imaging.formats.tiff;

import java.util.Comparator;

/* loaded from: classes41.dex */
public abstract class TiffElement {
    public static final Comparator<TiffElement> COMPARATOR = new Comparator<TiffElement>() { // from class: org.apache.commons.imaging.formats.tiff.TiffElement.1
        @Override // java.util.Comparator
        public int compare(TiffElement tiffElement, TiffElement tiffElement2) {
            long j = tiffElement.offset;
            long j2 = tiffElement2.offset;
            if (j < j2) {
                return -1;
            }
            if (j > j2) {
                return 1;
            }
            return 0;
        }
    };
    public final int length;
    public final long offset;

    public TiffElement(long j, int i) {
        this.offset = j;
        this.length = i;
    }

    public static abstract class DataElement extends TiffElement {
        public final byte[] data;

        public DataElement(long j, int i, byte[] bArr) {
            super(j, i);
            this.data = bArr;
        }
    }
}
