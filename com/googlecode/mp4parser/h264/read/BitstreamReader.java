package com.googlecode.mp4parser.h264.read;

import com.googlecode.mp4parser.h264.CharCache;
import java.io.InputStream;

/* loaded from: classes41.dex */
public class BitstreamReader {
    public static int bitsRead;
    public int curByte;
    public CharCache debugBits = new CharCache(50);
    public InputStream is;
    public int nBit;
    public int nextByte;

    public void close() {
    }

    public int getCurBit() {
        return this.nBit;
    }

    private void advance() {
        this.curByte = this.nextByte;
        this.nextByte = this.is.read();
        this.nBit = 0;
    }

    public long getBitPosition() {
        return (bitsRead * 8) + (this.nBit % 8);
    }

    public boolean isByteAligned() {
        if (this.nBit % 8 == 0) {
            return true;
        }
        return false;
    }

    public boolean readBool() {
        if (read1Bit() == 1) {
            return true;
        }
        return false;
    }

    public int readByte() {
        if (this.nBit > 0) {
            advance();
        }
        int i = this.curByte;
        advance();
        return i;
    }

    public long readRemainingByte() {
        return readNBit(8 - this.nBit);
    }

    public boolean moreRBSPData() {
        boolean z;
        if (this.nBit == 8) {
            advance();
        }
        int i = 1 << ((8 - this.nBit) - 1);
        int i2 = this.curByte;
        if ((((i << 1) - 1) & i2) == i) {
            z = true;
        } else {
            z = false;
        }
        if (i2 != -1 && (this.nextByte != -1 || !z)) {
            return true;
        }
        return false;
    }

    public int read1Bit() {
        char c;
        if (this.nBit == 8) {
            advance();
            if (this.curByte == -1) {
                return -1;
            }
        }
        int i = this.curByte;
        int i2 = this.nBit;
        int i3 = (i >> (7 - i2)) & 1;
        this.nBit = i2 + 1;
        CharCache charCache = this.debugBits;
        if (i3 == 0) {
            c = '0';
        } else {
            c = '1';
        }
        charCache.append(c);
        bitsRead++;
        return i3;
    }

    public BitstreamReader(InputStream inputStream) {
        this.is = inputStream;
        this.curByte = inputStream.read();
        this.nextByte = inputStream.read();
    }

    public long readNBit(int i) {
        if (i <= 64) {
            long j = 0;
            for (int i2 = 0; i2 < i; i2++) {
                j = (j << 1) | read1Bit();
            }
            return j;
        }
        throw new IllegalArgumentException("Can not readByte more then 64 bit");
    }

    public int peakNextBits(int i) {
        if (i <= 8) {
            if (this.nBit == 8) {
                advance();
                if (this.curByte == -1) {
                    return -1;
                }
            }
            int i2 = this.nBit;
            int[] iArr = new int[16 - i2];
            int i3 = 0;
            while (i2 < 8) {
                iArr[i3] = (this.curByte >> (7 - i2)) & 1;
                i2++;
                i3++;
            }
            int i4 = 0;
            do {
                iArr[i3] = (this.nextByte >> (7 - i4)) & 1;
                i4++;
                i3++;
            } while (i4 < 8);
            int i5 = 0;
            for (int i6 = 0; i6 < i; i6++) {
                i5 = (i5 << 1) | iArr[i6];
            }
            return i5;
        }
        throw new IllegalArgumentException("N should be less then 8");
    }
}
