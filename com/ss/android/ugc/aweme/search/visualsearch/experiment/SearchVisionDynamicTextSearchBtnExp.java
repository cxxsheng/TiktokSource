package com.ss.android.ugc.aweme.search.visualsearch.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_vision_dynamic_text_search_btn")
/* loaded from: classes.dex */
public final class SearchVisionDynamicTextSearchBtnExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchVisionDynamicTextSearchBtnExp$text$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.search.visualsearch.experiment.SearchVisionDynamicTextSearchBtnExp$text$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = ABManager.getInstance().getStringValue(true, "search_vision_dynamic_text_search_btn", 31744, "追加问题");
            if (stringValue == null) {
                return "追加问题";
            }
            return stringValue;
        }
    });
}
