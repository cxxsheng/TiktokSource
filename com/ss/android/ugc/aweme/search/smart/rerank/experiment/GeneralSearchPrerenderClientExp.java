package com.ss.android.ugc.aweme.search.smart.rerank.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("general_search_prerender_client")
/* loaded from: classes20.dex */
public final class GeneralSearchPrerenderClientExp {

    @Group(isDefault = true, value = "不开启预渲染")
    public static final GeneralPrerenderAbModel LIZ = new GeneralPrerenderAbModel();
    public static final Lazy LIZIZ;

    public static GeneralPrerenderAbModel LIZ() {
        return (GeneralPrerenderAbModel) LIZIZ.getValue();
    }

    static {
        new GeneralPrerenderAbModel().setEnableGeneralSearchPrerender(1);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(801));
    }
}
