package com.bytedance.ies.ugc.aweme.classroom.lesson;

import com.bytedance.ies.ugc.aweme.classroom.model.LessonCategoryState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.InitRequestPresenter$observerCurrentCategoryChange$2$2", f = "InitRequestPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class InitRequestPresenter$observerCurrentCategoryChange$2$2 extends SuspendLambda implements Function2<LessonCategoryState, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ InitRequestPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitRequestPresenter$observerCurrentCategoryChange$2$2(InitRequestPresenter initRequestPresenter, Continuation<? super InitRequestPresenter$observerCurrentCategoryChange$2$2> continuation) {
        super(2, continuation);
        this.this$0 = initRequestPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InitRequestPresenter$observerCurrentCategoryChange$2$2 initRequestPresenter$observerCurrentCategoryChange$2$2 = new InitRequestPresenter$observerCurrentCategoryChange$2$2(this.this$0, continuation);
        initRequestPresenter$observerCurrentCategoryChange$2$2.L$0 = obj;
        return initRequestPresenter$observerCurrentCategoryChange$2$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(LessonCategoryState lessonCategoryState, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(lessonCategoryState, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.B0((LessonCategoryState) this.L$0);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
