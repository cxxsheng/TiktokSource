package com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.feedback;

import X.C373940Eeb;
import X.C843810Wwi;
import X.C845180Wyv;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS433S0000000_20;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.feedback.FeedbackPresenter$initComponent$4$2", f = "FeedbackPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class FeedbackPresenter$initComponent$4$2 extends SuspendLambda implements Function2<Course, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C845180Wyv $this_with;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ FeedbackPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackPresenter$initComponent$4$2(C845180Wyv c845180Wyv, FeedbackPresenter feedbackPresenter, Continuation<? super FeedbackPresenter$initComponent$4$2> continuation) {
        super(2, continuation);
        this.$this_with = c845180Wyv;
        this.this$0 = feedbackPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FeedbackPresenter$initComponent$4$2 feedbackPresenter$initComponent$4$2 = new FeedbackPresenter$initComponent$4$2(this.$this_with, this.this$0, continuation);
        feedbackPresenter$initComponent$4$2.L$0 = obj;
        return feedbackPresenter$initComponent$4$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Course course, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(course, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Course course = (Course) this.L$0;
            if (this.$this_with.hl1().isUserBanned()) {
                this.this$0.x0().jl1(Boxing.boxLong(course.getCourseId()));
            } else if (C843810Wwi.LIZIZ(course)) {
                ClassroomFeedbackViewModel classroomFeedbackViewModelX0 = this.this$0.x0();
                long courseId = course.getCourseId();
                classroomFeedbackViewModelX0.getClass();
                C373940Eeb.LIZ(ViewModelKt.getViewModelScope(classroomFeedbackViewModelX0), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), AFLambdaS433S0000000_20.get$arr$(1), new ClassroomFeedbackViewModel$getNormalUrl$2(classroomFeedbackViewModelX0, courseId, null), 2);
                ClassroomFeedbackViewModel classroomFeedbackViewModelX02 = this.this$0.x0();
                classroomFeedbackViewModelX02.getClass();
                C373940Eeb.LIZ(ViewModelKt.getViewModelScope(classroomFeedbackViewModelX02), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), AFLambdaS433S0000000_20.get$arr$(2), new ClassroomFeedbackViewModel$getUnreadCount$2(classroomFeedbackViewModelX02, null), 2);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
