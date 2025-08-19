package com.ss.android.ugc.aweme.container.common.fragment;

import X.C1002590c5W;
import X.C972830bJW;
import X.C980480bVr;
import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.fence.NearbyC2SearchStyleConfig;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2StrategyManager {
    public static final C972830bJW<NearbyC2StrategyManager> LJII = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(196));
    public final NearbyPageType LIZ;
    public final Keva LIZIZ;
    public NearbyC2SearchStyleConfig LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    public final boolean LIZ() {
        return ((Boolean) this.LJ.getValue()).booleanValue();
    }

    public final int LIZJ() {
        return ((Number) this.LJFF.getValue()).intValue();
    }

    public final NearbyC2SearchStyleConfig LIZIZ() {
        NearbyC2SearchStyleConfig nearbyC2SearchStyleConfig = this.LIZJ;
        if (nearbyC2SearchStyleConfig == null) {
            String string = this.LIZIZ.getString("key_nearby_dual_search_config", "");
            if (!TextUtils.isEmpty(string)) {
                return (NearbyC2SearchStyleConfig) GsonUtil.fromJson(string, NearbyC2SearchStyleConfig.class);
            }
            NearbyC2SearchStyleConfig nearbyC2SearchStyleConfig2 = new NearbyC2SearchStyleConfig();
            nearbyC2SearchStyleConfig2.setStyle(0);
            this.LIZJ = nearbyC2SearchStyleConfig2;
            return nearbyC2SearchStyleConfig2;
        }
        return nearbyC2SearchStyleConfig;
    }

    @Deprecated(message = "使用 NearbyFeedStyle#isLifeDual 代替")
    public final boolean LIZLLL() {
        int i = C980480bVr.LIZ[this.LIZ.ordinal()];
        if (i == 1 || i == 2 || ((Number) this.LIZLLL.getValue()).intValue() == C2StrategyType.DUAL_NO_SEARCH.getValue() || ((Number) this.LIZLLL.getValue()).intValue() == C2StrategyType.DUAL_WITH_SEARCH.getValue()) {
            return true;
        }
        return false;
    }

    public NearbyC2StrategyManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = C1002590c5W.LIZJ(pageType, "nearby_c2");
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 328));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 326));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 327));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 325));
    }
}
