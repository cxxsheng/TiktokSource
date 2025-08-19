package com.bytedance.ies.ugc.aweme.classroom.course.video.duration;

import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLesson;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.duration.LessonDurationReportPresenter$initComponent$2$2", f = "LessonDurationReportPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class LessonDurationReportPresenter$initComponent$2$2 extends SuspendLambda implements Function2<SwitchLesson, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LessonDurationReportPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LessonDurationReportPresenter$initComponent$2$2(LessonDurationReportPresenter lessonDurationReportPresenter, Continuation<? super LessonDurationReportPresenter$initComponent$2$2> continuation) {
        super(2, continuation);
        this.this$0 = lessonDurationReportPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LessonDurationReportPresenter$initComponent$2$2 lessonDurationReportPresenter$initComponent$2$2 = new LessonDurationReportPresenter$initComponent$2$2(this.this$0, continuation);
        lessonDurationReportPresenter$initComponent$2$2.L$0 = obj;
        return lessonDurationReportPresenter$initComponent$2$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SwitchLesson switchLesson, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(switchLesson, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SwitchLesson switchLesson = (SwitchLesson) this.L$0;
            this.this$0.o = switchLesson.getNextLesson().getTrial();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
