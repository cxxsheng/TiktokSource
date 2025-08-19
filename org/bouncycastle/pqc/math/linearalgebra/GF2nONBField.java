package org.bouncycastle.pqc.math.linearalgebra;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Array;
import java.security.SecureRandom;
import java.util.Random;

/* loaded from: classes49.dex */
public class GF2nONBField extends GF2nField {
    public int mBit;
    public int mLength;
    public int[][] mMult;
    public int mType;

    public GF2nONBField(int i, SecureRandom secureRandom) {
        super(secureRandom);
        if (i < 3) {
            throw new IllegalArgumentException("k must be at least 3");
        }
        this.mDegree = i;
        int i2 = i / 64;
        this.mLength = i2;
        int i3 = i & 63;
        this.mBit = i3;
        if (i3 == 0) {
            this.mBit = 64;
        } else {
            this.mLength = i2 + 1;
        }
        computeType();
        if (this.mType >= 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("\nThe type of this field is ");
            sb.append(this.mType);
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
        this.mMult = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, this.mDegree, 2);
        for (int i4 = 0; i4 < this.mDegree; i4++) {
            int[] iArr = this.mMult[i4];
            iArr[0] = -1;
            iArr[1] = -1;
        }
        computeMultMatrix();
        computeFieldPolynomial();
        this.fields = new java.util.Vector();
        this.matrices = new java.util.Vector();
    }

    private void computeMultMatrix() {
        int i;
        int i2 = this.mType;
        if ((i2 & 7) == 0) {
            throw new RuntimeException("bisher nur fuer Gausssche Normalbasen implementiert");
        }
        int i3 = (this.mDegree * i2) + 1;
        int[] iArr = new int[i3];
        int iElementOfOrder = i2 == 1 ? 1 : i2 == 2 ? i3 - 1 : elementOfOrder(i2, i3);
        int i4 = 1;
        int i5 = 0;
        while (true) {
            i = this.mType;
            if (i5 >= i) {
                break;
            }
            int i6 = i4;
            for (int i7 = 0; i7 < this.mDegree; i7++) {
                iArr[i6] = i7;
                i6 = (i6 << 1) % i3;
                if (i6 < 0) {
                    i6 += i3;
                }
            }
            i4 = (i4 * iElementOfOrder) % i3;
            if (i4 < 0) {
                i4 += i3;
            }
            i5++;
        }
        if (i != 1) {
            if (i != 2) {
                throw new RuntimeException("only type 1 or type 2 implemented");
            }
            int i8 = 1;
            while (i8 < i3 - 1) {
                int i9 = i8 + 1;
                int[] iArr2 = this.mMult[iArr[i9]];
                int i10 = i3 - i8;
                if (iArr2[0] == -1) {
                    iArr2[0] = iArr[i10];
                } else {
                    iArr2[1] = iArr[i10];
                }
                i8 = i9;
            }
            return;
        }
        int i11 = 1;
        while (i11 < i3 - 1) {
            int i12 = i11 + 1;
            int[] iArr3 = this.mMult[iArr[i12]];
            int i13 = i3 - i11;
            if (iArr3[0] == -1) {
                iArr3[0] = iArr[i13];
            } else {
                iArr3[1] = iArr[i13];
            }
            i11 = i12;
        }
        int i14 = this.mDegree >> 1;
        for (int i15 = 1; i15 <= i14; i15++) {
            int[][] iArr4 = this.mMult;
            int i16 = i15 - 1;
            int[] iArr5 = iArr4[i16];
            if (iArr5[0] == -1) {
                iArr5[0] = (i14 + i15) - 1;
            } else {
                iArr5[1] = (i14 + i15) - 1;
            }
            int[] iArr6 = iArr4[(i14 + i15) - 1];
            if (iArr6[0] == -1) {
                iArr6[0] = i16;
            } else {
                iArr6[1] = i16;
            }
        }
    }

    private void computeType() {
        if ((this.mDegree & 7) == 0) {
            throw new RuntimeException("The extension degree is divisible by 8!");
        }
        this.mType = 1;
        int iGcd = 0;
        while (iGcd != 1) {
            int i = (this.mType * this.mDegree) + 1;
            if (IntegerFunctions.isPrime(i)) {
                int iOrder = IntegerFunctions.order(2, i);
                int i2 = this.mType;
                int i3 = this.mDegree;
                iGcd = IntegerFunctions.gcd((i2 * i3) / iOrder, i3);
            }
            this.mType++;
        }
        int i4 = this.mType - 1;
        this.mType = i4;
        if (i4 == 1) {
            int i5 = (this.mDegree << 1) + 1;
            if (IntegerFunctions.isPrime(i5)) {
                int iOrder2 = IntegerFunctions.order(2, i5);
                int i6 = this.mDegree;
                if (IntegerFunctions.gcd((i6 << 1) / iOrder2, i6) == 1) {
                    this.mType++;
                }
            }
        }
    }

