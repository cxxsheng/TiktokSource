package com.ss.android.ugc.aweme.openplatform.commonability.handler.ability;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.commonability.handler.ability.JumpVideoSelectionHandler", f = "JumpVideoSelectionHandler.kt", i = {0}, l = {30}, m = "doAction", n = {"this"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class JumpVideoSelectionHandler$doAction$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ JumpVideoSelectionHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JumpVideoSelectionHandler$doAction$1(JumpVideoSelectionHandler jumpVideoSelectionHandler, Continuation<? super JumpVideoSelectionHandler$doAction$1> continuation) {
        super(continuation);
        this.this$0 = jumpVideoSelectionHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(this);
    }
}
