package com.ss.android.ugc.aweme.expr;

import X.C14EB;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.tablandback.BackComponentConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("hp_feed_tab_guide_config")
/* loaded from: classes36.dex */
public final class FeedTabGuideExperImpl {

    @Group(isDefault = true, value = "线上对照无组件")
    public static final C14EB LIZ = new C14EB(0, 0, null, null);
    public static final Lazy LIZIZ;

    static {
        C14EB c14eb = new C14EB(0, 0, null, null);
        c14eb.LJFF(1);
        c14eb.LJI(2);
        c14eb.LJ(new BackComponentConfig(5, 120, CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap()));
        c14eb.LJII(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "general_search"}));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(334));
    }
}