    private int elementOfOrder(int i, int i2) {
        int iNextInt;
        int iOrder;
        Random random = new Random();
        do {
            int i3 = i2 - 1;
            iNextInt = random.nextInt() % i3;
            if (iNextInt < 0) {
                iNextInt += i3;
            }
        } while (iNextInt == 0);
        while (true) {
            iOrder = IntegerFunctions.order(iNextInt, i2);
            if (iOrder % i == 0 && iOrder != 0) {
                break;
            }
        }
        int i4 = i / iOrder;
        int i5 = iNextInt;
        for (int i6 = 2; i6 <= i4; i6++) {
            i5 *= iNextInt;
        }
        return i5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nField
    public void computeCOBMatrix(GF2nField gF2nField) {
        GF2nElement randomRoot;
        int i = this.mDegree;
        if (i != gF2nField.mDegree) {
            throw new IllegalArgumentException("GF2nField.computeCOBMatrix: B1 has a different degree and thus cannot be coverted to!");
        }
        GF2Polynomial[] gF2PolynomialArr = new GF2Polynomial[i];
        for (int i2 = 0; i2 < this.mDegree; i2++) {
            gF2PolynomialArr[i2] = new GF2Polynomial(this.mDegree);
        }
        do {
            randomRoot = gF2nField.getRandomRoot(this.fieldPolynomial);
        } while (randomRoot.isZero());
        GF2nPolynomialElement[] gF2nPolynomialElementArr = new GF2nPolynomialElement[this.mDegree];
        gF2nPolynomialElementArr[0] = randomRoot.clone();
        for (int i3 = 1; i3 < this.mDegree; i3++) {
            gF2nPolynomialElementArr[i3] = gF2nPolynomialElementArr[i3 - 1].square();
        }
        for (int i4 = 0; i4 < this.mDegree; i4++) {
            for (int i5 = 0; i5 < this.mDegree; i5++) {
                if (gF2nPolynomialElementArr[i4].testBit(i5)) {
                    int i6 = this.mDegree;
                    gF2PolynomialArr[(i6 - i5) - 1].setBit((i6 - i4) - 1);
                }
            }
        }
        this.fields.addElement(gF2nField);
        this.matrices.addElement(gF2PolynomialArr);
        gF2nField.fields.addElement(this);
        gF2nField.matrices.addElement(invertMatrix(gF2PolynomialArr));
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nField
    public void computeFieldPolynomial() {
        GF2Polynomial gF2Polynomial;
        int i = this.mType;
        if (i == 1) {
            gF2Polynomial = new GF2Polynomial(this.mDegree + 1, "ALL");
        } else {
            if (i != 2) {
                return;
            }
            GF2Polynomial gF2Polynomial2 = new GF2Polynomial(this.mDegree + 1, "ONE");
            gF2Polynomial = new GF2Polynomial(this.mDegree + 1, "X");
            gF2Polynomial.addToThis(gF2Polynomial2);
            int i2 = 1;
            while (i2 < this.mDegree) {
                GF2Polynomial gF2PolynomialShiftLeft = gF2Polynomial.shiftLeft();
                gF2PolynomialShiftLeft.addToThis(gF2Polynomial2);
                i2++;
                gF2Polynomial2 = gF2Polynomial;
                gF2Polynomial = gF2PolynomialShiftLeft;
            }
        }
        this.fieldPolynomial = gF2Polynomial;
    }

    public int getONBBit() {
        return this.mBit;
    }

    public int getONBLength() {
        return this.mLength;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nField
    public GF2nElement getRandomRoot(GF2Polynomial gF2Polynomial) {
        GF2nPolynomial gF2nPolynomialGcd;
        int degree;
        int degree2;
        GF2nPolynomial gF2nPolynomial = new GF2nPolynomial(gF2Polynomial, this);
        while (gF2nPolynomial.getDegree() > 1) {
            while (true) {
                GF2nONBElement gF2nONBElement = new GF2nONBElement(this, this.random);
                GF2nPolynomial gF2nPolynomial2 = new GF2nPolynomial(2, GF2nONBElement.ZERO(this));
                gF2nPolynomial2.set(1, gF2nONBElement);
                GF2nPolynomial gF2nPolynomial3 = new GF2nPolynomial(gF2nPolynomial2);
                for (int i = 1; i <= this.mDegree - 1; i++) {
                    gF2nPolynomial3 = gF2nPolynomial3.multiplyAndReduce(gF2nPolynomial3, gF2nPolynomial).add(gF2nPolynomial2);
                }
                gF2nPolynomialGcd = gF2nPolynomial3.gcd(gF2nPolynomial);
                degree = gF2nPolynomialGcd.getDegree();
                degree2 = gF2nPolynomial.getDegree();
                if (degree != 0 && degree != degree2) {
                    break;
                }
            }
            gF2nPolynomial = (degree << 1) > degree2 ? gF2nPolynomial.quotient(gF2nPolynomialGcd) : new GF2nPolynomial(gF2nPolynomialGcd);
        }
        return gF2nPolynomial.at(0);
    }

    public int[][] invMatrix(int[][] iArr) throws IllegalArgumentException, NegativeArraySizeException {
        int i = this.mDegree;
        Class cls = Integer.TYPE;
        Array.newInstance((Class<?>) cls, i, i);
        int i2 = this.mDegree;
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) cls, i2, i2);
        for (int i3 = 0; i3 < this.mDegree; i3++) {
            iArr2[i3][i3] = 1;
        }
        for (int i4 = 0; i4 < this.mDegree; i4++) {
            int i5 = i4;
            while (true) {
                int i6 = this.mDegree;
                if (i5 < i6) {
                    iArr[(i6 - 1) - i4][i5] = iArr[i4][i4];
                    i5++;
                }
            }
        }
        return null;
    }
}
