package com.ss.android.ugc.aweme.tools.mvtemplate.cutsame;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameController", f = "CutSameController.kt", i = {0, 0, 0, 0}, l = {193, 203}, m = "serverProcess", n = {"this", "mediaData", "onSuccess", "onFail"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes19.dex */
public final class CutSameController$serverProcess$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CutSameController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CutSameController$serverProcess$1(CutSameController cutSameController, Continuation<? super CutSameController$serverProcess$1> continuation) {
        super(continuation);
        this.this$0 = cutSameController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIIZ(null, null, null, this);
    }
}
