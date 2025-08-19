package com.ss.android.ugc.aweme.rank.api.ab;

import X.C20024013Gh;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("hts_inner_feed_ad_pitaya_re_rank_client")
/* loaded from: classes36.dex */
public final class HotsoonVideoInnerFeedReRankAb {

    @Group(english = "Disable Pitaya Ad Rank Strategy", isDefault = true, value = "关闭")
    public static final C20024013Gh LIZ = C20024013Gh.LJI;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(802));

    @JvmStatic
    public static final C20024013Gh LIZ() {
        return (C20024013Gh) LIZIZ.getValue();
    }
}
