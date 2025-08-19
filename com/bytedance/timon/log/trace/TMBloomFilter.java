package com.bytedance.timon.log.trace;

import X.C1243490iM4;
import X.InterfaceC1245340iP3;
import X.InterfaceC832770Weu;
import com.bytedance.timonbase.TMEnv;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS485S0000000_27;
import kotlin.jvm.internal.ALambdaS19S0101100_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes21.dex */
public final class TMBloomFilter {
    public final int LIZ;
    public final int LIZIZ;
    public final InterfaceC1245340iP3 LIZJ;

    public TMBloomFilter() {
        throw null;
    }

    public static final class PersistBitArray implements InterfaceC1245340iP3 {
        public static final InterfaceC832770Weu LJFF = C1243490iM4.LIZJ().LIZ(1, TMEnv.LJ, "timon_bloom_filter_repo");
        public final long LIZ;
        public final int LIZIZ;
        public final long LIZJ;
        public final Lazy LIZLLL;
        public final int LJ;

        @Override // X.InterfaceC1245340iP3
        public final boolean get(int i) {
            if (((1 << (i % 8)) & ((ByteBuffer) this.LIZLLL.getValue()).get(i / 8)) != 0) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC1245340iP3
        public final void LIZ(int i) {
            int i2 = i / 8;
            ((ByteBuffer) this.LIZLLL.getValue()).put(i2, (byte) (((byte) (1 << (i % 8))) | ((ByteBuffer) this.LIZLLL.getValue()).get(i2)));
        }

        public PersistBitArray(int i, int i2, long j) {
            this.LJ = i;
            InterfaceC832770Weu interfaceC832770Weu = LJFF;
            long j2 = interfaceC832770Weu.getLong("bf_create_time", 0L);
            this.LIZ = j2;
            int i3 = interfaceC832770Weu.getInt("bf_size", 0);
            this.LIZIZ = i3;
            long j3 = interfaceC832770Weu.getLong("update_version_code", 0L);
            this.LIZJ = j3;
            int i4 = (i + 7) / 8;
            this.LJ = i4;
            if (j2 == 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                interfaceC832770Weu.putLong("bf_create_time", jCurrentTimeMillis);
                this.LIZ = jCurrentTimeMillis;
            }
            if (i3 == 0) {
                interfaceC832770Weu.putInt("bf_size", i4);
                this.LIZIZ = i4;
            }
            if (j3 == 0) {
                interfaceC832770Weu.putLong("update_version_code", j);
                this.LIZJ = j;
            }
            this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS19S0101100_27(this, j, i2, 2));
        }
    }

    public final Integer[] LIZ(int i) throws NoSuchAlgorithmException {
        int i2 = this.LIZIZ;
        Integer[] numArr = new Integer[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            numArr[i3] = 0;
        }
        String strValueOf = String.valueOf(i);
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkExpressionValueIsNotNull(charsetForName, "Charset.forName(\"UTF-8\")");
        if (strValueOf != null) {
            byte[] bytes = strValueOf.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            int i4 = this.LIZIZ;
            for (int i5 = 0; i5 < i4; i5++) {
                messageDigest.update(bytes);
                messageDigest.update((byte) i5);
                byte[] hash = messageDigest.digest();
                Intrinsics.checkExpressionValueIsNotNull(hash, "hash");
                int i6 = 0;
                for (byte b : hash) {
                    i6 = ((i6 << 8) + b) & UserPublishActiveness.INVALID_VALUE;
                }
                numArr[i5] = Integer.valueOf(i6 % this.LIZ);
            }
            return numArr;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public TMBloomFilter(long j, int i, double d, int i2) {
        AFLambdaS485S0000000_27 aFLambdaS485S0000000_27 = AFLambdaS485S0000000_27.get$arr$(0);
        int iCeil = (int) Math.ceil(((-i) * MathKt__MathJVMKt.log2(d)) / MathKt__MathJVMKt.log2(2.0d));
        this.LIZ = iCeil;
        this.LIZIZ = (int) Math.ceil((iCeil / i) * MathKt__MathJVMKt.log2(2.0d));
        this.LIZJ = (InterfaceC1245340iP3) aFLambdaS485S0000000_27.invoke(Integer.valueOf(iCeil), Integer.valueOf(i2), Long.valueOf(j));
    }
}
