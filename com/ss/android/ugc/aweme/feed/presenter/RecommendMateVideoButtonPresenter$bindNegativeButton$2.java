package com.ss.android.ugc.aweme.feed.presenter;

import X.AnonymousClass1164;
import X.C19315810an;
import X.C19358110hc;
import X.C19420210rd;
import X.C19423010s5;
import X.C19423110s6;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.recommend.reduce.ReduceRecommendDialog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final /* synthetic */ class RecommendMateVideoButtonPresenter$bindNegativeButton$2 extends FunctionReferenceImpl implements Function2<C19358110hc, Function1<? super C19358110hc, ? extends Unit>, Unit> {
    public RecommendMateVideoButtonPresenter$bindNegativeButton$2(Object obj) {
        super(2, obj, C19420210rd.class, "onNegativeActionButtonTrigger", "onNegativeActionButtonTrigger(Lcom/ss/android/ugc/aweme/userview/dislike/RecommendMateNegativeData;Lkotlin/jvm/functions/Function1;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(C19358110hc c19358110hc, Function1<? super C19358110hc, ? extends Unit> function1) {
        invoke2(c19358110hc, (Function1<? super C19358110hc, Unit>) function1);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C19358110hc p0, Function1<? super C19358110hc, Unit> p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        FeedKtAsyncPresenter feedKtAsyncPresenter = (FeedKtAsyncPresenter) this.receiver;
        feedKtAsyncPresenter.getClass();
        if (C19315810an.LIZIZ(p0.LIZ)) {
            p1.invoke(p0);
            return;
        }
        int i = C19423010s5.LIZLLL;
        C19423110s6.LIZ().LIZIZ();
        C19423110s6.LIZ().LJFF();
        if (!AnonymousClass1164.LIZIZ.LJIIJJI().LJIIIIZZ().isRecUserNewSetting()) {
            C19423010s5 c19423010s5LIZ = C19423110s6.LIZ();
            Intrinsics.areEqual(feedKtAsyncPresenter.h, "homepage_hot");
            if (c19423010s5LIZ.LIZ() && (ActivityStack.getTopActivity() instanceof IMainActivity)) {
                Activity topActivity = ActivityStack.getTopActivity();
                Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
                ReduceRecommendDialog reduceRecommendDialog = new ReduceRecommendDialog(topActivity, Intrinsics.areEqual(feedKtAsyncPresenter.h, "homepage_hot"), 0);
                reduceRecommendDialog.setCallBack(new ALambdaS563S0200000_38((Function1) p1, (Function1<? super C19358110hc, Unit>) p0, (C19358110hc) 44));
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(reduceRecommendDialog);
                return;
            }
        }
        p1.invoke(p0);
    }
}
