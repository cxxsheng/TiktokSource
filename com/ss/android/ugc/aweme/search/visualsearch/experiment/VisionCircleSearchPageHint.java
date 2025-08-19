package com.ss.android.ugc.aweme.search.visualsearch.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("vision_circle_search_page_search_bar_hint")
/* loaded from: classes.dex */
public final class VisionCircleSearchPageHint {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((VisionCircleSearchPageHint$hint$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.search.visualsearch.experiment.VisionCircleSearchPageHint$hint$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = ABManager.getInstance().getStringValue(true, "vision_circle_search_page_search_bar_hint", 31744, "输入图片描述或问题");
            if (stringValue == null) {
                Lazy lazy = VisionCircleSearchPageHint.LIZ;
                return "输入图片描述或问题";
            }
            return stringValue;
        }
    });
}
