package com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS243S0300000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class C2BottomTabStyleConfig {

    @SerializedName("homepage_hot")
    public final List<BaseEntranceConfig> LIZ;

    @SerializedName("homepage_square")
    public final List<BaseEntranceConfig> LIZIZ;
    public Boolean LIZJ;
    public Boolean LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2BottomTabStyleConfig)) {
            return false;
        }
        C2BottomTabStyleConfig c2BottomTabStyleConfig = (C2BottomTabStyleConfig) obj;
        return Intrinsics.areEqual(this.LIZ, c2BottomTabStyleConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2BottomTabStyleConfig.LIZIZ);
    }

    public final int hashCode() {
        List<BaseEntranceConfig> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<BaseEntranceConfig> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("C2BottomTabStyleConfig(homepageHotConfigList=");
        sb.append(this.LIZ);
        sb.append(", homepageSquareConfigList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2BottomTabStyleConfig() {
        this(null, null);
    }

    public final BaseEntranceConfig LIZ() {
        return (BaseEntranceConfig) this.LJ.getValue();
    }

    public final BaseEntranceConfig LIZIZ() {
        return (BaseEntranceConfig) this.LJFF.getValue();
    }

    public final boolean LIZLLL() {
        boolean zLJ;
        boolean zLJ2;
        Boolean bool = this.LIZJ;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            return bool.booleanValue();
        }
        if (LIZ() == null && LIZIZ() == null) {
            this.LIZJ = Boolean.FALSE;
            return false;
        }
        BaseEntranceConfig baseEntranceConfigLIZ = LIZ();
        if (baseEntranceConfigLIZ != null) {
            Boolean bool2 = baseEntranceConfigLIZ.LJ;
            if (bool2 != null) {
                Intrinsics.checkNotNull(bool2);
                zLJ2 = bool2.booleanValue();
            } else {
                zLJ2 = baseEntranceConfigLIZ.LJ();
                baseEntranceConfigLIZ.LJ = Boolean.valueOf(zLJ2);
            }
            if (!zLJ2) {
                this.LIZJ = Boolean.FALSE;
                return false;
            }
        }
        BaseEntranceConfig baseEntranceConfigLIZIZ = LIZIZ();
        if (baseEntranceConfigLIZIZ != null) {
            Boolean bool3 = baseEntranceConfigLIZIZ.LJ;
            if (bool3 != null) {
                Intrinsics.checkNotNull(bool3);
                zLJ = bool3.booleanValue();
            } else {
                zLJ = baseEntranceConfigLIZIZ.LJ();
                baseEntranceConfigLIZIZ.LJ = Boolean.valueOf(zLJ);
            }
            if (!zLJ) {
                this.LIZJ = Boolean.FALSE;
                return false;
            }
        }
        this.LIZJ = Boolean.TRUE;
        return true;
    }

    public final void LIZJ(Function1<? super Boolean, Unit> isReady) {
        Intrinsics.checkNotNullParameter(isReady, "isReady");
        Boolean bool = this.LIZLLL;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            isReady.invoke(bool);
            return;
        }
        if (!LIZLLL()) {
            Boolean bool2 = Boolean.FALSE;
            this.LIZLLL = bool2;
            isReady.invoke(bool2);
            return;
        }
        if (LIZ() == null && LIZIZ() == null) {
            Boolean bool3 = Boolean.FALSE;
            this.LIZLLL = bool3;
            isReady.invoke(bool3);
            return;
        }
        AtomicInteger atomicInteger = new AtomicInteger(0);
        if (LIZ() != null) {
            atomicInteger.incrementAndGet();
        }
        if (LIZIZ() != null) {
            atomicInteger.incrementAndGet();
        }
        BaseEntranceConfig baseEntranceConfigLIZ = LIZ();
        if (baseEntranceConfigLIZ != null) {
            baseEntranceConfigLIZ.LIZJ(new ALambdaS243S0300000_20(atomicInteger, (AtomicInteger) this, (C2BottomTabStyleConfig) isReady, (Function1<? super Boolean, Unit>) 6));
        }
        BaseEntranceConfig baseEntranceConfigLIZIZ = LIZIZ();
        if (baseEntranceConfigLIZIZ != null) {
            baseEntranceConfigLIZIZ.LIZJ(new ALambdaS243S0300000_20(atomicInteger, (AtomicInteger) this, (C2BottomTabStyleConfig) isReady, (Function1<? super Boolean, Unit>) 7));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2BottomTabStyleConfig(List<? extends BaseEntranceConfig> list, List<? extends BaseEntranceConfig> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 269));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 270));
    }
}
