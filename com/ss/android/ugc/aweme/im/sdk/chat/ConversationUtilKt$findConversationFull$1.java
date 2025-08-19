package com.ss.android.ugc.aweme.im.sdk.chat;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt", f = "ConversationUtil.kt", i = {0, 0, 1, 1}, l = {MotionEventCompat.AXIS_GENERIC_10, 84}, m = "findConversationFull", n = {"conversationId", "convShortId", "conversationId", "convShortId"}, s = {"L$0", "J$0", "L$0", "J$0"})
/* loaded from: classes54.dex */
public final class ConversationUtilKt$findConversationFull$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;

    public ConversationUtilKt$findConversationFull$1(Continuation<? super ConversationUtilKt$findConversationFull$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ConversationUtilKt.LIZJ(0L, null, this);
    }
}
