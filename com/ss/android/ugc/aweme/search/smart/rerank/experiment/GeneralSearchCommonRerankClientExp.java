package com.ss.android.ugc.aweme.search.smart.rerank.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("general_search_common_rerank_client")
/* loaded from: classes20.dex */
public final class GeneralSearchCommonRerankClientExp {

    @Group(isDefault = true, value = "不开启重排")
    public static final GeneralRerankAbModel LIZ = new GeneralRerankAbModel();
    public static final Lazy LIZIZ;

    public static GeneralRerankAbModel LIZ() {
        return (GeneralRerankAbModel) LIZIZ.getValue();
    }

    static {
        new GeneralRerankAbModel().setEnableGeneralSearchCommonRerank(1);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(800));
    }
}
