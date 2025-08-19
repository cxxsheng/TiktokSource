package com.ss.android.ugc.aweme.search.visualsearch.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("question_intention_detect_whitelist")
/* loaded from: classes20.dex */
public final class QuestionIntentionDetectWhitelist {

    @Group(isDefault = true, value = "默认")
    public static final List<String> LIZ = CollectionsKt__CollectionsJVMKt.listOf("take_photo");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(907));
}
