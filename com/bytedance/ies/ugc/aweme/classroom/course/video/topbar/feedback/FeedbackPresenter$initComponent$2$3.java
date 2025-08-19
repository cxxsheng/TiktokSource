package com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.feedback;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.feedback.FeedbackPresenter$initComponent$2$3", f = "FeedbackPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FeedbackPresenter$initComponent$2$3 extends SuspendLambda implements Function3<Boolean, Boolean, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ FeedbackPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackPresenter$initComponent$2$3(FeedbackPresenter feedbackPresenter, Continuation<? super FeedbackPresenter$initComponent$2$3> continuation) {
        super(3, continuation);
        this.this$0 = feedbackPresenter;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Boolean bool2, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), bool2.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, boolean z2, Continuation<? super Unit> continuation) {
        return new FeedbackPresenter$initComponent$2$3(this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.v0();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
