package com.ss.android.ugc.aweme.search.visualsearch.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_vision_dynamic_text_empty_query_toast")
/* loaded from: classes.dex */
public final class SearchVisionDynamicTextEmptyQueryToastExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchVisionDynamicTextEmptyQueryToastExp$text$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.search.visualsearch.experiment.SearchVisionDynamicTextEmptyQueryToastExp$text$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = ABManager.getInstance().getStringValue(true, "search_vision_dynamic_text_empty_query_toast", 31744, "请输入搜索词");
            if (stringValue == null) {
                return "请输入搜索词";
            }
            return stringValue;
        }
    });
}
