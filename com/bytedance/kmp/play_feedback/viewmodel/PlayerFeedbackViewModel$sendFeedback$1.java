package com.bytedance.kmp.play_feedback.viewmodel;

import X.C372490EcG;
import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.kmp.play_feedback.viewmodel.PlayerFeedbackViewModel", f = "PlayerFeedbackViewModel.kt", i = {0, 0, 0, 0, 0, 0}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "sendFeedback", n = {"this", "issueGroupName", "detailIssueName", "qrId", "errorVideoRange", "screenShotList"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
/* loaded from: classes54.dex */
public final class PlayerFeedbackViewModel$sendFeedback$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C372490EcG this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerFeedbackViewModel$sendFeedback$1(C372490EcG c372490EcG, Continuation<? super PlayerFeedbackViewModel$sendFeedback$1> continuation) {
        super(continuation);
        this.this$0 = c372490EcG;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, null, null, null, this);
    }
}
