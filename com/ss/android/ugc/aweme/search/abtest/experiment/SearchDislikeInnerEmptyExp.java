package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_dislike_inner_empty_")
/* loaded from: classes15.dex */
public final class SearchDislikeInnerEmptyExp {
    public static final SearchDislikeInnerEmptyExp INSTANCE = new SearchDislikeInnerEmptyExp();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(419));

    public final boolean get() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
