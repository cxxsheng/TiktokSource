package com.ss.android.ugc.aweme.comment.util;

import X.C780950UdW;
import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.keva.Keva;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

/* loaded from: classes40.dex */
public final class CommentRelatedArticleUtils implements WeakHandler.IHandler {
    public static final CommentRelatedArticleUtils a = new CommentRelatedArticleUtils();
    public static final Lazy b;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    static {
        Keva.getRepo("diversion_hint_status");
        C780950UdW.LIZ();
        TimeUnit.SECONDS.toMillis(20L);
        b = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(295));
    }
}
