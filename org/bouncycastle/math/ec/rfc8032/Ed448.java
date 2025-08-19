package org.bouncycastle.math.ec.rfc8032;

import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.security.SecureRandom;
import org.bouncycastle.crypto.Xof;
import org.bouncycastle.crypto.digests.SHAKEDigest;
import org.bouncycastle.math.ec.rfc7748.X448;
import org.bouncycastle.math.ec.rfc7748.X448Field;
import org.bouncycastle.math.raw.Nat;
import org.bouncycastle.util.Arrays;

/* loaded from: classes41.dex */
public abstract class Ed448 {
    public static final byte[] DOM4_PREFIX = {83, 105, 103, 69, 100, 52, 52, 56};
    public static final int[] P = {-1, -1, -1, -1, -1, -1, -1, -2, -1, -1, -1, -1, -1, -1};
    public static final int[] L = {-1420278541, 595116690, -1916432555, 560775794, -1361693040, -1001465015, 2093622249, -1, -1, -1, -1, -1, -1, 1073741823};
    public static final int[] B_x = {118276190, 40534716, 9670182, 135141552, 85017403, 259173222, 68333082, 171784774, 174973732, 15824510, 73756743, 57518561, 94773951, 248652241, 107736333, 82941708};
    public static final int[] B_y = {36764180, 8885695, 130592152, 20104429, 163904957, 30304195, 121295871, 5901357, 125344798, 171541512, 175338348, 209069246, 3626697, 38307682, 24032956, 110359655};
    public static final Object precompLock = new Object();
    public static PointExt[] precompBaseTable = null;
    public static int[] precompBase = null;

    public static final class Algorithm {
    }

    public static class F extends X448Field {
    }

    public static class PointExt {
        public int[] x;
        public int[] y;
        public int[] z;

        public PointExt() {
            this.x = X448Field.create();
            this.y = X448Field.create();
            this.z = X448Field.create();
        }
    }

    public static class PointPrecomp {
        public int[] x;
        public int[] y;

        public PointPrecomp() {
            this.x = X448Field.create();
            this.y = X448Field.create();
        }
    }

    public static byte[] calculateS(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int[] iArr = new int[28];
        int i = 0;
        decodeScalar(bArr, 0, iArr);
        int[] iArr2 = new int[14];
        decodeScalar(bArr2, 0, iArr2);
        int[] iArr3 = new int[14];
        decodeScalar(bArr3, 0, iArr3);
        Nat.mulAddTo(14, iArr2, iArr3, iArr);
        byte[] bArr4 = new byte[114];
        do {
            encode32(iArr[i], bArr4, i * 4);
            i++;
        } while (i < 28);
        return reduceScalar(bArr4);
    }

    public static boolean checkContextVar(byte[] bArr) {
        return bArr != null && bArr.length < 256;
    }

    public static int checkPoint(int[] iArr, int[] iArr2) {
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        int[] iArrCreate3 = X448Field.create();
        X448Field.sqr(iArr, iArrCreate2);
        X448Field.sqr(iArr2, iArrCreate3);
        X448Field.mul(iArrCreate2, iArrCreate3, iArrCreate);
        X448Field.add(iArrCreate2, iArrCreate3, iArrCreate2);
        X448Field.mul(iArrCreate, 39081, iArrCreate);
        X448Field.subOne(iArrCreate);
        X448Field.add(iArrCreate, iArrCreate2, iArrCreate);
        X448Field.normalize(iArrCreate);
        return X448Field.isZero(iArrCreate);
    }

    public static int checkPoint(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        int[] iArrCreate3 = X448Field.create();
        int[] iArrCreate4 = X448Field.create();
        X448Field.sqr(iArr, iArrCreate2);
        X448Field.sqr(iArr2, iArrCreate3);
        X448Field.sqr(iArr3, iArrCreate4);
        X448Field.mul(iArrCreate2, iArrCreate3, iArrCreate);
        X448Field.add(iArrCreate2, iArrCreate3, iArrCreate2);
        X448Field.mul(iArrCreate2, iArrCreate4, iArrCreate2);
        X448Field.sqr(iArrCreate4, iArrCreate4);
        X448Field.mul(iArrCreate, 39081, iArrCreate);
        X448Field.sub(iArrCreate, iArrCreate4, iArrCreate);
        X448Field.add(iArrCreate, iArrCreate2, iArrCreate);
        X448Field.normalize(iArrCreate);
        return X448Field.isZero(iArrCreate);
    }

    public static boolean checkPointVar(byte[] bArr) {
        if ((bArr[56] & Byte.MAX_VALUE) != 0) {
            return false;
        }
        decode32(bArr, 0, new int[14], 0, 14);
        return !Nat.gte(14, r1, P);
    }

    public static boolean checkScalarVar(byte[] bArr) {
        if (bArr[56] != 0) {
            return false;
        }
        decodeScalar(bArr, 0, new int[14]);
        return !Nat.gte(14, r1, L);
    }

    public static Xof createPrehash() {
        return createXof();
    }

    public static Xof createXof() {
        return new SHAKEDigest(256);
    }

