package com.bytedance.ies.ugc.aweme.classroom.mob;

import X.AbstractC374180Eez;
import X.C842180Wu5;
import X.C843710WwY;
import X.C843770Wwe;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.mob.CourseCommonLogPresenter$observerLessonSwitch$1$2", f = "CourseCommonLogPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class CourseCommonLogPresenter$observerLessonSwitch$1$2 extends SuspendLambda implements Function2<LessonState, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C843770Wwe this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CourseCommonLogPresenter$observerLessonSwitch$1$2(C843770Wwe c843770Wwe, Continuation<? super CourseCommonLogPresenter$observerLessonSwitch$1$2> continuation) {
        super(2, continuation);
        this.this$0 = c843770Wwe;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CourseCommonLogPresenter$observerLessonSwitch$1$2 courseCommonLogPresenter$observerLessonSwitch$1$2 = new CourseCommonLogPresenter$observerLessonSwitch$1$2(this.this$0, continuation);
        courseCommonLogPresenter$observerLessonSwitch$1$2.L$0 = obj;
        return courseCommonLogPresenter$observerLessonSwitch$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(LessonState lessonState, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(lessonState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C843710WwY.bl1(this.this$0.o0(), null, (LessonState) this.L$0, null, null, 59);
            C843770Wwe c843770Wwe = this.this$0;
            c843770Wwe.f2413m = true;
            if (c843770Wwe.n) {
                c843770Wwe.w0(null, null);
                if (C842180Wu5.LJ(this.this$0)) {
                    ((AbstractC374180Eez) this.this$0.p.getValue()).el1(AFLambdaS318S0000000_20.get$arr$(66));
                }
            }
            this.this$0.n = false;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
