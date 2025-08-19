package com.ss.android.ugc.aweme.hotspot.ab;

import X.C960080ayx;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("hot_spot_yellow_bar_prefetch_search")
/* loaded from: classes17.dex */
public final class HotSpotPrefetchSearchAB {

    @Group(isDefault = true, value = "点击预加载，线上对照")
    public static final C960080ayx LIZ = new C960080ayx(1, 0);
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    public static C960080ayx LIZ() {
        return (C960080ayx) LIZIZ.getValue();
    }

    static {
        new C960080ayx(2, 0L);
        new C960080ayx(4, 0L);
        new C960080ayx(4, PageSessionHandleDelay.DEFAULT);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(637));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(636));
    }
}
