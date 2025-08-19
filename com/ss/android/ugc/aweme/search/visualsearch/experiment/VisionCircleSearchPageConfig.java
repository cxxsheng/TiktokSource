package com.ss.android.ugc.aweme.search.visualsearch.experiment;

import X.C387301Vs;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("vision_circle_search_page_config")
/* loaded from: classes.dex */
public final class VisionCircleSearchPageConfig {

    @Group(isDefault = true, value = "默认配置")
    public static final C387301Vs LIZ = new C387301Vs(new String[0]);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((VisionCircleSearchPageConfig$value$2) new Function0<C387301Vs>() { // from class: com.ss.android.ugc.aweme.search.visualsearch.experiment.VisionCircleSearchPageConfig$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C387301Vs invoke() {
            ABManager aBManager = ABManager.getInstance();
            C387301Vs c387301Vs = VisionCircleSearchPageConfig.LIZ;
            C387301Vs c387301Vs2 = (C387301Vs) aBManager.getValueSafely(true, "vision_circle_search_page_config", 31744, C387301Vs.class, c387301Vs);
            if (c387301Vs2 == null) {
                C387301Vs c387301Vs3 = VisionCircleSearchPageConfig.LIZ;
                return c387301Vs;
            }
            return c387301Vs2;
        }
    });
}
