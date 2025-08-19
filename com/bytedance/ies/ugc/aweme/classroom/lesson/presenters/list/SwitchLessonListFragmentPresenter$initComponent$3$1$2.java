package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list;

import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.FilterCategory;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS596S0200000_20;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.SwitchLessonListFragmentPresenter$initComponent$3$1$2", f = "SwitchLessonListFragmentPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class SwitchLessonListFragmentPresenter$initComponent$3$1$2 extends SuspendLambda implements Function2<FilterCategory, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ SwitchLessonListFragmentPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchLessonListFragmentPresenter$initComponent$3$1$2(SwitchLessonListFragmentPresenter switchLessonListFragmentPresenter, Continuation<? super SwitchLessonListFragmentPresenter$initComponent$3$1$2> continuation) {
        super(2, continuation);
        this.this$0 = switchLessonListFragmentPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SwitchLessonListFragmentPresenter$initComponent$3$1$2 switchLessonListFragmentPresenter$initComponent$3$1$2 = new SwitchLessonListFragmentPresenter$initComponent$3$1$2(this.this$0, continuation);
        switchLessonListFragmentPresenter$initComponent$3$1$2.L$0 = obj;
        return switchLessonListFragmentPresenter$initComponent$3$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FilterCategory filterCategory, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(filterCategory, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            FilterCategory filterCategory = (FilterCategory) this.L$0;
            SwitchLessonListFragmentPresenter switchLessonListFragmentPresenter = this.this$0;
            if (!switchLessonListFragmentPresenter.p.getInFullScreen() && switchLessonListFragmentPresenter.o != LessonListSourceType.ONLY_LESSON) {
                this.this$0.i0().il1(this.this$0.p, true);
            }
            SwitchLessonListFragmentPresenter switchLessonListFragmentPresenter2 = this.this$0;
            switchLessonListFragmentPresenter2.x0(new ALambdaS596S0200000_20(switchLessonListFragmentPresenter2, filterCategory, 1));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
