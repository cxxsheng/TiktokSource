package com.example.nlecomponent.component;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.example.nlecomponent.component.NLEGetFramesComponent", f = "NLEGetFramesComponent.kt", i = {0}, l = {126}, m = "execute", n = {"result"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class NLEGetFramesComponent$execute$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NLEGetFramesComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLEGetFramesComponent$execute$1(NLEGetFramesComponent nLEGetFramesComponent, Continuation<? super NLEGetFramesComponent$execute$1> continuation) {
        super(continuation);
        this.this$0 = nLEGetFramesComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
