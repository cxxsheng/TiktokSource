package org.apache.commons.imaging.formats.tiff;

import org.apache.commons.imaging.common.bytesource.ByteSourceFile;
import org.apache.commons.imaging.formats.tiff.TiffElement;

/* loaded from: classes41.dex */
public abstract class TiffImageData {

    public static class Strips extends TiffImageData {
        public final int rowsPerStrip;
        public final TiffElement.DataElement[] strips;

        public Strips(TiffElement.DataElement[] dataElementArr, int i) {
            this.strips = dataElementArr;
            this.rowsPerStrip = i;
        }
    }

    public static class Data extends TiffElement.DataElement {
        public Data(long j, int i, byte[] bArr) {
            super(j, i, bArr);
        }
    }

    public static class ByteSourceData extends Data {
        public ByteSourceFile byteSourceFile;

        public ByteSourceData(long j, int i, ByteSourceFile byteSourceFile) {
            super(j, i, new byte[0]);
            this.byteSourceFile = byteSourceFile;
        }
    }

    public static class Tiles extends TiffImageData {
        public final int tileLength;
        public final int tileWidth;
        public final TiffElement.DataElement[] tiles;

        public Tiles(TiffElement.DataElement[] dataElementArr, int i, int i2) {
            this.tiles = dataElementArr;
            this.tileWidth = i;
            this.tileLength = i2;
        }
    }
}
