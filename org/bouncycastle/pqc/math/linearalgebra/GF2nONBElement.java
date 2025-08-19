package org.bouncycastle.pqc.math.linearalgebra;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import com.xiaomi.clientreport.data.Config;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.util.Arrays;

/* loaded from: classes49.dex */
public class GF2nONBElement extends GF2nElement {
    public int mBit;
    public int mLength;
    public long[] mPol;
    public static final long[] mBitmask = {1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024, 2048, 4096, 8192, 16384, 32768, 65536, 131072, 262144, 524288, Config.DEFAULT_MAX_FILE_LENGTH, 2097152, 4194304, 8388608, 16777216, 33554432, 67108864, 134217728, 268435456, 536870912, 1073741824, 2147483648L, 4294967296L, 8589934592L, 17179869184L, 34359738368L, 68719476736L, 137438953472L, 274877906944L, 549755813888L, EnvExperiment.COUNT_PENDING_MASK, 2199023255552L, 4398046511104L, 8796093022208L, 17592186044416L, 35184372088832L, 70368744177664L, 140737488355328L, 281474976710656L, 562949953421312L, 1125899906842624L, 2251799813685248L, 4503599627370496L, 9007199254740992L, 18014398509481984L, 36028797018963968L, 72057594037927936L, 144115188075855872L, 288230376151711744L, 576460752303423488L, 1152921504606846976L, 2305843009213693952L, 4611686018427387904L, Long.MIN_VALUE};
    public static final long[] mMaxmask = {1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, 32767, EnvExperiment.INTERVAL_MASK, 131071, 262143, 524287, 1048575, 2097151, 4194303, 8388607, 16777215, 33554431, 67108863, 134217727, 268435455, 536870911, 1073741823, 2147483647L, 4294967295L, 8589934591L, 17179869183L, 34359738367L, 68719476735L, 137438953471L, 274877906943L, 549755813887L, 1099511627775L, 2199023255551L, 4398046511103L, 8796093022207L, 17592186044415L, 35184372088831L, 70368744177663L, 140737488355327L, 281474976710655L, 562949953421311L, 1125899906842623L, 2251799813685247L, 4503599627370495L, 9007199254740991L, 18014398509481983L, 36028797018963967L, 72057594037927935L, 144115188075855871L, 288230376151711743L, 576460752303423487L, 1152921504606846975L, 2305843009213693951L, 4611686018427387903L, Long.MAX_VALUE, -1};
    public static final int[] mIBY64 = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5};

    public GF2nONBElement(GF2nONBElement gF2nONBElement) {
        GF2nField gF2nField = gF2nONBElement.mField;
        this.mField = gF2nField;
        this.mDegree = gF2nField.getDegree();
        this.mLength = ((GF2nONBField) this.mField).getONBLength();
        this.mBit = ((GF2nONBField) this.mField).getONBBit();
        this.mPol = new long[this.mLength];
        assign(gF2nONBElement.getElement());
    }

    public GF2nONBElement(GF2nONBField gF2nONBField, BigInteger bigInteger) {
        this.mField = gF2nONBField;
        this.mDegree = gF2nONBField.getDegree();
        this.mLength = gF2nONBField.getONBLength();
        this.mBit = gF2nONBField.getONBBit();
        this.mPol = new long[this.mLength];
        assign(bigInteger);
    }

    public GF2nONBElement(GF2nONBField gF2nONBField, SecureRandom secureRandom) {
        this.mField = gF2nONBField;
        this.mDegree = gF2nONBField.getDegree();
        this.mLength = gF2nONBField.getONBLength();
        this.mBit = gF2nONBField.getONBBit();
        int i = this.mLength;
        long[] jArr = new long[i];
        this.mPol = jArr;
        if (i <= 1) {
            jArr[0] = secureRandom.nextLong();
            long[] jArr2 = this.mPol;
            jArr2[0] = jArr2[0] >>> (64 - this.mBit);
        } else {
            for (int i2 = 0; i2 < this.mLength - 1; i2++) {
                this.mPol[i2] = secureRandom.nextLong();
            }
            this.mPol[this.mLength - 1] = secureRandom.nextLong() >>> (64 - this.mBit);
        }
    }

    public GF2nONBElement(GF2nONBField gF2nONBField, byte[] bArr) {
        this.mField = gF2nONBField;
        this.mDegree = gF2nONBField.getDegree();
        this.mLength = gF2nONBField.getONBLength();
        this.mBit = gF2nONBField.getONBBit();
        this.mPol = new long[this.mLength];
        assign(bArr);
    }

    public GF2nONBElement(GF2nONBField gF2nONBField, long[] jArr) {
        this.mField = gF2nONBField;
        this.mDegree = gF2nONBField.getDegree();
        this.mLength = gF2nONBField.getONBLength();
        this.mBit = gF2nONBField.getONBBit();
        this.mPol = jArr;
    }

    public static GF2nONBElement ONE(GF2nONBField gF2nONBField) {
        int oNBLength = gF2nONBField.getONBLength();
        long[] jArr = new long[oNBLength];
        int i = 0;
        while (true) {
            int i2 = oNBLength - 1;
            if (i >= i2) {
                jArr[i2] = mMaxmask[gF2nONBField.getONBBit() - 1];
                return new GF2nONBElement(gF2nONBField, jArr);
            }
            jArr[i] = -1;
            i++;
        }
    }

    public static GF2nONBElement ZERO(GF2nONBField gF2nONBField) {
        return new GF2nONBElement(gF2nONBField, new long[gF2nONBField.getONBLength()]);
    }

    private void assign(BigInteger bigInteger) {
        assign(bigInteger.toByteArray());
    }

    private void assign(byte[] bArr) {
        this.mPol = new long[this.mLength];
        for (int i = 0; i < bArr.length; i++) {
            long[] jArr = this.mPol;
            int i2 = i >>> 3;
            jArr[i2] = jArr[i2] | ((bArr[(bArr.length - 1) - i] & 255) << ((i & 7) << 3));
        }
    }

    private void assign(long[] jArr) {
        System.arraycopy(jArr, 0, this.mPol, 0, this.mLength);
    }

    private long[] getElement() {
        long[] jArr = this.mPol;
        long[] jArr2 = new long[jArr.length];
        System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
        return jArr2;
    }

    private long[] getElementReverseOrder() {
        long[] jArr = new long[this.mPol.length];
        int i = 0;
        while (true) {
            if (i >= this.mDegree) {
                return jArr;
            }
            if (testBit((r0 - i) - 1)) {
                int i2 = i >>> 6;
                jArr[i2] = jArr[i2] | mBitmask[i & 63];
            }
            i++;
        }
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public GFElement add(GFElement gFElement) {
        GF2nONBElement gF2nONBElement = new GF2nONBElement(this);
        gF2nONBElement.addToThis(gFElement);
        return gF2nONBElement;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public void addToThis(GFElement gFElement) {
        if (!(gFElement instanceof GF2nONBElement)) {
            throw new RuntimeException();
        }
        GF2nONBElement gF2nONBElement = (GF2nONBElement) gFElement;
        if (!this.mField.equals(gF2nONBElement.mField)) {
            throw new RuntimeException();
        }
        for (int i = 0; i < this.mLength; i++) {
            long[] jArr = this.mPol;
            jArr[i] = jArr[i] ^ gF2nONBElement.mPol[i];
        }
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public void assignOne() {
        int i = 0;
        while (true) {
            int i2 = this.mLength;
            if (i >= i2 - 1) {
                this.mPol[i2 - 1] = mMaxmask[this.mBit - 1];
                return;
            } else {
                this.mPol[i] = -1;
                i++;
            }
        }
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public void assignZero() {
        this.mPol = new long[this.mLength];
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement, org.bouncycastle.pqc.math.linearalgebra.GFElement
    public Object clone() {
        return new GF2nONBElement(this);
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof GF2nONBElement)) {
            return false;
        }
        GF2nONBElement gF2nONBElement = (GF2nONBElement) obj;
        for (int i = 0; i < this.mLength; i++) {
            if (this.mPol[i] != gF2nONBElement.mPol[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public int hashCode() {
        return Arrays.hashCode(this.mPol);
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public GF2nElement increase() {
        GF2nONBElement gF2nONBElement = new GF2nONBElement(this);
        gF2nONBElement.increaseThis();
        return gF2nONBElement;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public void increaseThis() {
        addToThis(ONE((GF2nONBField) this.mField));
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public GFElement invert() {
        GF2nONBElement gF2nONBElement = new GF2nONBElement(this);
        gF2nONBElement.invertThis();
        return gF2nONBElement;
    }

    public void invertThis() {
        if (isZero()) {
            throw new ArithmeticException();
        }
        int i = 31;
        boolean z = false;
        while (!z && i >= 0) {
            if (((this.mDegree - 1) & mBitmask[i]) != 0) {
                z = true;
            }
            i--;
        }
        int i2 = i + 1;
        ZERO((GF2nONBField) this.mField);
        GF2nONBElement gF2nONBElement = new GF2nONBElement(this);
        int i3 = 1;
        for (int i4 = i2 - 1; i4 >= 0; i4--) {
            GF2nElement gF2nElement = (GF2nElement) gF2nONBElement.clone();
            for (int i5 = 1; i5 <= i3; i5++) {
                gF2nElement.squareThis();
            }
            gF2nONBElement.multiplyThisBy(gF2nElement);
            i3 <<= 1;
            if (((this.mDegree - 1) & mBitmask[i4]) != 0) {
                gF2nONBElement.squareThis();
                gF2nONBElement.multiplyThisBy(this);
                i3++;
            }
        }
        gF2nONBElement.squareThis();
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public boolean isOne() {
        boolean z = true;
        int i = 0;
        while (true) {
            int i2 = this.mLength;
            if (i < i2 - 1) {
                if (!z) {
                    break;
                }
                z = (this.mPol[i] & (-1)) == -1;
                i++;
            } else if (z) {
                long j = this.mPol[i2 - 1];
                long[] jArr = mMaxmask;
                int i3 = this.mBit;
                return (j & jArr[i3 + (-1)]) == jArr[i3 - 1];
            }
        }
        return z;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public boolean isZero() {
        boolean z = true;
        for (int i = 0; i < this.mLength && z; i++) {
            z = (this.mPol[i] & (-1)) == 0;
        }
        return z;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public GFElement multiply(GFElement gFElement) {
        GF2nONBElement gF2nONBElement = new GF2nONBElement(this);
        gF2nONBElement.multiplyThisBy(gFElement);
        return gF2nONBElement;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public void multiplyThisBy(GFElement gFElement) {
        boolean z;
        char c;
        boolean z2;
        char c2;
        if (!(gFElement instanceof GF2nONBElement)) {
            throw new RuntimeException("The elements have different representation: not yet implemented");
        }
        GF2nONBElement gF2nONBElement = (GF2nONBElement) gFElement;
        if (!this.mField.equals(gF2nONBElement.mField)) {
            throw new RuntimeException();
        }
        if (equals(gFElement)) {
            squareThis();
            return;
        }
        long[] jArr = this.mPol;
        long[] jArr2 = gF2nONBElement.mPol;
        int i = this.mLength;
        long[] jArr3 = new long[i];
        int[][] iArr = ((GF2nONBField) this.mField).mMult;
        int i2 = i - 1;
        int i3 = this.mBit - 1;
        long[] jArr4 = mBitmask;
        long j = jArr4[63];
        long j2 = jArr4[i3];
        char c3 = 0;
        int i4 = 0;
        while (i4 < this.mDegree) {
            int i5 = 0;
            boolean z3 = false;
            while (i5 < this.mDegree) {
                int[] iArr2 = mIBY64;
                int i6 = iArr2[i5];
                int[] iArr3 = iArr[i5];
                int i7 = iArr3[c3];
                int i8 = iArr2[i7];
                int i9 = i7 & 63;
                long j3 = jArr[i6];
                long[] jArr5 = mBitmask;
                if ((j3 & jArr5[i5 & 63]) != 0) {
                    if ((jArr2[i8] & jArr5[i9]) != 0) {
                        z3 = !z3;
                    }
                    int i10 = iArr3[1];
                    if (i10 != -1) {
                        if ((jArr2[iArr2[i10]] & jArr5[i10 & 63]) != 0) {
                            z3 = !z3;
                        }
                    }
                }
                i5++;
                c3 = 0;
            }
            int i11 = mIBY64[i4];
            int i12 = i4 & 63;
            if (z3) {
                jArr3[i11] = jArr3[i11] ^ mBitmask[i12];
            }
            if (this.mLength > 1) {
                boolean z4 = (jArr[i2] & 1) == 1;
                int i13 = i2 - 1;
                int i14 = i13;
                while (i14 >= 0) {
                    long j4 = jArr[i14];
                    boolean z5 = (j4 & 1) != 0;
                    long j5 = j4 >>> 1;
                    jArr[i14] = j5;
                    if (z4) {
                        jArr[i14] = j5 ^ j;
                    }
                    i14--;
                    z4 = z5;
                }
                long j6 = jArr[i2] >>> 1;
                jArr[i2] = j6;
                if (z4) {
                    jArr[i2] = j6 ^ j2;
                }
                boolean z6 = (jArr2[i2] & 1) == 1;
                while (i13 >= 0) {
                    long j7 = jArr2[i13];
                    boolean z7 = (j7 & 1) != 0;
                    long j8 = j7 >>> 1;
                    jArr2[i13] = j8;
                    if (z6) {
                        jArr2[i13] = j8 ^ j;
                    }
                    i13--;
                    z6 = z7;
                }
                long j9 = jArr2[i2] >>> 1;
                jArr2[i2] = j9;
                if (z6) {
                    jArr2[i2] = j9 ^ j2;
                }
            } else {
                long j10 = jArr[0];
                if ((j10 & 1) == 1) {
                    c = 1;
                    z = true;
                } else {
                    z = false;
                    c = 1;
                }
                long j11 = j10 >>> c;
                jArr[0] = j11;
                if (z) {
                    jArr[0] = j11 ^ j2;
                }
                long j12 = jArr2[0];
                if ((j12 & 1) == 1) {
                    c2 = 1;
                    z2 = true;
                } else {
                    z2 = false;
                    c2 = 1;
                }
                long j13 = j12 >>> c2;
                jArr2[0] = j13;
                if (z2) {
                    jArr2[0] = j13 ^ j2;
                }
            }
            i4++;
            c3 = 0;
        }
        assign(jArr3);
    }

    public void reverseOrder() {
        this.mPol = getElementReverseOrder();
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public GF2nElement solveQuadraticEquation() {
        int i;
        if (trace() == 1) {
            throw new RuntimeException();
        }
        long j = mBitmask[63];
        long[] jArr = new long[this.mLength];
        int i2 = 0;
        long j2 = 0;
        while (true) {
            i = this.mLength;
            if (i2 >= i - 1) {
                break;
            }
            int i3 = 1;
            do {
                long[] jArr2 = mBitmask;
                long j3 = jArr2[i3];
                long j4 = this.mPol[i2];
                if (((j3 & j4) == 0 || (j2 & jArr2[i3 - 1]) == 0) && ((j4 & j3) != 0 || (jArr2[i3 - 1] & j2) != 0)) {
                    j2 ^= j3;
                }
                i3++;
            } while (i3 < 64);
            jArr[i2] = j2;
            j2 = ((j2 & j) == 0 ? (this.mPol[i2 + 1] & 1) != 0 : (1 & this.mPol[i2 + 1]) != 1) ? 1L : 0L;
            i2++;
        }
        int i4 = 63 & this.mDegree;
        long j5 = this.mPol[i - 1];
        for (int i5 = 1; i5 < i4; i5++) {
            long[] jArr3 = mBitmask;
            long j6 = jArr3[i5];
            if (((j6 & j5) == 0 || (jArr3[i5 - 1] & j2) == 0) && ((j6 & j5) != 0 || (jArr3[i5 - 1] & j2) != 0)) {
                j2 ^= j6;
            }
        }
        jArr[this.mLength - 1] = j2;
        return new GF2nONBElement((GF2nONBField) this.mField, jArr);
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public GF2nElement square() {
        GF2nONBElement gF2nONBElement = new GF2nONBElement(this);
        gF2nONBElement.squareThis();
        return gF2nONBElement;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public GF2nElement squareRoot() {
        GF2nONBElement gF2nONBElement = new GF2nONBElement(this);
        gF2nONBElement.squareRootThis();
        return gF2nONBElement;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public void squareRootThis() {
        long[] element = getElement();
        int i = this.mLength - 1;
        int i2 = this.mBit - 1;
        long j = mBitmask[63];
        boolean z = (element[0] & 1) != 0;
        int i3 = i;
        while (i3 >= 0) {
            long j2 = element[i3];
            boolean z2 = (j2 & 1) != 0;
            long j3 = j2 >>> 1;
            element[i3] = j3;
            if (z) {
                if (i3 == i) {
                    element[i3] = j3 ^ mBitmask[i2];
                } else {
                    element[i3] = j3 ^ j;
                }
            }
            i3--;
            z = z2;
        }
        assign(element);
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public void squareThis() {
        long[] element = getElement();
        int i = this.mLength - 1;
        int i2 = this.mBit - 1;
        long[] jArr = mBitmask;
        long j = jArr[63];
        boolean z = (element[i] & jArr[i2]) != 0;
        int i3 = 0;
        while (i3 < i) {
            long j2 = element[i3];
            boolean z2 = (j2 & j) != 0;
            long j3 = j2 << 1;
            element[i3] = j3;
            if (z) {
                element[i3] = 1 ^ j3;
            }
            i3++;
            z = z2;
        }
        long j4 = element[i];
        long[] jArr2 = mBitmask;
        boolean z3 = (jArr2[i2] & j4) != 0;
        long j5 = j4 << 1;
        element[i] = j5;
        if (z) {
            element[i] = j5 ^ 1;
        }
        if (z3) {
            element[i] = jArr2[i2 + 1] ^ element[i];
        }
        assign(element);
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public boolean testBit(int i) {
        return i >= 0 && i <= this.mDegree && (this.mPol[i >>> 6] & mBitmask[i & 63]) != 0;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public boolean testRightmostBit() {
        return (this.mPol[this.mLength - 1] & mBitmask[this.mBit - 1]) != 0;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public byte[] toByteArray() {
        int i = ((this.mDegree - 1) >> 3) + 1;
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = (i2 & 7) << 3;
            bArr[(i - i2) - 1] = (byte) ((this.mPol[i2 >>> 3] & (255 << i3)) >>> i3);
        }
        return bArr;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public BigInteger toFlexiBigInt() {
        return new BigInteger(1, toByteArray());
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public String toString() {
        return toString(16);
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public String toString(int i) {
        StringBuilder sb;
        long[] element = getElement();
        int i2 = this.mBit;
        String strRelease = "";
        if (i == 2) {
            for (int i3 = i2 - 1; i3 >= 0; i3--) {
                if ((element[element.length - 1] & (1 << i3)) == 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append("0");
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append(ProfileManager.VERSION);
                    strRelease = StringBuilderCache.release(sb3);
                }
            }
            for (int length = element.length - 2; length >= 0; length--) {
                int i4 = 63;
                do {
                    if ((element[length] & mBitmask[i4]) == 0) {
                        sb = StringBuilderCache.get();
                        sb.append(strRelease);
                        sb.append("0");
                    } else {
                        sb = StringBuilderCache.get();
                        sb.append(strRelease);
                        sb.append(ProfileManager.VERSION);
                    }
                    strRelease = StringBuilderCache.release(sb);
                    i4--;
                } while (i4 >= 0);
            }
        } else if (i == 16) {
            char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
            for (int length2 = element.length - 1; length2 >= 0; length2--) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease);
                sb4.append(cArr[((int) (element[length2] >>> 60)) & 15]);
                String strRelease2 = StringBuilderCache.release(sb4);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strRelease2);
                sb5.append(cArr[((int) (element[length2] >>> 56)) & 15]);
                String strRelease3 = StringBuilderCache.release(sb5);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(strRelease3);
                sb6.append(cArr[((int) (element[length2] >>> 52)) & 15]);
                String strRelease4 = StringBuilderCache.release(sb6);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(strRelease4);
                sb7.append(cArr[((int) (element[length2] >>> 48)) & 15]);
                String strRelease5 = StringBuilderCache.release(sb7);
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(strRelease5);
                sb8.append(cArr[((int) (element[length2] >>> 44)) & 15]);
                String strRelease6 = StringBuilderCache.release(sb8);
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(strRelease6);
                sb9.append(cArr[((int) (element[length2] >>> 40)) & 15]);
                String strRelease7 = StringBuilderCache.release(sb9);
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append(strRelease7);
                sb10.append(cArr[((int) (element[length2] >>> 36)) & 15]);
                String strRelease8 = StringBuilderCache.release(sb10);
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append(strRelease8);
                sb11.append(cArr[((int) (element[length2] >>> 32)) & 15]);
                String strRelease9 = StringBuilderCache.release(sb11);
                StringBuilder sb12 = StringBuilderCache.get();
                sb12.append(strRelease9);
                sb12.append(cArr[((int) (element[length2] >>> 28)) & 15]);
                String strRelease10 = StringBuilderCache.release(sb12);
                StringBuilder sb13 = StringBuilderCache.get();
                sb13.append(strRelease10);
                sb13.append(cArr[((int) (element[length2] >>> 24)) & 15]);
                String strRelease11 = StringBuilderCache.release(sb13);
                StringBuilder sb14 = StringBuilderCache.get();
                sb14.append(strRelease11);
                sb14.append(cArr[((int) (element[length2] >>> 20)) & 15]);
                String strRelease12 = StringBuilderCache.release(sb14);
                StringBuilder sb15 = StringBuilderCache.get();
                sb15.append(strRelease12);
                sb15.append(cArr[((int) (element[length2] >>> 16)) & 15]);
                String strRelease13 = StringBuilderCache.release(sb15);
                StringBuilder sb16 = StringBuilderCache.get();
                sb16.append(strRelease13);
                sb16.append(cArr[((int) (element[length2] >>> 12)) & 15]);
                String strRelease14 = StringBuilderCache.release(sb16);
                StringBuilder sb17 = StringBuilderCache.get();
                sb17.append(strRelease14);
                sb17.append(cArr[((int) (element[length2] >>> 8)) & 15]);
                String strRelease15 = StringBuilderCache.release(sb17);
                StringBuilder sb18 = StringBuilderCache.get();
                sb18.append(strRelease15);
                sb18.append(cArr[((int) (element[length2] >>> 4)) & 15]);
                String strRelease16 = StringBuilderCache.release(sb18);
                StringBuilder sb19 = StringBuilderCache.get();
                sb19.append(strRelease16);
                sb19.append(cArr[((int) element[length2]) & 15]);
                String strRelease17 = StringBuilderCache.release(sb19);
                StringBuilder sb20 = StringBuilderCache.get();
                sb20.append(strRelease17);
                sb20.append(" ");
                strRelease = StringBuilderCache.release(sb20);
            }
        }
        return strRelease;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public int trace() {
        int i = this.mLength - 1;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = 0;
            do {
                if ((this.mPol[i3] & mBitmask[i4]) != 0) {
                    i2 ^= 1;
                }
                i4++;
            } while (i4 < 64);
        }
        int i5 = this.mBit;
        for (int i6 = 0; i6 < i5; i6++) {
            if ((this.mPol[i] & mBitmask[i6]) != 0) {
                i2 ^= 1;
            }
        }
        return i2;
    }
}
