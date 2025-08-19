package com.bytedance.ies.ugc.aweme.classroom.mob;

import X.C843710WwY;
import X.C843770Wwe;
import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.mob.CourseCommonLogPresenter$observerCourseInfoChange$1$3", f = "CourseCommonLogPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class CourseCommonLogPresenter$observerCourseInfoChange$1$3 extends SuspendLambda implements Function3<Course, String, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;
    public final /* synthetic */ C843770Wwe this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CourseCommonLogPresenter$observerCourseInfoChange$1$3(C843770Wwe c843770Wwe, Continuation<? super CourseCommonLogPresenter$observerCourseInfoChange$1$3> continuation) {
        super(3, continuation);
        this.this$0 = c843770Wwe;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Course course, String str, Continuation<? super Unit> continuation) {
        CourseCommonLogPresenter$observerCourseInfoChange$1$3 courseCommonLogPresenter$observerCourseInfoChange$1$3 = new CourseCommonLogPresenter$observerCourseInfoChange$1$3(this.this$0, continuation);
        courseCommonLogPresenter$observerCourseInfoChange$1$3.L$0 = course;
        courseCommonLogPresenter$observerCourseInfoChange$1$3.L$1 = str;
        return courseCommonLogPresenter$observerCourseInfoChange$1$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Course course = (Course) this.L$0;
            String str = (String) this.L$1;
            C843710WwY c843710WwYO0 = this.this$0.o0();
            c843710WwYO0.getClass();
            if (course != null) {
                c843710WwYO0.b.a.LIZ(course);
            }
            if (str != null) {
                c843710WwYO0.b.a.LIZIZ("ep_user_id", str);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
