package com.ss.android.ugc.aweme.aicreation;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aicreation.IDTaskInflater", f = "IAICreationTaskInfoInflater.kt", i = {0, 0}, l = {72}, m = "inflate", n = {"this", "aiCreationQueueService"}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class IDTaskInflater$inflate$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ IDTaskInflater this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IDTaskInflater$inflate$1(IDTaskInflater iDTaskInflater, Continuation<? super IDTaskInflater$inflate$1> continuation) {
        super(continuation);
        this.this$0 = iDTaskInflater;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(this);
    }
}
