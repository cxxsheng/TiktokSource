package org.bouncycastle.math.ec.endo;

import com.bytedance.memoryx.StringBuilderCache;
import java.math.BigInteger;

/* loaded from: classes41.dex */
public class ScalarSplitParameters {
    public final int bits;
    public final BigInteger g1;
    public final BigInteger g2;
    public final BigInteger v1A;
    public final BigInteger v1B;
    public final BigInteger v2A;
    public final BigInteger v2B;

    public ScalarSplitParameters(BigInteger[] bigIntegerArr, BigInteger[] bigIntegerArr2, BigInteger bigInteger, BigInteger bigInteger2, int i) {
        checkVector(bigIntegerArr, "v1");
        checkVector(bigIntegerArr2, "v2");
        this.v1A = bigIntegerArr[0];
        this.v1B = bigIntegerArr[1];
        this.v2A = bigIntegerArr2[0];
        this.v2B = bigIntegerArr2[1];
        this.g1 = bigInteger;
        this.g2 = bigInteger2;
        this.bits = i;
    }

    public static void checkVector(BigInteger[] bigIntegerArr, String str) {
        if (bigIntegerArr == null || bigIntegerArr.length != 2 || bigIntegerArr[0] == null || bigIntegerArr[1] == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("'");
            sb.append(str);
            sb.append("' must consist of exactly 2 (non-null) values");
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }

    public int getBits() {
        return this.bits;
    }

    public BigInteger getG1() {
        return this.g1;
    }

    public BigInteger getG2() {
        return this.g2;
    }

    public BigInteger getV1A() {
        return this.v1A;
    }

    public BigInteger getV1B() {
        return this.v1B;
    }

    public BigInteger getV2A() {
        return this.v2A;
    }

    public BigInteger getV2B() {
        return this.v2B;
    }
}
