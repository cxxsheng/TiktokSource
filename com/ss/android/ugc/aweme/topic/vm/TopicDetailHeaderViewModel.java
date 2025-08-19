package com.ss.android.ugc.aweme.topic.vm;

import com.ss.android.ugc.aweme.topic.base.BaseTopicViewModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class TopicDetailHeaderViewModel extends BaseTopicViewModel {
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(593));

    public final void bl1(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        al1(new TopicDetailHeaderViewModel$loadHeaderContainer$1(this, params, null));
    }
}
