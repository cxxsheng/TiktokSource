package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_ab_preload_delay")
/* loaded from: classes.dex */
public final class SearchAbPreloadExp {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy((SearchAbPreloadExp$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.search.abtest.experiment.SearchAbPreloadExp$value$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_ab_preload_delay", 31744, -1));
            }
        });
        LIZ = lazy;
        if (((Number) lazy.getValue()).intValue() >= 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
    }
}
