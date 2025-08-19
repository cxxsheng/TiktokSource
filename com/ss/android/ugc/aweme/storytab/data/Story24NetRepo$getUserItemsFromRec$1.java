package com.ss.android.ugc.aweme.storytab.data;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.storytab.data.Story24NetRepo", f = "Story24Api.kt", i = {}, l = {112}, m = "getUserItemsFromRec-gIAlu-s", n = {}, s = {})
/* loaded from: classes17.dex */
public final class Story24NetRepo$getUserItemsFromRec$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ Story24NetRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Story24NetRepo$getUserItemsFromRec$1(Story24NetRepo story24NetRepo, Continuation<? super Story24NetRepo$getUserItemsFromRec$1> continuation) {
        super(continuation);
        this.this$0 = story24NetRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLIZJ = this.this$0.LIZJ(null, this);
        return objLIZJ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLIZJ : Result.m1865boximpl(objLIZJ);
    }
}
