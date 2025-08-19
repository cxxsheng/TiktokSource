package com.ss.android.ugc.aweme.rank.api.search.ab;

import X.C13FC;
import X.C13FO;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("search_feed_ad_pitaya_re_rank_client")
/* loaded from: classes36.dex */
public final class AdSearchPitayaReRankClientAB {

    @Group(english = "Disable Pitaya Ad Rank Strategy", isDefault = true, value = "关闭")
    public static final C13FC LIZ = C13FC.LJIILIIL;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(805));

    @JvmStatic
    public static final C13FC LIZ() {
        return (C13FC) LIZIZ.getValue();
    }

    @JvmStatic
    public static final C13FO LIZIZ() {
        C13FO c13foLIZ = ((C13FC) LIZIZ.getValue()).LIZ();
        if (c13foLIZ == null) {
            return C13FO.LJII;
        }
        return c13foLIZ;
    }
}
