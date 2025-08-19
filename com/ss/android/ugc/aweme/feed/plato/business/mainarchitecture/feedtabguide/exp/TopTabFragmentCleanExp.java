package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.exp;

import X.C966240b8t;
import X.C966250b8u;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("hp_top_tab_fragment_destroy")
/* loaded from: classes17.dex */
public final class TopTabFragmentCleanExp {

    @Group(isDefault = true, value = "线上对照不开启")
    public static final C966250b8u LIZ = new C966250b8u(0, null, null, null, null, null, null);
    public static final Lazy LIZIZ;

    public static C966250b8u LIZ() {
        return (C966250b8u) LIZIZ.getValue();
    }

    static {
        Integer.valueOf(-1);
        new C966250b8u(1, null, null, new C966240b8t(2, 0, 0, null), null, null, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_hot_container"}));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(538));
    }
}
