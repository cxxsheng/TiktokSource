package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.exp;

import X.C037F;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("hp_fragment_recycle_pitaya")
/* loaded from: classes12.dex */
public final class HomepageFragmentRecyclePitayaExp {

    @Group(isDefault = true, value = "线上对照不开启")
    public static final C037F LIZ = new C037F(Boolean.FALSE, null);
    public static final Lazy LIZIZ;

    public static C037F LIZ() {
        return (C037F) LIZIZ.getValue();
    }

    static {
        new C037F(Boolean.TRUE, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_hot_container", "homepage_square", "homepage_home"}));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(491));
    }
}
