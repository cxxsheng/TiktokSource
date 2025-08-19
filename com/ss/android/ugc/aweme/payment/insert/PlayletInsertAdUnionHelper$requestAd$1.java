package com.ss.android.ugc.aweme.payment.insert;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.insert.PlayletInsertAdUnionHelper", f = "PlayletInsertAdUnionHelper.kt", i = {0}, l = {149}, m = "requestAd", n = {"result"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class PlayletInsertAdUnionHelper$requestAd$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PlayletInsertAdUnionHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletInsertAdUnionHelper$requestAd$1(PlayletInsertAdUnionHelper playletInsertAdUnionHelper, Continuation<? super PlayletInsertAdUnionHelper$requestAd$1> continuation) {
        super(continuation);
        this.this$0 = playletInsertAdUnionHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, this);
    }
}
