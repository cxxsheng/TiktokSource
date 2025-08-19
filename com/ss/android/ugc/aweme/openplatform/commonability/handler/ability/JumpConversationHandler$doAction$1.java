package com.ss.android.ugc.aweme.openplatform.commonability.handler.ability;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.commonability.handler.ability.JumpConversationHandler", f = "JumpConversationHandler.kt", i = {0}, l = {30}, m = "doAction", n = {"this"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class JumpConversationHandler$doAction$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ JumpConversationHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JumpConversationHandler$doAction$1(JumpConversationHandler jumpConversationHandler, Continuation<? super JumpConversationHandler$doAction$1> continuation) {
        super(continuation);
        this.this$0 = jumpConversationHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(this);
    }
}
