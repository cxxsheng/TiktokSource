package com.bytedance.ies.ugc.aweme.classroom.course.video.topbar;

import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLesson;
import com.ss.android.ugc.aweme.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.TitlePresenter$observerLessonChange$1$2", f = "TitlePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class TitlePresenter$observerLessonChange$1$2 extends SuspendLambda implements Function2<SwitchLesson, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ TitlePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitlePresenter$observerLessonChange$1$2(TitlePresenter titlePresenter, Continuation<? super TitlePresenter$observerLessonChange$1$2> continuation) {
        super(2, continuation);
        this.this$0 = titlePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TitlePresenter$observerLessonChange$1$2 titlePresenter$observerLessonChange$1$2 = new TitlePresenter$observerLessonChange$1$2(this.this$0, continuation);
        titlePresenter$observerLessonChange$1$2.L$0 = obj;
        return titlePresenter$observerLessonChange$1$2;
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
            this.this$0.getQuery().find(R.id.oqy).text(switchLesson.getNextLesson().getTitle());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
