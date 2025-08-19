package com.ss.android.ugc.aweme.comment.experiment;

import X.C1053990dQQ;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("comment_stay_push_guide_config")
/* loaded from: classes18.dex */
public final class CommentSinglePushGuideExperiment {

    @Group(isDefault = true, value = "默认配置")
    public static final C1053990dQQ LIZ = new C1053990dQQ(0, 60);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(159));

    public static final C1053990dQQ LIZ() {
        return (C1053990dQQ) LIZIZ.getValue();
    }
}
