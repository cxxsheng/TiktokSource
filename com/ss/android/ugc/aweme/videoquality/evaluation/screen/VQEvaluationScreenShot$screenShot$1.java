package com.ss.android.ugc.aweme.videoquality.evaluation.screen;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.videoquality.evaluation.screen.VQEvaluationScreenShot", f = "VQEvaluationScreenShot.kt", i = {0, 0, 0, 0, 0}, l = {107}, m = "screenShot", n = {"this", "surfaceView", "workspace", "destBitmap", "timePoint"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0"})
/* loaded from: classes24.dex */
public final class VQEvaluationScreenShot$screenShot$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ VQEvaluationScreenShot this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VQEvaluationScreenShot$screenShot$1(VQEvaluationScreenShot vQEvaluationScreenShot, Continuation<? super VQEvaluationScreenShot$screenShot$1> continuation) {
        super(continuation);
        this.this$0 = vQEvaluationScreenShot;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, 0L, this);
    }
}
