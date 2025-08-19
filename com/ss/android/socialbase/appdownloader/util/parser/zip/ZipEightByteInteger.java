package com.ss.android.socialbase.appdownloader.util.parser.zip;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import java.math.BigInteger;

/* loaded from: classes41.dex */
public final class ZipEightByteInteger {
    public static final ZipEightByteInteger ZERO = new ZipEightByteInteger(0);
    public final BigInteger value;

    public BigInteger getValue() {
        return this.value;
    }

    public byte[] getBytes() {
        return getBytes(this.value);
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    public long getLongValue() {
        return this.value.longValue();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZipEightByteInteger value: ");
        sb.append(this.value);
        return StringBuilderCache.release(sb);
    }

    public ZipEightByteInteger(byte[] bArr) {
        this(bArr, 0);
    }

    public static long getLongValue(byte[] bArr) {
        return getLongValue(bArr, 0);
    }

    public static BigInteger getValue(byte[] bArr) {
        return getValue(bArr, 0);
    }

    public ZipEightByteInteger(long j) {
        this(BigInteger.valueOf(j));
    }

    public static byte[] getBytes(long j) {
        return getBytes(BigInteger.valueOf(j));
    }

    public boolean equals(Object obj) {
        if ((obj instanceof ZipEightByteInteger) && this.value.equals(((ZipEightByteInteger) obj).getValue())) {
            return true;
        }
        return false;
    }

    public ZipEightByteInteger(BigInteger bigInteger) {
        this.value = bigInteger;
    }

    public static byte[] getBytes(BigInteger bigInteger) {
        long jLongValue = bigInteger.longValue();
        byte[] bArr = {(byte) (255 & jLongValue), (byte) ((65280 & jLongValue) >> 8), (byte) ((EnvExperiment.LOW_THREAD_COUNT_MASK & jLongValue) >> 16), (byte) ((EnvExperiment.NORMAL_THREAD_COUNT_MASK & jLongValue) >> 24), (byte) ((EnvExperiment.HIGH_THREAD_COUNT_MASK & jLongValue) >> 32), (byte) ((280375465082880L & jLongValue) >> 40), (byte) ((71776119061217280L & jLongValue) >> 48), (byte) ((jLongValue & 9151314442816847872L) >> 56)};
        if (bigInteger.testBit(63)) {
            bArr[7] = (byte) (bArr[7] | Byte.MIN_VALUE);
        }
        return bArr;
    }

    public ZipEightByteInteger(byte[] bArr, int i) {
        this.value = getValue(bArr, i);
    }

    public static long getLongValue(byte[] bArr, int i) {
        return getValue(bArr, i).longValue();
    }

    public static BigInteger getValue(byte[] bArr, int i) {
        int i2 = i + 7;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(((bArr[i2] << 56) & 9151314442816847872L) + ((bArr[i + 6] << 48) & 71776119061217280L) + ((bArr[i + 5] << 40) & 280375465082880L) + ((bArr[i + 4] << 32) & EnvExperiment.HIGH_THREAD_COUNT_MASK) + ((bArr[i + 3] << 24) & EnvExperiment.NORMAL_THREAD_COUNT_MASK) + ((bArr[i + 2] << 16) & EnvExperiment.LOW_THREAD_COUNT_MASK) + ((bArr[i + 1] << 8) & 65280) + (bArr[i] & 255));
        if ((bArr[i2] & Byte.MIN_VALUE) == -128) {
            return bigIntegerValueOf.setBit(63);
        }
        return bigIntegerValueOf;
    }
}
