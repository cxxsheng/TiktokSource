package com.bytedance.ies.ugc.aweme.classroom.course.video.bottombar;

import X.C843360Wvz;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLesson;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.bottombar.FullscreenButtonPresenter$updateBtnIconOnLessonSwitch$2$2", f = "FullscreenButtonPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FullscreenButtonPresenter$updateBtnIconOnLessonSwitch$2$2 extends SuspendLambda implements Function2<SwitchLesson, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C843360Wvz this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullscreenButtonPresenter$updateBtnIconOnLessonSwitch$2$2(C843360Wvz c843360Wvz, Continuation<? super FullscreenButtonPresenter$updateBtnIconOnLessonSwitch$2$2> continuation) {
        super(2, continuation);
        this.this$0 = c843360Wvz;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FullscreenButtonPresenter$updateBtnIconOnLessonSwitch$2$2 fullscreenButtonPresenter$updateBtnIconOnLessonSwitch$2$2 = new FullscreenButtonPresenter$updateBtnIconOnLessonSwitch$2$2(this.this$0, continuation);
        fullscreenButtonPresenter$updateBtnIconOnLessonSwitch$2$2.L$0 = obj;
        return fullscreenButtonPresenter$updateBtnIconOnLessonSwitch$2$2;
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
            this.this$0.v0(((SwitchLesson) this.L$0).getNextLesson());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
