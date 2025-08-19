package com.ss.android.ugc.aweme.commercialize.rank;

import X.C13FP;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("feed_ad_pitaya_re_rank_client_lite")
/* loaded from: classes36.dex */
public final class AdPitayaRerankAbLite {

    @Group(english = "Enable Pitaya Ad Rank Strategy", value = "开启")
    public static final C13FP LIZ = new C13FP(30, 30, true, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(232));

    @JvmStatic
    public static final C13FP LIZ() {
        return (C13FP) LIZIZ.getValue();
    }
}
