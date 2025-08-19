package com.ss.android.ugc.aweme.comment.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("comment_reply_touch_preload_config")
/* loaded from: classes18.dex */
public final class CommentReplyTouchPreloadExp {

    @Group(isDefault = true, value = "线上")
    public static final CommentReplyEarlyRequestConfig LIZ = new CommentReplyEarlyRequestConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(151));
}
