package com.ss.android.ugc.aweme.im.sdk.chat;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt", f = "ConversationUtil.kt", i = {1, 2}, l = {60, 65, 84}, m = "makeSureConversation", n = {"contact", "contact"}, s = {"L$0", "L$0"})
/* loaded from: classes54.dex */
public final class ConversationUtilKt$makeSureConversation$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;

    public ConversationUtilKt$makeSureConversation$1(Continuation<? super ConversationUtilKt$makeSureConversation$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ConversationUtilKt.LIZLLL(null, this);
    }
}
