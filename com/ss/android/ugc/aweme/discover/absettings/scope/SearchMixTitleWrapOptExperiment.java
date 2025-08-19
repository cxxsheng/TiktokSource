package com.ss.android.ugc.aweme.discover.absettings.scope;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

@ABKey("general_search_title_wrap_optimized_ab")
/* loaded from: classes4.dex */
public final class SearchMixTitleWrapOptExperiment {

    @Group(isDefault = true, value = "线上")
    public static final SearchMixTitleWrapOptConfig LIZ = new SearchMixTitleWrapOptConfig(0, 0);
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;

    static {
        boolean z;
        boolean z2 = false;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(397));
        LIZIZ = lazy;
        if (((SearchMixTitleWrapOptConfig) lazy.getValue()).isFormattingOptimized() == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZJ = z;
        if (((SearchMixTitleWrapOptConfig) lazy.getValue()).isTruncationOptimized() == 1) {
            z2 = true;
        }
        LIZLLL = z2;
    }
}
