package com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.viewmodel;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.viewmodel.ECKolVideoDoubleListVM", f = "ECKolVideoDoubleListVM.kt", i = {0, 0}, l = {124}, m = "loadMoreAwemeList", n = {"this", "awemeList"}, s = {"L$0", "L$1"})
/* loaded from: classes18.dex */
public final class ECKolVideoDoubleListVM$loadMoreAwemeList$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ECKolVideoDoubleListVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECKolVideoDoubleListVM$loadMoreAwemeList$1(ECKolVideoDoubleListVM eCKolVideoDoubleListVM, Continuation<? super ECKolVideoDoubleListVM$loadMoreAwemeList$1> continuation) {
        super(continuation);
        this.this$0 = eCKolVideoDoubleListVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Yk1(this);
    }
}
