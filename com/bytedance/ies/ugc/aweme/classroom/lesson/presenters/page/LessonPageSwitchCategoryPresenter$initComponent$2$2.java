package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.page;

import android.animation.Animator;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OpenCategory;
import com.bytedance.ies.ugc.aweme.classroom.ui.view.CategorySwitchBanner;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.page.LessonPageSwitchCategoryPresenter$initComponent$2$2", f = "LessonPageSwitchCategoryPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LessonPageSwitchCategoryPresenter$initComponent$2$2 extends SuspendLambda implements Function2<OpenCategory, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CategorySwitchBanner $banner;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LessonPageSwitchCategoryPresenter$initComponent$2$2(CategorySwitchBanner categorySwitchBanner, Continuation<? super LessonPageSwitchCategoryPresenter$initComponent$2$2> continuation) {
        super(2, continuation);
        this.$banner = categorySwitchBanner;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LessonPageSwitchCategoryPresenter$initComponent$2$2 lessonPageSwitchCategoryPresenter$initComponent$2$2 = new LessonPageSwitchCategoryPresenter$initComponent$2$2(this.$banner, continuation);
        lessonPageSwitchCategoryPresenter$initComponent$2$2.L$0 = obj;
        return lessonPageSwitchCategoryPresenter$initComponent$2$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(OpenCategory openCategory, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(openCategory, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Animator animatorD1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean open = ((OpenCategory) this.L$0).getOpen();
            CategorySwitchBanner categorySwitchBanner = this.$banner;
            if (open != categorySwitchBanner.b && (animatorD1 = CategorySwitchBanner.D1(categorySwitchBanner)) != null) {
                animatorD1.start();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
