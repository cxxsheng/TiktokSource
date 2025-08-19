package com.ss.android.ugc.aweme.search.smart.rerank.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_second_page_preload_client_exp")
/* loaded from: classes20.dex */
public final class SearchSecondPagePreloadClientExp {

    @Group(isDefault = true, value = "不开启端智能二级页预加载")
    public static final SearchSecondPagePreloadModel LIZ = new SearchSecondPagePreloadModel();
    public static final Lazy LIZIZ;

    static {
        new SearchSecondPagePreloadModel().setEnable(1);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(803));
    }
}
