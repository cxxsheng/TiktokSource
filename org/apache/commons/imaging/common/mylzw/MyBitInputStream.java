package org.apache.commons.imaging.common.mylzw;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* loaded from: classes41.dex */
public class MyBitInputStream extends InputStream {
    public int bitCache;
    public int bitsInCache;
    public final ByteOrder byteOrder;
    public long bytesRead;
    public final InputStream is;
    public boolean tiffLZWMode;

    public void setTiffLZWMode() {
        this.tiffLZWMode = true;
    }

    @Override // java.io.InputStream
    public int read() {
        return readBits(8);
    }

    public int readBits(int i) throws IOException {
        int i2;
        while (true) {
            int i3 = this.bitsInCache;
            if (i3 < i) {
                int i4 = this.is.read();
                if (i4 < 0) {
                    if (this.tiffLZWMode) {
                        return 257;
                    }
                    return -1;
                }
                int i5 = i4 & 255;
                if (this.byteOrder == ByteOrder.BIG_ENDIAN) {
                    this.bitCache = i5 | (this.bitCache << 8);
                } else {
                    this.bitCache = (i5 << this.bitsInCache) | this.bitCache;
                }
                this.bytesRead++;
                this.bitsInCache += 8;
            } else {
                int i6 = (1 << i) - 1;
                if (this.byteOrder == ByteOrder.BIG_ENDIAN) {
                    i2 = i6 & (this.bitCache >> (i3 - i));
                } else {
                    int i7 = this.bitCache;
                    i2 = i6 & i7;
                    this.bitCache = i7 >> i;
                }
                int i8 = i3 - i;
                this.bitsInCache = i8;
                this.bitCache = ((1 << i8) - 1) & this.bitCache;
                return i2;
            }
        }
    }

    public MyBitInputStream(InputStream inputStream, ByteOrder byteOrder) {
        this.byteOrder = byteOrder;
        this.is = inputStream;
    }
}
