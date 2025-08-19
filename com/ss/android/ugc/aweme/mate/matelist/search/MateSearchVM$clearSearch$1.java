package com.ss.android.ugc.aweme.mate.matelist.search;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.search.MateSearchVM", f = "MateSearchVM.kt", i = {0}, l = {111, 112}, m = "clearSearch", n = {"this"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class MateSearchVM$clearSearch$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MateSearchVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateSearchVM$clearSearch$1(MateSearchVM mateSearchVM, Continuation<? super MateSearchVM$clearSearch$1> continuation) {
        super(continuation);
        this.this$0 = mateSearchVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.bl1(this);
    }
}