    public static int decode16(byte[] bArr, int i) {
        return ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255);
    }

    public static int decode24(byte[] bArr, int i) {
        int i2 = i + 1;
        return ((bArr[i2 + 1] & 255) << 16) | (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
    }

    public static int decode32(byte[] bArr, int i) {
        int i2 = i + 1;
        int i3 = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i4 = i2 + 1;
        return (bArr[i4 + 1] << 24) | i3 | ((bArr[i4] & 255) << 16);
    }

    public static void decode32(byte[] bArr, int i, int[] iArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            iArr[i2 + i4] = decode32(bArr, (i4 * 4) + i);
        }
    }

    public static boolean decodePointVar(byte[] bArr, int i, boolean z, PointExt pointExt) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i + 57);
        if (!checkPointVar(bArrCopyOfRange)) {
            return false;
        }
        byte b = bArrCopyOfRange[56];
        int i2 = (b & 128) >>> 7;
        bArrCopyOfRange[56] = (byte) (b & Byte.MAX_VALUE);
        X448Field.decode(bArrCopyOfRange, 0, pointExt.y);
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        X448Field.sqr(pointExt.y, iArrCreate);
        X448Field.mul(iArrCreate, 39081, iArrCreate2);
        X448Field.negate(iArrCreate, iArrCreate);
        X448Field.addOne(iArrCreate);
        X448Field.addOne(iArrCreate2);
        if (!X448Field.sqrtRatioVar(iArrCreate, iArrCreate2, pointExt.x)) {
            return false;
        }
        X448Field.normalize(pointExt.x);
        if (i2 == 1 && X448Field.isZeroVar(pointExt.x)) {
            return false;
        }
        int[] iArr = pointExt.x;
        if (z ^ (i2 != (iArr[0] & 1))) {
            X448Field.negate(iArr, iArr);
        }
        pointExtendXY(pointExt);
        return true;
    }

    public static void decodeScalar(byte[] bArr, int i, int[] iArr) {
        decode32(bArr, i, iArr, 0, 14);
    }

    public static void dom4(Xof xof, byte b, byte[] bArr) {
        byte[] bArr2 = DOM4_PREFIX;
        int length = bArr2.length;
        int i = length + 2;
        int length2 = bArr.length + i;
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bArr2, 0, bArr3, 0, length);
        bArr3[length] = b;
        bArr3[length + 1] = (byte) bArr.length;
        System.arraycopy(bArr, 0, bArr3, i, bArr.length);
        xof.update(bArr3, 0, length2);
    }

    public static void encode24(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) i;
        int i3 = i2 + 1;
        bArr[i3] = (byte) (i >>> 8);
        bArr[i3 + 1] = (byte) (i >>> 16);
    }

    public static void encode32(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) i;
        int i3 = i2 + 1;
        bArr[i3] = (byte) (i >>> 8);
        int i4 = i3 + 1;
        bArr[i4] = (byte) (i >>> 16);
        bArr[i4 + 1] = (byte) (i >>> 24);
    }

    public static void encode56(long j, byte[] bArr, int i) {
        encode32((int) j, bArr, i);
        encode24((int) (j >>> 32), bArr, i + 4);
    }

    public static int encodePoint(PointExt pointExt, byte[] bArr, int i) {
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        X448Field.inv(pointExt.z, iArrCreate2);
        X448Field.mul(pointExt.x, iArrCreate2, iArrCreate);
        X448Field.mul(pointExt.y, iArrCreate2, iArrCreate2);
        X448Field.normalize(iArrCreate);
        X448Field.normalize(iArrCreate2);
        int iCheckPoint = checkPoint(iArrCreate, iArrCreate2);
        X448Field.encode(iArrCreate2, bArr, i);
        bArr[(i + 57) - 1] = (byte) ((iArrCreate[0] & 1) << 7);
        return iCheckPoint;
    }

    public static void generatePrivateKey(SecureRandom secureRandom, byte[] bArr) {
        secureRandom.nextBytes(bArr);
    }

    public static void generatePublicKey(byte[] bArr, int i, byte[] bArr2, int i2) {
        Xof xofCreateXof = createXof();
        byte[] bArr3 = new byte[114];
        xofCreateXof.update(bArr, i, 57);
        xofCreateXof.doFinal(bArr3, 0, 114);
        byte[] bArr4 = new byte[57];
        pruneScalar(bArr3, 0, bArr4);
        scalarMultBaseEncoded(bArr4, bArr2, i2);
    }

    public static int getWindow4(int[] iArr, int i) {
        return (iArr[i >>> 3] >>> ((i & 7) << 2)) & 15;
    }

    public static byte[] getWnafVar(int[] iArr, int i) {
        int[] iArr2 = new int[28];
        int i2 = 0;
        int i3 = 14;
        int i4 = 28;
        int i5 = 0;
        while (true) {
            i3--;
            if (i3 < 0) {
                break;
            }
            int i6 = iArr[i3];
            int i7 = i4 - 1;
            iArr2[i7] = (i5 << 16) | (i6 >>> 16);
            i4 = i7 - 1;
            iArr2[i4] = i6;
            i5 = i6;
        }
        byte[] bArr = new byte[447];
        int i8 = 1 << i;
        int i9 = i8 - 1;
        int i10 = i8 >>> 1;
        int i11 = 0;
        int i12 = 0;
        do {
            int i13 = iArr2[i2];
            while (i11 < 16) {
                int i14 = i13 >>> i11;
                if ((i14 & 1) == i12) {
                    i11++;
                } else {
                    int i15 = (i14 & i9) + i12;
                    int i16 = i15 & i10;
                    int i17 = i15 - (i16 << 1);
                    i12 = i16 >>> (i - 1);
                    bArr[(i2 << 4) + i11] = (byte) i17;
                    i11 += i;
                }
            }
            i2++;
            i11 -= 16;
        } while (i2 < 28);
        return bArr;
    }

    public static void implSign(Xof xof, byte[] bArr, byte[] bArr2, byte[] bArr3, int i, byte[] bArr4, byte b, byte[] bArr5, int i2, int i3, byte[] bArr6, int i4) {
        dom4(xof, b, bArr4);
        xof.update(bArr, 57, 57);
        xof.update(bArr5, i2, i3);
        xof.doFinal(bArr, 0, bArr.length);
        byte[] bArrReduceScalar = reduceScalar(bArr);
        byte[] bArr7 = new byte[57];
        scalarMultBaseEncoded(bArrReduceScalar, bArr7, 0);
        dom4(xof, b, bArr4);
        xof.update(bArr7, 0, 57);
        xof.update(bArr3, i, 57);
        xof.update(bArr5, i2, i3);
        xof.doFinal(bArr, 0, bArr.length);
        byte[] bArrCalculateS = calculateS(bArrReduceScalar, reduceScalar(bArr), bArr2);
        System.arraycopy(bArr7, 0, bArr6, i4, 57);
        System.arraycopy(bArrCalculateS, 0, bArr6, i4 + 57, 57);
    }

    public static void implSign(byte[] bArr, int i, byte[] bArr2, byte b, byte[] bArr3, int i2, int i3, byte[] bArr4, int i4) {
        if (!checkContextVar(bArr2)) {
            throw new IllegalArgumentException("ctx");
        }
        Xof xofCreateXof = createXof();
        byte[] bArr5 = new byte[114];
        xofCreateXof.update(bArr, i, 57);
        xofCreateXof.doFinal(bArr5, 0, 114);
        byte[] bArr6 = new byte[57];
        pruneScalar(bArr5, 0, bArr6);
        byte[] bArr7 = new byte[57];
        scalarMultBaseEncoded(bArr6, bArr7, 0);
        implSign(xofCreateXof, bArr5, bArr6, bArr7, 0, bArr2, b, bArr3, i2, i3, bArr4, i4);
    }

    public static void implSign(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte b, byte[] bArr4, int i3, int i4, byte[] bArr5, int i5) {
        if (!checkContextVar(bArr3)) {
            throw new IllegalArgumentException("ctx");
        }
        Xof xofCreateXof = createXof();
        byte[] bArr6 = new byte[114];
        xofCreateXof.update(bArr, i, 57);
        xofCreateXof.doFinal(bArr6, 0, 114);
        byte[] bArr7 = new byte[57];
        pruneScalar(bArr6, 0, bArr7);
        implSign(xofCreateXof, bArr6, bArr7, bArr2, i2, bArr3, b, bArr4, i3, i4, bArr5, i5);
    }

    public static boolean implVerify(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte b, byte[] bArr4, int i3, int i4) {
        if (!checkContextVar(bArr3)) {
            throw new IllegalArgumentException("ctx");
        }
        int i5 = i + 57;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i5);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i5, i + 114);
        if (!checkPointVar(bArrCopyOfRange) || !checkScalarVar(bArrCopyOfRange2)) {
            return false;
        }
        PointExt pointExt = new PointExt();
        if (!decodePointVar(bArr2, i2, true, pointExt)) {
            return false;
        }
        Xof xofCreateXof = createXof();
        byte[] bArr5 = new byte[114];
        dom4(xofCreateXof, b, bArr3);
        xofCreateXof.update(bArrCopyOfRange, 0, 57);
        xofCreateXof.update(bArr2, i2, 57);
        xofCreateXof.update(bArr4, i3, i4);
        xofCreateXof.doFinal(bArr5, 0, 114);
        byte[] bArrReduceScalar = reduceScalar(bArr5);
        int[] iArr = new int[14];
        decodeScalar(bArrCopyOfRange2, 0, iArr);
        int[] iArr2 = new int[14];
        decodeScalar(bArrReduceScalar, 0, iArr2);
        PointExt pointExt2 = new PointExt();
        scalarMultStrausVar(iArr, iArr2, pointExt, pointExt2);
        byte[] bArr6 = new byte[57];
        return encodePoint(pointExt2, bArr6, 0) != 0 && Arrays.areEqual(bArr6, bArrCopyOfRange);
    }

    public static void pointAdd(PointExt pointExt, PointExt pointExt2) {
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        int[] iArrCreate3 = X448Field.create();
        int[] iArrCreate4 = X448Field.create();
        int[] iArrCreate5 = X448Field.create();
        int[] iArrCreate6 = X448Field.create();
        int[] iArrCreate7 = X448Field.create();
        int[] iArrCreate8 = X448Field.create();
        X448Field.mul(pointExt.z, pointExt2.z, iArrCreate);
        X448Field.sqr(iArrCreate, iArrCreate2);
        X448Field.mul(pointExt.x, pointExt2.x, iArrCreate3);
        X448Field.mul(pointExt.y, pointExt2.y, iArrCreate4);
        X448Field.mul(iArrCreate3, iArrCreate4, iArrCreate5);
        X448Field.mul(iArrCreate5, 39081, iArrCreate5);
        X448Field.add(iArrCreate2, iArrCreate5, iArrCreate6);
        X448Field.sub(iArrCreate2, iArrCreate5, iArrCreate7);
        X448Field.add(pointExt.x, pointExt.y, iArrCreate2);
        X448Field.add(pointExt2.x, pointExt2.y, iArrCreate5);
        X448Field.mul(iArrCreate2, iArrCreate5, iArrCreate8);
        X448Field.add(iArrCreate4, iArrCreate3, iArrCreate2);
        X448Field.sub(iArrCreate4, iArrCreate3, iArrCreate5);
        X448Field.carry(iArrCreate2);
        X448Field.sub(iArrCreate8, iArrCreate2, iArrCreate8);
        X448Field.mul(iArrCreate8, iArrCreate, iArrCreate8);
        X448Field.mul(iArrCreate5, iArrCreate, iArrCreate5);
        X448Field.mul(iArrCreate6, iArrCreate8, pointExt2.x);
        X448Field.mul(iArrCreate5, iArrCreate7, pointExt2.y);
        X448Field.mul(iArrCreate6, iArrCreate7, pointExt2.z);
    }

    public static void pointAddPrecomp(PointPrecomp pointPrecomp, PointExt pointExt) {
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        int[] iArrCreate3 = X448Field.create();
        int[] iArrCreate4 = X448Field.create();
        int[] iArrCreate5 = X448Field.create();
        int[] iArrCreate6 = X448Field.create();
        int[] iArrCreate7 = X448Field.create();
        X448Field.sqr(pointExt.z, iArrCreate);
        X448Field.mul(pointPrecomp.x, pointExt.x, iArrCreate2);
        X448Field.mul(pointPrecomp.y, pointExt.y, iArrCreate3);
        X448Field.mul(iArrCreate2, iArrCreate3, iArrCreate4);
        X448Field.mul(iArrCreate4, 39081, iArrCreate4);
        X448Field.add(iArrCreate, iArrCreate4, iArrCreate5);
        X448Field.sub(iArrCreate, iArrCreate4, iArrCreate6);
        X448Field.add(pointPrecomp.x, pointPrecomp.y, iArrCreate);
        X448Field.add(pointExt.x, pointExt.y, iArrCreate4);
        X448Field.mul(iArrCreate, iArrCreate4, iArrCreate7);
        X448Field.add(iArrCreate3, iArrCreate2, iArrCreate);
        X448Field.sub(iArrCreate3, iArrCreate2, iArrCreate4);
        X448Field.carry(iArrCreate);
        X448Field.sub(iArrCreate7, iArrCreate, iArrCreate7);
        X448Field.mul(iArrCreate7, pointExt.z, iArrCreate7);
        X448Field.mul(iArrCreate4, pointExt.z, iArrCreate4);
        X448Field.mul(iArrCreate5, iArrCreate7, pointExt.x);
        X448Field.mul(iArrCreate4, iArrCreate6, pointExt.y);
        X448Field.mul(iArrCreate5, iArrCreate6, pointExt.z);
    }

    public static void pointAddVar(boolean z, PointExt pointExt, PointExt pointExt2) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        int[] iArrCreate3 = X448Field.create();
        int[] iArrCreate4 = X448Field.create();
        int[] iArrCreate5 = X448Field.create();
        int[] iArrCreate6 = X448Field.create();
        int[] iArrCreate7 = X448Field.create();
        int[] iArrCreate8 = X448Field.create();
        if (z) {
            X448Field.sub(pointExt.y, pointExt.x, iArrCreate8);
            iArr2 = iArrCreate2;
            iArr = iArrCreate5;
            iArr4 = iArrCreate6;
            iArr3 = iArrCreate7;
        } else {
            X448Field.add(pointExt.y, pointExt.x, iArrCreate8);
            iArr = iArrCreate2;
            iArr2 = iArrCreate5;
            iArr3 = iArrCreate6;
            iArr4 = iArrCreate7;
        }
        X448Field.mul(pointExt.z, pointExt2.z, iArrCreate);
        X448Field.sqr(iArrCreate, iArrCreate2);
        X448Field.mul(pointExt.x, pointExt2.x, iArrCreate3);
        X448Field.mul(pointExt.y, pointExt2.y, iArrCreate4);
        X448Field.mul(iArrCreate3, iArrCreate4, iArrCreate5);
        X448Field.mul(iArrCreate5, 39081, iArrCreate5);
        X448Field.add(iArrCreate2, iArrCreate5, iArr3);
        X448Field.sub(iArrCreate2, iArrCreate5, iArr4);
        X448Field.add(pointExt2.x, pointExt2.y, iArrCreate5);
        X448Field.mul(iArrCreate8, iArrCreate5, iArrCreate8);
        X448Field.add(iArrCreate4, iArrCreate3, iArr);
        X448Field.sub(iArrCreate4, iArrCreate3, iArr2);
        X448Field.carry(iArr);
        X448Field.sub(iArrCreate8, iArrCreate2, iArrCreate8);
        X448Field.mul(iArrCreate8, iArrCreate, iArrCreate8);
        X448Field.mul(iArrCreate5, iArrCreate, iArrCreate5);
        X448Field.mul(iArrCreate6, iArrCreate8, pointExt2.x);
        X448Field.mul(iArrCreate5, iArrCreate7, pointExt2.y);
        X448Field.mul(iArrCreate6, iArrCreate7, pointExt2.z);
    }

    public static PointExt pointCopy(PointExt pointExt) {
        PointExt pointExt2 = new PointExt();
        pointCopy(pointExt, pointExt2);
        return pointExt2;
    }

    public static void pointCopy(PointExt pointExt, PointExt pointExt2) {
        X448Field.copy(pointExt.x, 0, pointExt2.x, 0);
        X448Field.copy(pointExt.y, 0, pointExt2.y, 0);
        X448Field.copy(pointExt.z, 0, pointExt2.z, 0);
    }

    public static void pointDouble(PointExt pointExt) {
        int[] iArrCreate = X448Field.create();
        int[] iArrCreate2 = X448Field.create();
        int[] iArrCreate3 = X448Field.create();
        int[] iArrCreate4 = X448Field.create();
        int[] iArrCreate5 = X448Field.create();
        int[] iArrCreate6 = X448Field.create();
        X448Field.add(pointExt.x, pointExt.y, iArrCreate);
        X448Field.sqr(iArrCreate, iArrCreate);
        X448Field.sqr(pointExt.x, iArrCreate2);
        X448Field.sqr(pointExt.y, iArrCreate3);
        X448Field.add(iArrCreate2, iArrCreate3, iArrCreate4);
        X448Field.carry(iArrCreate4);
        X448Field.sqr(pointExt.z, iArrCreate5);
        X448Field.add(iArrCreate5, iArrCreate5, iArrCreate5);
        X448Field.carry(iArrCreate5);
        X448Field.sub(iArrCreate4, iArrCreate5, iArrCreate6);
        X448Field.sub(iArrCreate, iArrCreate4, iArrCreate);
        X448Field.sub(iArrCreate2, iArrCreate3, iArrCreate2);
        X448Field.mul(iArrCreate, iArrCreate6, pointExt.x);
        X448Field.mul(iArrCreate4, iArrCreate2, pointExt.y);
        X448Field.mul(iArrCreate4, iArrCreate6, pointExt.z);
    }

    public static void pointExtendXY(PointExt pointExt) {
        X448Field.one(pointExt.z);
    }

    public static void pointLookup(int i, int i2, PointPrecomp pointPrecomp) {
        int i3 = i * 16 * 2 * 16;
        int i4 = 0;
        do {
            int i5 = ((i4 ^ i2) - 1) >> 31;
            X448Field.cmov(i5, precompBase, i3, pointPrecomp.x, 0);
            int i6 = i3 + 16;
            X448Field.cmov(i5, precompBase, i6, pointPrecomp.y, 0);
            i3 = i6 + 16;
            i4++;
        } while (i4 < 16);
    }

    public static void pointLookup(int[] iArr, int i, int[] iArr2, PointExt pointExt) {
        int window4 = getWindow4(iArr, i);
        int i2 = (window4 >>> 3) ^ 1;
        int i3 = (window4 ^ (-i2)) & 7;
        int i4 = 0;
        int i5 = 0;
        do {
            int i6 = ((i4 ^ i3) - 1) >> 31;
            X448Field.cmov(i6, iArr2, i5, pointExt.x, 0);
            int i7 = i5 + 16;
            X448Field.cmov(i6, iArr2, i7, pointExt.y, 0);
            int i8 = i7 + 16;
            X448Field.cmov(i6, iArr2, i8, pointExt.z, 0);
            i5 = i8 + 16;
            i4++;
        } while (i4 < 8);
        X448Field.cnegate(i2, pointExt.x);
    }

    public static int[] pointPrecompute(PointExt pointExt, int i) {
        PointExt pointExtPointCopy = pointCopy(pointExt);
        PointExt pointExtPointCopy2 = pointCopy(pointExtPointCopy);
        pointDouble(pointExtPointCopy2);
        int[] iArrCreateTable = X448Field.createTable(i * 3);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            X448Field.copy(pointExtPointCopy.x, 0, iArrCreateTable, i2);
            int i4 = i2 + 16;
            X448Field.copy(pointExtPointCopy.y, 0, iArrCreateTable, i4);
            int i5 = i4 + 16;
            X448Field.copy(pointExtPointCopy.z, 0, iArrCreateTable, i5);
            i2 = i5 + 16;
            i3++;
            if (i3 == i) {
                return iArrCreateTable;
            }
            pointAdd(pointExtPointCopy2, pointExtPointCopy);
        }
    }

    public static PointExt[] pointPrecomputeVar(PointExt pointExt, int i) {
        PointExt pointExtPointCopy = pointCopy(pointExt);
        pointDouble(pointExtPointCopy);
        PointExt[] pointExtArr = new PointExt[i];
        pointExtArr[0] = pointCopy(pointExt);
        for (int i2 = 1; i2 < i; i2++) {
            PointExt pointExtPointCopy2 = pointCopy(pointExtArr[i2 - 1]);
            pointExtArr[i2] = pointExtPointCopy2;
            pointAddVar(false, pointExtPointCopy, pointExtPointCopy2);
        }
        return pointExtArr;
    }

    public static void pointSetNeutral(PointExt pointExt) {
        X448Field.zero(pointExt.x);
        X448Field.one(pointExt.y);
        X448Field.one(pointExt.z);
    }

    public static void precompute() {
        synchronized (precompLock) {
            if (precompBase != null) {
                return;
            }
            PointExt pointExt = new PointExt();
            X448Field.copy(B_x, 0, pointExt.x, 0);
            X448Field.copy(B_y, 0, pointExt.y, 0);
            pointExtendXY(pointExt);
            precompBaseTable = pointPrecomputeVar(pointExt, 32);
            precompBase = X448Field.createTable(BalanceExecutionNormalLow.ID);
            int i = 0;
            for (int i2 = 0; i2 < 5; i2++) {
                PointExt[] pointExtArr = new PointExt[5];
                PointExt pointExt2 = new PointExt();
                pointSetNeutral(pointExt2);
                int i3 = 0;
                while (true) {
                    int i4 = 1;
                    if (i3 >= 5) {
                        break;
                    }
                    pointAddVar(true, pointExt, pointExt2);
                    pointDouble(pointExt);
                    pointExtArr[i3] = pointCopy(pointExt);
                    if (i2 + i3 != 8) {
                        do {
                            pointDouble(pointExt);
                            i4++;
                        } while (i4 < 18);
                    }
                    i3++;
                }
                PointExt[] pointExtArr2 = new PointExt[16];
                pointExtArr2[0] = pointExt2;
                int i5 = 0;
                int i6 = 1;
                do {
                    int i7 = 1 << i5;
                    int i8 = 0;
                    while (i8 < i7) {
                        PointExt pointExtPointCopy = pointCopy(pointExtArr2[i6 - i7]);
                        pointExtArr2[i6] = pointExtPointCopy;
                        pointAddVar(false, pointExtArr[i5], pointExtPointCopy);
                        i8++;
                        i6++;
                    }
                    i5++;
                } while (i5 < 4);
                int[] iArrCreateTable = X448Field.createTable(16);
                int[] iArrCreate = X448Field.create();
                X448Field.copy(pointExtArr2[0].z, 0, iArrCreate, 0);
                X448Field.copy(iArrCreate, 0, iArrCreateTable, 0);
                int i9 = 0;
                while (true) {
                    i9++;
                    if (i9 >= 16) {
                        break;
                    }
                    X448Field.mul(iArrCreate, pointExtArr2[i9].z, iArrCreate);
                    X448Field.copy(iArrCreate, 0, iArrCreateTable, i9 * 16);
                }
                X448Field.invVar(iArrCreate, iArrCreate);
                int i10 = i9 - 1;
                int[] iArrCreate2 = X448Field.create();
                while (i10 > 0) {
                    int i11 = i10 - 1;
                    X448Field.copy(iArrCreateTable, i11 * 16, iArrCreate2, 0);
                    X448Field.mul(iArrCreate2, iArrCreate, iArrCreate2);
                    X448Field.copy(iArrCreate2, 0, iArrCreateTable, i10 * 16);
                    X448Field.mul(iArrCreate, pointExtArr2[i10].z, iArrCreate);
                    i10 = i11;
                }
                X448Field.copy(iArrCreate, 0, iArrCreateTable, 0);
                int i12 = 0;
                do {
                    PointExt pointExt3 = pointExtArr2[i12];
                    X448Field.copy(iArrCreateTable, i12 * 16, pointExt3.z, 0);
                    int[] iArr = pointExt3.x;
                    X448Field.mul(iArr, pointExt3.z, iArr);
                    int[] iArr2 = pointExt3.y;
                    X448Field.mul(iArr2, pointExt3.z, iArr2);
                    X448Field.copy(pointExt3.x, 0, precompBase, i);
                    int i13 = i + 16;
                    X448Field.copy(pointExt3.y, 0, precompBase, i13);
                    i = i13 + 16;
                    i12++;
                } while (i12 < 16);
            }
        }
    }

    public static void pruneScalar(byte[] bArr, int i, byte[] bArr2) {
        System.arraycopy(bArr, i, bArr2, 0, 56);
        bArr2[0] = (byte) (bArr2[0] & 252);
        bArr2[55] = (byte) (bArr2[55] | 128);
        bArr2[56] = 0;
    }

    public static byte[] reduceScalar(byte[] bArr) {
        long jDecode32 = decode32(bArr, 84) & 4294967295L;
        long jDecode322 = decode32(bArr, 91) & 4294967295L;
        long jDecode323 = decode32(bArr, 98) & 4294967295L;
        long jDecode324 = decode32(bArr, 105) & 4294967295L;
        long jDecode16 = decode16(bArr, 112) & 4294967295L;
        long jDecode24 = ((decode24(bArr, 109) << 4) & 4294967295L) + (jDecode324 >>> 28);
        long j = jDecode324 & 268435455;
        long jDecode242 = ((decode24(bArr, 102) << 4) & 4294967295L) + (jDecode323 >>> 28);
        long j2 = jDecode323 & 268435455;
        long jDecode325 = (decode32(bArr, 70) & 4294967295L) + (jDecode16 * 96434764) + (jDecode24 * 227822194) + (j * 149865618) + (jDecode242 * 550336261);
        long jDecode243 = ((decode24(bArr, 95) << 4) & 4294967295L) + (jDecode322 >>> 28);
        long j3 = jDecode322 & 268435455;
        long jDecode244 = ((decode24(bArr, 60) << 4) & 4294967295L) + (jDecode16 * 30366549) + (jDecode24 * 163752818) + (j * 258169998) + (jDecode242 * 96434764) + (j2 * 227822194) + (jDecode243 * 149865618) + (j3 * 550336261);
        long jDecode245 = ((decode24(bArr, 88) << 4) & 4294967295L) + (jDecode32 >>> 28);
        long jDecode246 = ((decode24(bArr, 74) << 4) & 4294967295L) + (jDecode16 * 227822194) + (jDecode24 * 149865618) + (j * 550336261) + (jDecode325 >>> 28);
        long jDecode326 = (decode32(bArr, 77) & 4294967295L) + (jDecode16 * 149865618) + (jDecode24 * 550336261) + (jDecode246 >>> 28);
        long jDecode247 = ((decode24(bArr, 81) << 4) & 4294967295L) + (jDecode16 * 550336261) + (jDecode326 >>> 28);
        long j4 = jDecode326 & 268435455;
        long j5 = (jDecode32 & 268435455) + (jDecode247 >>> 28);
        long j6 = jDecode247 & 268435455;
        long jDecode327 = (decode32(bArr, 49) & 4294967295L) + (j * 43969588) + (jDecode242 * 30366549) + (j2 * 163752818) + (jDecode243 * 258169998) + (j3 * 96434764) + (jDecode245 * 227822194) + (j5 * 149865618) + (j6 * 550336261);
        long jDecode328 = (decode32(bArr, 63) & 4294967295L) + (jDecode16 * 163752818) + (jDecode24 * 258169998) + (j * 96434764) + (jDecode242 * 227822194) + (j2 * 149865618) + (jDecode243 * 550336261) + (jDecode244 >>> 28);
        long jDecode248 = ((decode24(bArr, 67) << 4) & 4294967295L) + (jDecode16 * 258169998) + (jDecode24 * 96434764) + (j * 227822194) + (jDecode242 * 149865618) + (j2 * 550336261) + (jDecode328 >>> 28);
        long j7 = (jDecode325 & 268435455) + (jDecode248 >>> 28);
        long j8 = jDecode248 & 268435455;
        long j9 = (jDecode246 & 268435455) + (j7 >>> 28);
        long j10 = j7 & 268435455;
        long jDecode249 = ((decode24(bArr, 53) << 4) & 4294967295L) + (jDecode24 * 43969588) + (j * 30366549) + (jDecode242 * 163752818) + (j2 * 258169998) + (jDecode243 * 96434764) + (j3 * 227822194) + (jDecode245 * 149865618) + (j5 * 550336261) + (jDecode327 >>> 28);
        long jDecode329 = (decode32(bArr, 56) & 4294967295L) + (jDecode16 * 43969588) + (jDecode24 * 30366549) + (j * 163752818) + (jDecode242 * 258169998) + (j2 * 96434764) + (jDecode243 * 227822194) + (j3 * 149865618) + (jDecode245 * 550336261) + (jDecode249 >>> 28);
        long j11 = jDecode249 & 268435455;
        long j12 = (jDecode244 & 268435455) + (jDecode329 >>> 28);
        long j13 = (jDecode328 & 268435455) + (j12 >>> 28);
        long j14 = j12 & 268435455;
        long j15 = ((jDecode329 & 268435455) * 4) + (j11 >>> 26) + 1;
        long jDecode3210 = (decode32(bArr, 0) & 4294967295L) + (78101261 * j15);
        long jDecode2410 = ((decode24(bArr, 4) << 4) & 4294967295L) + (43969588 * j14) + (141809365 * j15) + (jDecode3210 >>> 28);
        long jDecode3211 = (decode32(bArr, 7) & 4294967295L) + (j13 * 43969588) + (30366549 * j14) + (175155932 * j15) + (jDecode2410 >>> 28);
        long jDecode2411 = ((decode24(bArr, 11) << 4) & 4294967295L) + (j8 * 43969588) + (j13 * 30366549) + (163752818 * j14) + (64542499 * j15) + (jDecode3211 >>> 28);
        long jDecode3212 = (decode32(bArr, 14) & 4294967295L) + (j10 * 43969588) + (j8 * 30366549) + (j13 * 163752818) + (258169998 * j14) + (158326419 * j15) + (jDecode2411 >>> 28);
        long jDecode2412 = ((decode24(bArr, 18) << 4) & 4294967295L) + (j9 * 43969588) + (j10 * 30366549) + (j8 * 163752818) + (j13 * 258169998) + (96434764 * j14) + (191173276 * j15) + (jDecode3212 >>> 28);
        long jDecode3213 = (decode32(bArr, 21) & 4294967295L) + (j4 * 43969588) + (j9 * 30366549) + (j10 * 163752818) + (j8 * 258169998) + (j13 * 96434764) + (227822194 * j14) + (104575268 * j15) + (jDecode2412 >>> 28);
        long jDecode2413 = ((decode24(bArr, 25) << 4) & 4294967295L) + (j6 * 43969588) + (j4 * 30366549) + (j9 * 163752818) + (j10 * 258169998) + (j8 * 96434764) + (j13 * 227822194) + (149865618 * j14) + (j15 * 137584065) + (jDecode3213 >>> 28);
        long jDecode3214 = (decode32(bArr, 28) & 4294967295L) + (j5 * 43969588) + (j6 * 30366549) + (j4 * 163752818) + (j9 * 258169998) + (j10 * 96434764) + (j8 * 227822194) + (j13 * 149865618) + (j14 * 550336261) + (jDecode2413 >>> 28);
        long jDecode2414 = ((decode24(bArr, 32) << 4) & 4294967295L) + (jDecode245 * 43969588) + (j5 * 30366549) + (j6 * 163752818) + (j4 * 258169998) + (j9 * 96434764) + (j10 * 227822194) + (j8 * 149865618) + (j13 * 550336261) + (jDecode3214 >>> 28);
        long jDecode3215 = (decode32(bArr, 35) & 4294967295L) + (j3 * 43969588) + (jDecode245 * 30366549) + (j5 * 163752818) + (j6 * 258169998) + (j4 * 96434764) + (j9 * 227822194) + (j10 * 149865618) + (j8 * 550336261) + (jDecode2414 >>> 28);
        long jDecode2415 = ((decode24(bArr, 39) << 4) & 4294967295L) + (jDecode243 * 43969588) + (j3 * 30366549) + (jDecode245 * 163752818) + (j5 * 258169998) + (j6 * 96434764) + (j4 * 227822194) + (j9 * 149865618) + (j10 * 550336261) + (jDecode3215 >>> 28);
        long jDecode3216 = (decode32(bArr, 42) & 4294967295L) + (j2 * 43969588) + (jDecode243 * 30366549) + (j3 * 163752818) + (jDecode245 * 258169998) + (j5 * 96434764) + (j6 * 227822194) + (j4 * 149865618) + (j9 * 550336261) + (jDecode2415 >>> 28);
        long jDecode2416 = ((decode24(bArr, 46) << 4) & 4294967295L) + (jDecode242 * 43969588) + (j2 * 30366549) + (jDecode243 * 163752818) + (j3 * 258169998) + (jDecode245 * 96434764) + (j5 * 227822194) + (j6 * 149865618) + (j4 * 550336261) + (jDecode3216 >>> 28);
        long j16 = (jDecode327 & 268435455) + (jDecode2416 >>> 28);
        long j17 = (j11 & 67108863) + (j16 >>> 28);
        long j18 = (j17 >>> 26) - 1;
        long j19 = (jDecode3210 & 268435455) - (j18 & 78101261);
        long j20 = ((jDecode2410 & 268435455) - (j18 & 141809365)) + (j19 >> 28);
        long j21 = ((jDecode3211 & 268435455) - (j18 & 175155932)) + (j20 >> 28);
        long j22 = ((jDecode2411 & 268435455) - (j18 & 64542499)) + (j21 >> 28);
        long j23 = ((jDecode3212 & 268435455) - (j18 & 158326419)) + (j22 >> 28);
        long j24 = ((jDecode2412 & 268435455) - (j18 & 191173276)) + (j23 >> 28);
        long j25 = ((jDecode3213 & 268435455) - (j18 & 104575268)) + (j24 >> 28);
        long j26 = ((jDecode2413 & 268435455) - (j18 & 137584065)) + (j25 >> 28);
        long j27 = (jDecode3214 & 268435455) + (j26 >> 28);
        long j28 = (jDecode2414 & 268435455) + (j27 >> 28);
        long j29 = (jDecode3215 & 268435455) + (j28 >> 28);
        long j30 = (jDecode2415 & 268435455) + (j29 >> 28);
        long j31 = (jDecode3216 & 268435455) + (j30 >> 28);
        long j32 = (jDecode2416 & 268435455) + (j31 >> 28);
        long j33 = (j16 & 268435455) + (j32 >> 28);
        byte[] bArr2 = new byte[57];
        encode56(((j20 & 268435455) << 28) | (j19 & 268435455), bArr2, 0);
        encode56(((j22 & 268435455) << 28) | (j21 & 268435455), bArr2, 7);
        encode56((j23 & 268435455) | ((j24 & 268435455) << 28), bArr2, 14);
        encode56((j25 & 268435455) | ((j26 & 268435455) << 28), bArr2, 21);
        encode56((j27 & 268435455) | ((j28 & 268435455) << 28), bArr2, 28);
        encode56((j29 & 268435455) | ((j30 & 268435455) << 28), bArr2, 35);
        encode56((j31 & 268435455) | ((j32 & 268435455) << 28), bArr2, 42);
        encode56((((j17 & 67108863) + (j33 >> 28)) << 28) | (j33 & 268435455), bArr2, 49);
        return bArr2;
    }

    public static void scalarMult(byte[] bArr, PointExt pointExt, PointExt pointExt2) {
        int[] iArr = new int[14];
        int i = 0;
        decodeScalar(bArr, 0, iArr);
        Nat.shiftDownBits(14, iArr, 2, 0);
        Nat.cadd(14, (~iArr[0]) & 1, iArr, L, iArr);
        Nat.shiftDownBit(14, iArr, 1);
        int[] iArrPointPrecompute = pointPrecompute(pointExt, 8);
        PointExt pointExt3 = new PointExt();
        pointLookup(iArr, 111, iArrPointPrecompute, pointExt2);
        int i2 = 110;
        do {
            int i3 = 0;
            do {
                pointDouble(pointExt2);
                i3++;
            } while (i3 < 4);
            pointLookup(iArr, i2, iArrPointPrecompute, pointExt3);
            pointAdd(pointExt3, pointExt2);
            i2--;
        } while (i2 >= 0);
        do {
            pointDouble(pointExt2);
            i++;
        } while (i < 2);
    }

    public static void scalarMultBase(byte[] bArr, PointExt pointExt) {
        precompute();
        int[] iArr = new int[15];
        decodeScalar(bArr, 0, iArr);
        iArr[14] = Nat.cadd(14, (~iArr[0]) & 1, iArr, L, iArr) + 4;
        Nat.shiftDownBit(15, iArr, 0);
        PointPrecomp pointPrecomp = new PointPrecomp();
        pointSetNeutral(pointExt);
        int i = 17;
        while (true) {
            int i2 = i;
            for (int i3 = 0; i3 < 5; i3++) {
                int i4 = 0;
                int i5 = 0;
                do {
                    i5 = (i5 & (~(1 << i4))) ^ ((iArr[i2 >>> 5] >>> (i2 & 31)) << i4);
                    i2 += 18;
                    i4++;
                } while (i4 < 5);
                int i6 = (i5 >>> 4) & 1;
                pointLookup(i3, ((-i6) ^ i5) & 15, pointPrecomp);
                X448Field.cnegate(i6, pointPrecomp.x);
                pointAddPrecomp(pointPrecomp, pointExt);
            }
            i--;
            if (i < 0) {
                return;
            } else {
                pointDouble(pointExt);
            }
        }
    }

    public static void scalarMultBaseEncoded(byte[] bArr, byte[] bArr2, int i) {
        PointExt pointExt = new PointExt();
        scalarMultBase(bArr, pointExt);
        if (encodePoint(pointExt, bArr2, i) == 0) {
            throw new IllegalStateException();
        }
    }

    public static void scalarMultBaseXY(X448.Friend friend, byte[] bArr, int i, int[] iArr, int[] iArr2) {
        if (friend == null) {
            throw new NullPointerException("This method is only for use by X448");
        }
        byte[] bArr2 = new byte[57];
        pruneScalar(bArr, i, bArr2);
        PointExt pointExt = new PointExt();
        scalarMultBase(bArr2, pointExt);
        if (checkPoint(pointExt.x, pointExt.y, pointExt.z) == 0) {
            throw new IllegalStateException();
        }
        X448Field.copy(pointExt.x, 0, iArr, 0);
        X448Field.copy(pointExt.y, 0, iArr2, 0);
    }

    public static void scalarMultStrausVar(int[] iArr, int[] iArr2, PointExt pointExt, PointExt pointExt2) {
        precompute();
        byte[] wnafVar = getWnafVar(iArr, 7);
        byte[] wnafVar2 = getWnafVar(iArr2, 5);
        PointExt[] pointExtArrPointPrecomputeVar = pointPrecomputeVar(pointExt, 8);
        pointSetNeutral(pointExt2);
        int i = 446;
        while (true) {
            byte b = wnafVar[i];
            if (b != 0) {
                int i2 = b >> 31;
                pointAddVar(i2 != 0, precompBaseTable[(b ^ i2) >>> 1], pointExt2);
            }
            byte b2 = wnafVar2[i];
            if (b2 != 0) {
                int i3 = b2 >> 31;
                pointAddVar(i3 != 0, pointExtArrPointPrecomputeVar[(b2 ^ i3) >>> 1], pointExt2);
            }
            i--;
            if (i < 0) {
                return;
            } else {
                pointDouble(pointExt2);
            }
        }
    }

    public static void sign(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte[] bArr4, int i3, int i4, byte[] bArr5, int i5) {
        implSign(bArr, i, bArr2, i2, bArr3, (byte) 0, bArr4, i3, i4, bArr5, i5);
    }

    public static void sign(byte[] bArr, int i, byte[] bArr2, byte[] bArr3, int i2, int i3, byte[] bArr4, int i4) {
        implSign(bArr, i, bArr2, (byte) 0, bArr3, i2, i3, bArr4, i4);
    }

    public static void signPrehash(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, Xof xof, byte[] bArr4, int i3) {
        byte[] bArr5 = new byte[64];
        if (64 != xof.doFinal(bArr5, 0, 64)) {
            throw new IllegalArgumentException("ph");
        }
        implSign(bArr, i, bArr2, i2, bArr3, (byte) 1, bArr5, 0, 64, bArr4, i3);
    }

    public static void signPrehash(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte[] bArr4, int i3, byte[] bArr5, int i4) {
        implSign(bArr, i, bArr2, i2, bArr3, (byte) 1, bArr4, i3, 64, bArr5, i4);
    }

    public static void signPrehash(byte[] bArr, int i, byte[] bArr2, Xof xof, byte[] bArr3, int i2) {
        byte[] bArr4 = new byte[64];
        if (64 != xof.doFinal(bArr4, 0, 64)) {
            throw new IllegalArgumentException("ph");
        }
        implSign(bArr, i, bArr2, (byte) 1, bArr4, 0, 64, bArr3, i2);
    }

    public static void signPrehash(byte[] bArr, int i, byte[] bArr2, byte[] bArr3, int i2, byte[] bArr4, int i3) {
        implSign(bArr, i, bArr2, (byte) 1, bArr3, i2, 64, bArr4, i3);
    }

    public static boolean verify(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte[] bArr4, int i3, int i4) {
        return implVerify(bArr, i, bArr2, i2, bArr3, (byte) 0, bArr4, i3, i4);
    }

    public static boolean verifyPrehash(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, Xof xof) {
        byte[] bArr4 = new byte[64];
        if (64 == xof.doFinal(bArr4, 0, 64)) {
            return implVerify(bArr, i, bArr2, i2, bArr3, (byte) 1, bArr4, 0, 64);
        }
        throw new IllegalArgumentException("ph");
    }

    public static boolean verifyPrehash(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte[] bArr4, int i3) {
        return implVerify(bArr, i, bArr2, i2, bArr3, (byte) 1, bArr4, i3, 64);
    }
}
