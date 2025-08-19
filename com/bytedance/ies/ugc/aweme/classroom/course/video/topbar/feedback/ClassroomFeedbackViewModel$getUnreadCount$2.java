package com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.feedback;

import X.C0UTI;
import com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApi;
import com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApiResponse;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.feedback.ClassroomFeedbackViewModel$getUnreadCount$2", f = "ClassroomFeedbackViewModel.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class ClassroomFeedbackViewModel$getUnreadCount$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ ClassroomFeedbackViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomFeedbackViewModel$getUnreadCount$2(ClassroomFeedbackViewModel classroomFeedbackViewModel, Continuation<? super ClassroomFeedbackViewModel$getUnreadCount$2> continuation) {
        super(2, continuation);
        this.this$0 = classroomFeedbackViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ClassroomFeedbackViewModel$getUnreadCount$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            this.label = 1;
            obj = ClassroomApi.LIZIZ().getLinkChatUnreadMsgRequest(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.il1(new ALambdaS903S0100000_19((C0UTI) ((ClassroomApiResponse) obj).getData(), 58));
        return Unit.INSTANCE;
    }
}
