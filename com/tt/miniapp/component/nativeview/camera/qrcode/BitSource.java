package com.tt.miniapp.component.nativeview.camera.qrcode;

/* loaded from: classes30.dex */
public final class BitSource {
    public int bitOffset;
    public int byteOffset;
    public final byte[] bytes;

    public int getBitOffset() {
        return this.bitOffset;
    }

    public int getByteOffset() {
        return this.byteOffset;
    }

    public int available() {
        return ((this.bytes.length - this.byteOffset) * 8) - this.bitOffset;
    }

    public BitSource(byte[] bArr) {
        this.bytes = bArr;
    }

    public int readBits(int i) {
        int i2;
        if (i >= 1 && i <= 32 && i <= available()) {
            int i3 = this.bitOffset;
            int i4 = 0;
            if (i3 > 0) {
                int i5 = 8 - i3;
                if (i < i5) {
                    i2 = i;
                } else {
                    i2 = i5;
                }
                int i6 = i5 - i2;
                byte[] bArr = this.bytes;
                int i7 = this.byteOffset;
                int i8 = (((255 >> (8 - i2)) << i6) & bArr[i7]) >> i6;
                i -= i2;
                int i9 = i3 + i2;
                this.bitOffset = i9;
                if (i9 == 8) {
                    this.bitOffset = 0;
                    this.byteOffset = i7 + 1;
                }
                i4 = i8;
                if (i <= 0) {
                    return i4;
                }
            }
            while (i >= 8) {
                byte[] bArr2 = this.bytes;
                int i10 = this.byteOffset;
                i4 = (bArr2[i10] & 255) | (i4 << 8);
                this.byteOffset = i10 + 1;
                i -= 8;
            }
            if (i > 0) {
                int i11 = 8 - i;
                int i12 = (i4 << i) | ((((255 >> i11) << i11) & this.bytes[this.byteOffset]) >> i11);
                this.bitOffset += i;
                return i12;
            }
            return i4;
        }
        throw new IllegalArgumentException(String.valueOf(i));
    }
}
