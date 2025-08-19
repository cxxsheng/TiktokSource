package com.ss.android.ugc.aweme.feed.detail_page_panel.pause.ab;

import X.C857360XdT;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@ABKey("feed_pause_show_relate_config")
/* loaded from: classes14.dex */
public final class DetailPagePauseConfig {

    @Group(isDefault = true, value = "默认")
    public static final C857360XdT LIZ = new C857360XdT(0, 0, "看更多相关推荐", 1, "上拉看更多相关推荐", null, CollectionsKt__CollectionsKt.arrayListOf(0, 4, 55), 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(374));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(371));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(372));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(373));

    public static boolean LIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static boolean LIZIZ() {
        return ((Boolean) LJ.getValue()).booleanValue();
    }

    public static C857360XdT LIZJ() {
        return (C857360XdT) LIZIZ.getValue();
    }
}
