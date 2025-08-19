package com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.feedback;

import X.C01PV;
import X.C0X0N;
import com.bytedance.classroom.hostapi.foundation.IHostApp;
import com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp;
import com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApi;
import com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApiResponse;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS70S1000000_19;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.feedback.ClassroomFeedbackViewModel$getNormalUrl$2", f = "ClassroomFeedbackViewModel.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class ClassroomFeedbackViewModel$getNormalUrl$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $courseId;
    public int label;
    public final /* synthetic */ ClassroomFeedbackViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomFeedbackViewModel$getNormalUrl$2(ClassroomFeedbackViewModel classroomFeedbackViewModel, long j, Continuation<? super ClassroomFeedbackViewModel$getNormalUrl$2> continuation) {
        super(2, continuation);
        this.this$0 = classroomFeedbackViewModel;
        this.$courseId = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ClassroomFeedbackViewModel$getNormalUrl$2(this.this$0, this.$courseId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        Integer numValueOf;
        String strLIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Lazy lazy = ClassroomApi.LIZ;
            this.this$0.getClass();
            IBaseHostApp iBaseHostApp = (IBaseHostApp) C0X0N.LIZIZ(IHostApp.class);
            if (iBaseHostApp != null && (numValueOf = Integer.valueOf(iBaseHostApp.appId())) != null && numValueOf.intValue() != 1128 && numValueOf.intValue() == 2329) {
                j = 9;
            } else {
                j = 6;
            }
            Integer numBoxInt = Boxing.boxInt(1);
            Long lBoxLong = Boxing.boxLong(this.$courseId);
            this.label = 1;
            obj = ClassroomApi.LIZIZ().getLinkChatUrlRequest(j, numBoxInt, lBoxLong, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C01PV c01pv = (C01PV) ((ClassroomApiResponse) obj).getData();
        if (c01pv != null && (strLIZ = c01pv.LIZ()) != null) {
            this.this$0.il1(new ALambdaS70S1000000_19(strLIZ, 30));
        }
        return Unit.INSTANCE;
    }
}
