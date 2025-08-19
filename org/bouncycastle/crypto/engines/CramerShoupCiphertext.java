package org.bouncycastle.crypto.engines;

import com.bytedance.memoryx.StringBuilderCache;
import java.math.BigInteger;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Pack;

/* loaded from: classes41.dex */
public class CramerShoupCiphertext {
    public BigInteger e;
    public BigInteger u1;
    public BigInteger u2;
    public BigInteger v;

    public CramerShoupCiphertext() {
    }

    public CramerShoupCiphertext(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.u1 = bigInteger;
        this.u2 = bigInteger2;
        this.e = bigInteger3;
        this.v = bigInteger4;
    }

    public CramerShoupCiphertext(byte[] bArr) {
        int iBigEndianToInt = Pack.bigEndianToInt(bArr, 0) + 4;
        this.u1 = new BigInteger(Arrays.copyOfRange(bArr, 4, iBigEndianToInt));
        int i = iBigEndianToInt + 4;
        int iBigEndianToInt2 = Pack.bigEndianToInt(bArr, iBigEndianToInt) + i;
        this.u2 = new BigInteger(Arrays.copyOfRange(bArr, i, iBigEndianToInt2));
        int i2 = iBigEndianToInt2 + 4;
        int iBigEndianToInt3 = Pack.bigEndianToInt(bArr, iBigEndianToInt2) + i2;
        this.e = new BigInteger(Arrays.copyOfRange(bArr, i2, iBigEndianToInt3));
        int i3 = iBigEndianToInt3 + 4;
        this.v = new BigInteger(Arrays.copyOfRange(bArr, i3, Pack.bigEndianToInt(bArr, iBigEndianToInt3) + i3));
    }

    public BigInteger getE() {
        return this.e;
    }

    public BigInteger getU1() {
        return this.u1;
    }

    public BigInteger getU2() {
        return this.u2;
    }

    public BigInteger getV() {
        return this.v;
    }

    public void setE(BigInteger bigInteger) {
        this.e = bigInteger;
    }

    public void setU1(BigInteger bigInteger) {
        this.u1 = bigInteger;
    }

    public void setU2(BigInteger bigInteger) {
        this.u2 = bigInteger;
    }

    public void setV(BigInteger bigInteger) {
        this.v = bigInteger;
    }

    public byte[] toByteArray() {
        byte[] byteArray = this.u1.toByteArray();
        int length = byteArray.length;
        byte[] byteArray2 = this.u2.toByteArray();
        int length2 = byteArray2.length;
        byte[] byteArray3 = this.e.toByteArray();
        int length3 = byteArray3.length;
        byte[] byteArray4 = this.v.toByteArray();
        int length4 = byteArray4.length;
        byte[] bArr = new byte[length + length2 + length3 + length4 + 16];
        Pack.intToBigEndian(length, bArr, 0);
        System.arraycopy(byteArray, 0, bArr, 4, length);
        int i = length + 4;
        Pack.intToBigEndian(length2, bArr, i);
        int i2 = i + 4;
        System.arraycopy(byteArray2, 0, bArr, i2, length2);
        int i3 = i2 + length2;
        Pack.intToBigEndian(length3, bArr, i3);
        int i4 = i3 + 4;
        System.arraycopy(byteArray3, 0, bArr, i4, length3);
        int i5 = i4 + length3;
        Pack.intToBigEndian(length4, bArr, i5);
        System.arraycopy(byteArray4, 0, bArr, i5 + 4, length4);
        return bArr;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("u1: ");
        sb.append(this.u1.toString());
        stringBuffer.append(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("\nu2: ");
        sb2.append(this.u2.toString());
        stringBuffer.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("\ne: ");
        sb3.append(this.e.toString());
        stringBuffer.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("\nv: ");
        sb4.append(this.v.toString());
        stringBuffer.append(StringBuilderCache.release(sb4));
        return stringBuffer.toString();
    }
}
