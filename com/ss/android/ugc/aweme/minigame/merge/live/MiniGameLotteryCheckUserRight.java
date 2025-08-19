package com.ss.android.ugc.aweme.minigame.merge.live;

import X.C1992907ka;
import X.C2047007tJ;
import X.C614502Lc;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MiniGameLotteryCheckUserRight {

    @SerializedName("user_condition")
    public final C2047007tJ LIZ;

    @SerializedName("lottery_info")
    public final C614502Lc LIZIZ;

    @SerializedName("user_customized_condition")
    public final List<C1992907ka> LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiniGameLotteryCheckUserRight)) {
            return false;
        }
        MiniGameLotteryCheckUserRight miniGameLotteryCheckUserRight = (MiniGameLotteryCheckUserRight) obj;
        return Intrinsics.areEqual(this.LIZ, miniGameLotteryCheckUserRight.LIZ) && Intrinsics.areEqual(this.LIZIZ, miniGameLotteryCheckUserRight.LIZIZ) && Intrinsics.areEqual(this.LIZJ, miniGameLotteryCheckUserRight.LIZJ);
    }

    public final int hashCode() {
        C2047007tJ c2047007tJ = this.LIZ;
        int iHashCode = (c2047007tJ == null ? 0 : c2047007tJ.hashCode()) * 31;
        C614502Lc c614502Lc = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c614502Lc == null ? 0 : c614502Lc.hashCode())) * 31;
        List<C1992907ka> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniGameLotteryCheckUserRight(userCondition=");
        sb.append(this.LIZ);
        sb.append(", lotteryInfo=");
        sb.append(this.LIZIZ);
        sb.append(", userCustomizedCondition=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C614502Lc LIZ() {
        return this.LIZIZ;
    }

    public final C2047007tJ LIZIZ() {
        return this.LIZ;
    }

    public final List<C1992907ka> LIZJ() {
        return this.LIZJ;
    }

    public MiniGameLotteryCheckUserRight() {
        this(null, null, CollectionsKt__CollectionsKt.emptyList());
    }

    public MiniGameLotteryCheckUserRight(C2047007tJ c2047007tJ, C614502Lc c614502Lc, List<C1992907ka> list) {
        this.LIZ = c2047007tJ;
        this.LIZIZ = c614502Lc;
        this.LIZJ = list;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 576));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 575));
    }
}
