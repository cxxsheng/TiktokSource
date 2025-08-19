package com.bytedance.ies.ugc.aweme.classroom.course.video.play;

import com.bytedance.ies.ugc.aweme.classroom.course.ClassroomVideoManagerExtension;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLessonType;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.play.LessonPlayPresenter$subscribeLessonSwitchOperator$1$5", f = "LessonPlayPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class LessonPlayPresenter$subscribeLessonSwitchOperator$1$5 extends SuspendLambda implements Function5<OrientationType, SwitchLessonType, Boolean, LessonState, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ LessonPlayPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LessonPlayPresenter$subscribeLessonSwitchOperator$1$5(LessonPlayPresenter lessonPlayPresenter, Continuation<? super LessonPlayPresenter$subscribeLessonSwitchOperator$1$5> continuation) {
        super(5, continuation);
        this.this$0 = lessonPlayPresenter;
    }

    public final Object invoke(OrientationType orientationType, SwitchLessonType switchLessonType, boolean z, LessonState lessonState, Continuation<? super Unit> continuation) {
        LessonPlayPresenter$subscribeLessonSwitchOperator$1$5 lessonPlayPresenter$subscribeLessonSwitchOperator$1$5 = new LessonPlayPresenter$subscribeLessonSwitchOperator$1$5(this.this$0, continuation);
        lessonPlayPresenter$subscribeLessonSwitchOperator$1$5.L$0 = switchLessonType;
        lessonPlayPresenter$subscribeLessonSwitchOperator$1$5.Z$0 = z;
        lessonPlayPresenter$subscribeLessonSwitchOperator$1$5.L$1 = lessonState;
        return lessonPlayPresenter$subscribeLessonSwitchOperator$1$5.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Object invoke(OrientationType orientationType, SwitchLessonType switchLessonType, Boolean bool, LessonState lessonState, Continuation<? super Unit> continuation) {
        return invoke(orientationType, switchLessonType, bool.booleanValue(), lessonState, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SwitchLessonType switchLessonType = (SwitchLessonType) this.L$0;
            boolean z = this.Z$0;
            LessonState lessonState = (LessonState) this.L$1;
            ClassroomVideoManagerExtension classroomVideoManagerExtension = this.this$0.n;
            if (classroomVideoManagerExtension != null) {
                classroomVideoManagerExtension.LJ(switchLessonType, lessonState, z);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
