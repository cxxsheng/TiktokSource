package com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.page;

import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonCategoryState;
import com.bytedance.ies.ugc.aweme.classroom.ui.view.CategorySwitchBanner;
import com.ss.android.ugc.aweme.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.page.LessonPageSwitchCategoryPresenter$initComponent$1$1$2", f = "LessonPageSwitchCategoryPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LessonPageSwitchCategoryPresenter$initComponent$1$1$2 extends SuspendLambda implements Function2<LessonCategoryState, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CategorySwitchBanner $banner;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LessonPageSwitchCategoryPresenter$initComponent$1$1$2(CategorySwitchBanner categorySwitchBanner, Continuation<? super LessonPageSwitchCategoryPresenter$initComponent$1$1$2> continuation) {
        super(2, continuation);
        this.$banner = categorySwitchBanner;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LessonPageSwitchCategoryPresenter$initComponent$1$1$2 lessonPageSwitchCategoryPresenter$initComponent$1$1$2 = new LessonPageSwitchCategoryPresenter$initComponent$1$1$2(this.$banner, continuation);
        lessonPageSwitchCategoryPresenter$initComponent$1$1$2.L$0 = obj;
        return lessonPageSwitchCategoryPresenter$initComponent$1$1$2;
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
            LessonCategoryState lessonCategoryState = (LessonCategoryState) this.L$0;
            CategorySwitchBanner categorySwitchBanner = this.$banner;
            String category = lessonCategoryState.getTitle();
            categorySwitchBanner.getClass();
            Intrinsics.checkNotNullParameter(category, "category");
            if (!Intrinsics.areEqual(category, categorySwitchBanner.a)) {
                categorySwitchBanner.a = category;
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(categorySwitchBanner, R.id.oqs);
                if (textView != null) {
                    textView.setText(category);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
