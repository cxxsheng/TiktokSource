package org.bouncycastle.util.encoders;

/* loaded from: classes49.dex */
public class BufferedDecoder {
    public byte[] buf;
    public int bufOff;
    public Translator translator;

    public BufferedDecoder(Translator translator, int i) {
        this.translator = translator;
        if (i % translator.getEncodedBlockSize() != 0) {
            throw new IllegalArgumentException("buffer size not multiple of input block size");
        }
        this.buf = new byte[i];
        this.bufOff = 0;
    }

    public int processByte(byte b, byte[] bArr, int i) {
        byte[] bArr2 = this.buf;
        int i2 = this.bufOff;
        int i3 = i2 + 1;
        this.bufOff = i3;
        bArr2[i2] = b;
        if (i3 != bArr2.length) {
            return 0;
        }
        int iDecode = this.translator.decode(bArr2, 0, bArr2.length, bArr, i);
        this.bufOff = 0;
        return iDecode;
    }

    public int processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        int i4 = i;
        int i5 = i2;
        if (i5 < 0) {
            throw new IllegalArgumentException("Can't have a negative input length!");
        }
        byte[] bArr3 = this.buf;
        int length = bArr3.length;
        int i6 = this.bufOff;
        int i7 = length - i6;
        int iDecode = 0;
        if (i5 > i7) {
            System.arraycopy(bArr, i4, bArr3, i6, i7);
            Translator translator = this.translator;
            byte[] bArr4 = this.buf;
            int iDecode2 = translator.decode(bArr4, 0, bArr4.length, bArr2, i3);
            this.bufOff = 0;
            int i8 = i5 - i7;
            int i9 = i4 + i7;
            int length2 = i8 - (i8 % this.buf.length);
            iDecode = iDecode2 + this.translator.decode(bArr, i9, length2, bArr2, i3 + iDecode2);
            i5 = i8 - length2;
            i4 = i9 + length2;
        }
        if (i5 != 0) {
            System.arraycopy(bArr, i4, this.buf, this.bufOff, i5);
            this.bufOff += i5;
        }
        return iDecode;
    }
}
