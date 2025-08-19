package com.ss.android.ugc.aweme.search.ai.specificbiz.abtest;

import X.C1212010hXI;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.text.StringsKt__StringsKt;

@ABKey("jato_search_ai_config")
/* loaded from: classes20.dex */
public final class JatoSearchAIExperimentConfig {
    public static final C1212010hXI LIZ;
    public static final List<String> LIZIZ;
    public static final Lazy LIZJ;

    static {
        C1212010hXI c1212010hXI = new C1212010hXI();
        C1212010hXI c1212010hXI2 = (C1212010hXI) ABManager.getInstance().getValueSafely(true, "jato_search_ai_config", 31744, C1212010hXI.class, c1212010hXI);
        if (c1212010hXI2 != null) {
            c1212010hXI = c1212010hXI2;
        }
        LIZ = c1212010hXI;
        LIZIZ = StringsKt__StringsKt.split$default((CharSequence) c1212010hXI.LIZIZ(), new String[]{"&"}, false, 0, 6, (Object) null);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(613));
    }
}
