package com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel", f = "DoubleFeedViewModel.kt", i = {0, 0}, l = {178}, m = "awemeListLoadMore", n = {"this", "awemeList"}, s = {"L$0", "L$1"})
/* loaded from: classes42.dex */
public final class DoubleFeedViewModel$awemeListLoadMore$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DoubleFeedViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleFeedViewModel$awemeListLoadMore$1(DoubleFeedViewModel doubleFeedViewModel, Continuation<? super DoubleFeedViewModel$awemeListLoadMore$1> continuation) {
        super(continuation);
        this.this$0 = doubleFeedViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Yk1(this);
    }
}
