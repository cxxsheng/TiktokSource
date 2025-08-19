package com.ss.android.ugc.aweme.experiment;

import X.C1059470dZG;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("comment_add_group_config")
/* loaded from: classes18.dex */
public final class CommentAddGroupOptExp {

    @Group(isDefault = true, value = "对照组，线上逻辑")
    public static final C1059470dZG LIZ = new C1059470dZG(false, "群聊·", false, "可添加公开群");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(301));
}
