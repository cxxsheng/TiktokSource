package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.page;

import X.C829390WYs;
import X.InterfaceC844280WxT;
import com.bytedance.ies.ugc.aweme.classroom.ui.view.CategorySwitchBanner;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.page.LessonPageSwitchCategoryPresenter$initComponent$1$1$4", f = "LessonPageSwitchCategoryPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LessonPageSwitchCategoryPresenter$initComponent$1$1$4 extends SuspendLambda implements Function2<List<? extends InterfaceC844280WxT>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CategorySwitchBanner $banner;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LessonPageSwitchCategoryPresenter$initComponent$1$1$4(CategorySwitchBanner categorySwitchBanner, Continuation<? super LessonPageSwitchCategoryPresenter$initComponent$1$1$4> continuation) {
        super(2, continuation);
        this.$banner = categorySwitchBanner;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LessonPageSwitchCategoryPresenter$initComponent$1$1$4 lessonPageSwitchCategoryPresenter$initComponent$1$1$4 = new LessonPageSwitchCategoryPresenter$initComponent$1$1$4(this.$banner, continuation);
        lessonPageSwitchCategoryPresenter$initComponent$1$1$4.L$0 = obj;
        return lessonPageSwitchCategoryPresenter$initComponent$1$1$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(List<? extends InterfaceC844280WxT> list, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C829390WYs.LIZIZ(this.$banner, !((List) this.L$0).isEmpty());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
