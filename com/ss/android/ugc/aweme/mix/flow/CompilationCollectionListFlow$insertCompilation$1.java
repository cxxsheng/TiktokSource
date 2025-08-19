package com.ss.android.ugc.aweme.mix.flow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow", f = "CompilationCollectionListFlow.kt", i = {0}, l = {145, 150}, m = "insertCompilation", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class CompilationCollectionListFlow$insertCompilation$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CompilationCollectionListFlow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompilationCollectionListFlow$insertCompilation$1(CompilationCollectionListFlow compilationCollectionListFlow, Continuation<? super CompilationCollectionListFlow$insertCompilation$1> continuation) {
        super(continuation);
        this.this$0 = compilationCollectionListFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Fl1(null, this);
    }
}
