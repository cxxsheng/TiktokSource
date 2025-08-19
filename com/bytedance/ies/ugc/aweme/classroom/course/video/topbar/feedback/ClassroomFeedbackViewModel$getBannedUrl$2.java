package com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.feedback;

import X.C01PV;
import androidx.core.view.MotionEventCompat;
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

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.feedback.ClassroomFeedbackViewModel$getBannedUrl$2", f = "ClassroomFeedbackViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_15}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class ClassroomFeedbackViewModel$getBannedUrl$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Long $courseId;
    public int label;
    public final /* synthetic */ ClassroomFeedbackViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomFeedbackViewModel$getBannedUrl$2(Long l, ClassroomFeedbackViewModel classroomFeedbackViewModel, Continuation<? super ClassroomFeedbackViewModel$getBannedUrl$2> continuation) {
        super(2, continuation);
        this.$courseId = l;
        this.this$0 = classroomFeedbackViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ClassroomFeedbackViewModel$getBannedUrl$2(this.$courseId, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            Integer numBoxInt = Boxing.boxInt(1);
            Long l = this.$courseId;
            this.label = 1;
            obj = ClassroomApi.LIZIZ().getLinkChatUrlRequest(10L, numBoxInt, l, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C01PV c01pv = (C01PV) ((ClassroomApiResponse) obj).getData();
        if (c01pv != null && (strLIZ = c01pv.LIZ()) != null) {
            this.this$0.il1(new ALambdaS70S1000000_19(strLIZ, 29));
        }
        return Unit.INSTANCE;
    }
}
