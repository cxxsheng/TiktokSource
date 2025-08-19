package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list;

import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLesson;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLessonType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS957S0100000_20;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.SwitchLessonListFragmentPresenter$initComponent$3$1$6", f = "SwitchLessonListFragmentPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class SwitchLessonListFragmentPresenter$initComponent$3$1$6 extends SuspendLambda implements Function2<SwitchLesson, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ SwitchLessonListFragmentPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchLessonListFragmentPresenter$initComponent$3$1$6(SwitchLessonListFragmentPresenter switchLessonListFragmentPresenter, Continuation<? super SwitchLessonListFragmentPresenter$initComponent$3$1$6> continuation) {
        super(2, continuation);
        this.this$0 = switchLessonListFragmentPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SwitchLessonListFragmentPresenter$initComponent$3$1$6 switchLessonListFragmentPresenter$initComponent$3$1$6 = new SwitchLessonListFragmentPresenter$initComponent$3$1$6(this.this$0, continuation);
        switchLessonListFragmentPresenter$initComponent$3$1$6.L$0 = obj;
        return switchLessonListFragmentPresenter$initComponent$3$1$6;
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
            if (switchLesson.getSwitchType() == SwitchLessonType.CLICK_LESSON && switchLesson.getFromFilterCategory()) {
                SwitchLessonListFragmentPresenter switchLessonListFragmentPresenter = this.this$0;
                switchLessonListFragmentPresenter.x0(new ALambdaS957S0100000_20(switchLessonListFragmentPresenter, 9));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
