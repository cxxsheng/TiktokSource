package com.ss.android.ugc.aweme.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@ABKey("search_vision_question_tab_enable")
/* loaded from: classes9.dex */
public final class SearchVisionQuestionTabEnable {
    public static final SearchVisionQuestionTabEnable INSTANCE = new SearchVisionQuestionTabEnable();

    @Group("开启")
    public static final int LIZ = 1;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(46));

    public final boolean getEnable() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }
}
