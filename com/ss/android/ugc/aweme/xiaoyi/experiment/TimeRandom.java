package com.ss.android.ugc.aweme.xiaoyi.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@ABKey("xiaoyi_donation_random_ab")
/* loaded from: classes44.dex */
public final class TimeRandom {

    @Group(isDefault = true, value = "donation_random_ab")
    public static final Config LIZ = new Config(false, false, 0, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(706));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(708));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(707));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(710));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(709));

    public static final class Config {
        public final boolean enableRank;
        public final boolean isRandom;
        public final boolean repeatVideoCheck;
        public final int timeSortedMode;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.isRandom), Boolean.valueOf(this.enableRank), Integer.valueOf(this.timeSortedMode), Boolean.valueOf(this.repeatVideoCheck)};
        }

        public final Config copy(boolean z, boolean z2, int i, boolean z3) {
            return new Config(z, z2, i, z3);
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
            return CheckNpe.toStringFormat("TimeRandom$Config:%s,%s,%s,%s", getObjects());
        }

        public final boolean getEnableRank() {
            return this.enableRank;
        }

        public final boolean getRepeatVideoCheck() {
            return this.repeatVideoCheck;
        }

        public final int getTimeSortedMode() {
            return this.timeSortedMode;
        }

        public final boolean isRandom() {
            return this.isRandom;
        }

        public Config() {
            this(false, false, 0, false);
        }

        public Config(boolean z, boolean z2, int i, boolean z3) {
            this.isRandom = z;
            this.enableRank = z2;
            this.timeSortedMode = i;
            this.repeatVideoCheck = z3;
        }
    }
}
