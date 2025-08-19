package com.bytedance.ies.ugc.aha.util.coroutines;

import X.C09FG;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aha.util.coroutines.UseCase", f = "CoroutineUseCase.kt", i = {}, l = {28}, m = "invoke", n = {}, s = {})
/* loaded from: classes45.dex */
public final class UseCase$invoke$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C09FG<Object, Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UseCase$invoke$1(C09FG<Object, Object> c09fg, Continuation<? super UseCase$invoke$1> continuation) {
        super(continuation);
        this.this$0 = c09fg;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
