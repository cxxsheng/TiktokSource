package com.ss.android.ugc.aweme.search.tag.abtest;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("vision_question_tab_text")
/* loaded from: classes.dex */
public final class SearchVisionQuestionTabText {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchVisionQuestionTabText$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.search.tag.abtest.SearchVisionQuestionTabText$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "vision_question_tab_text", 31744, "答疑");
        }
    });
}
