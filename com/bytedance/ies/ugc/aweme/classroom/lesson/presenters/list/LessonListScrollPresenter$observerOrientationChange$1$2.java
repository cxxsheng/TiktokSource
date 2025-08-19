package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list;

import X.C845120Wyp;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomLessonListScrollViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ScrollTarget;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListScrollPresenter$observerOrientationChange$1$2", f = "LessonListScrollPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class LessonListScrollPresenter$observerOrientationChange$1$2 extends SuspendLambda implements Function2<OrientationType, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C845120Wyp this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LessonListScrollPresenter$observerOrientationChange$1$2(C845120Wyp c845120Wyp, Continuation<? super LessonListScrollPresenter$observerOrientationChange$1$2> continuation) {
        super(2, continuation);
        this.this$0 = c845120Wyp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LessonListScrollPresenter$observerOrientationChange$1$2 lessonListScrollPresenter$observerOrientationChange$1$2 = new LessonListScrollPresenter$observerOrientationChange$1$2(this.this$0, continuation);
        lessonListScrollPresenter$observerOrientationChange$1$2.L$0 = obj;
        return lessonListScrollPresenter$observerOrientationChange$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(OrientationType orientationType, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(orientationType, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LessonState currentLesson;
        String uniqueId;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!((OrientationType) this.L$0).getInFullScreen() && (currentLesson = m0().hl1().getCurrentLesson()) != null && (uniqueId = currentLesson.getUniqueId()) != null && !StringsKt__StringsKt.isBlank(uniqueId)) {
                ((ClassroomLessonListScrollViewModel) this.this$0.u.getValue()).gl1(uniqueId, this.this$0.o.getUniqueId(), ScrollTarget.CENTER);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
