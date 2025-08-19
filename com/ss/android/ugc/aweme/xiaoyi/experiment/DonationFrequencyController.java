package com.ss.android.ugc.aweme.xiaoyi.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;

@ABKey("xiaoyi_opt_frequency_control")
/* loaded from: classes49.dex */
public final class DonationFrequencyController {

    @Group(isDefault = true, value = "frequency_control_config")
    public static final Config LIZ = new Config(false, 172800000, 86400000, 604800000, 172800000);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(422));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(425));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(424));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(423));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(427));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(426));

    public static final class Config {
        public final boolean enable;
        public final long firstStageFrequencyLimit;
        public final long firstStageInterval;
        public final long secondStageFrequencyLimit;
        public final long secondStageInterval;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.enable), Long.valueOf(this.firstStageInterval), Long.valueOf(this.firstStageFrequencyLimit), Long.valueOf(this.secondStageInterval), Long.valueOf(this.secondStageFrequencyLimit)};
        }

        public final Config copy(boolean z, long j, long j2, long j3, long j4) {
            return new Config(z, j, j2, j3, j4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Config) {
                return CheckNpe.checkEqual(((Config) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("DonationFrequencyController$Config:%s,%s,%s,%s,%s", getObjects());
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final long getFirstStageFrequencyLimit() {
            return this.firstStageFrequencyLimit;
        }

        public final long getFirstStageInterval() {
            return this.firstStageInterval;
        }

        public final long getSecondStageFrequencyLimit() {
            return this.secondStageFrequencyLimit;
        }

        public final long getSecondStageInterval() {
            return this.secondStageInterval;
        }

        public Config() {
            this(false, 172800000L, 86400000L, 604800000L, 172800000L);
        }

        public Config(boolean z, long j, long j2, long j3, long j4) {
            this.enable = z;
            this.firstStageInterval = j;
            this.firstStageFrequencyLimit = j2;
            this.secondStageInterval = j3;
            this.secondStageFrequencyLimit = j4;
        }
    }
}
