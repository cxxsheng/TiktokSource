package com.ss.android.ugc.aweme.mate.matelist.data;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo", f = "MateListDataRepo.kt", i = {0}, l = {300, 304}, m = "onMateChange", n = {"this"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class MateListDataRepo$onMateChange$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MateListDataRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListDataRepo$onMateChange$1(MateListDataRepo mateListDataRepo, Continuation<? super MateListDataRepo$onMateChange$1> continuation) {
        super(continuation);
        this.this$0 = mateListDataRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIIIZZ(null, this);
    }
}
