package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftReceiverTransDataHandler", f = "DraftTransDataHandler.kt", i = {0}, l = {527, 531}, m = "handleSendEndAction", n = {"this"}, s = {"L$0"})
/* loaded from: classes24.dex */
public final class DraftReceiverTransDataHandler$handleSendEndAction$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DraftReceiverTransDataHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftReceiverTransDataHandler$handleSendEndAction$1(DraftReceiverTransDataHandler draftReceiverTransDataHandler, Continuation<? super DraftReceiverTransDataHandler$handleSendEndAction$1> continuation) {
        super(continuation);
        this.this$0 = draftReceiverTransDataHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIIZ(this);
    }
}
