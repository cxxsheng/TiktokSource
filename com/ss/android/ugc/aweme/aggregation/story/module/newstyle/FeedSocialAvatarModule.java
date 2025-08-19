package com.ss.android.ugc.aweme.aggregation.story.module.newstyle;

import X.C14L0;
import X.C195300iK;
import X.C21603919Zy;
import X.C21604219a1;
import X.C2397141Ilx;
import X.C393101Xy;
import X.C817070Vug;
import X.C929040aAt;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.FeedAvatarDecoupleFollowSettings;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.service.RelationService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public final class FeedSocialAvatarModule extends FeedBasicModeModule {
    public final C817070Vug a;
    public final C21603919Zy b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedSocialAvatarModule";
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Vug] */
    public FeedSocialAvatarModule() {
        C21603919Zy c21603919Zy;
        super(R.id.ika);
        this.a = new C21604219a1() { // from class: X.0Vug
            @Override // X.C21604219a1, com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
            public final boolean LJJJJJL(QModel qModel) {
                return C21621719cq.LJIJ(qModel);
            }
        };
        IMProxy.get().getAwemeDetailService().getClass();
        if (C393101Xy.LIZIZ) {
            c21603919Zy = new C21603919Zy(true);
        } else {
            c21603919Zy = null;
        }
        this.b = c21603919Zy;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        C21603919Zy c21603919Zy;
        QIPresenter qIPresenterLJJII;
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        if (FeedAvatarDecoupleFollowSettings.LIZ() && (qIPresenterLJJII = C2397141Ilx.LIZIZ.LJJII()) != null) {
            qGroupPresenter2.add(qIPresenterLJJII);
        }
        qGroupPresenter2.add(this.a);
        qGroupPresenter2.add(RelationService.INSTANCE.feedService().LJIILL());
        if (IMProxy.get().getExperimentService().LJJIIJZLJL() && (c21603919Zy = this.b) != null) {
            qGroupPresenter2.add(c21603919Zy);
        }
        if (C195300iK.LIZ) {
            qGroupPresenter2.add(new C929040aAt());
        }
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        RelativeLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLIZIZ = C14L0.LIZIZ(context, R.layout.__res_0x7f0d08d8, viewGroup);
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.id__res_0x7f0a3a35, viewLIZIZ);
        Float fValueOf = Float.valueOf(65.0f);
        Float fValueOf2 = Float.valueOf(73.0f);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ, fValueOf, fValueOf2, 1.0f);
        Float fValueOf3 = Float.valueOf(0.0f);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ, fValueOf3, fValueOf3, fValueOf3, fValueOf3);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ, fValueOf3, fValueOf3, fValueOf3, fValueOf3);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ);
        View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id._3z0_res_0x7f0ac275, viewLIZIZ);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ2, fValueOf, fValueOf2, 1.0f);
        if (viewLJIIZILJ2 != null) {
            viewLJIIZILJ2.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJIIZILJ2, new ACListenerS40S0100000_2(viewLIZIZ, 1409));
        }
        View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.user_avatar, viewLIZIZ);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ3, Float.valueOf(45.0f), Float.valueOf(45.0f), 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ3, Float.valueOf(10.0f), Float.valueOf(14.0f), fValueOf3, fValueOf3);
        View viewLJIIZILJ4 = UiSizeChangeExtKt.LJIIZILJ(R.id._3z6_res_0x7f0ac27b, viewLIZIZ);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ4, Float.valueOf(42.0f), Float.valueOf(42.0f), 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ4, Float.valueOf(11.5f), Float.valueOf(15.0f), fValueOf3, fValueOf3);
        View viewLJIIZILJ5 = UiSizeChangeExtKt.LJIIZILJ(R.id._3zx_res_0x7f0ac272, viewLIZIZ);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ5, Float.valueOf(48.0f), Float.valueOf(48.0f), 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ5, Float.valueOf(8.0f), Float.valueOf(12.0f), fValueOf3, fValueOf3);
        View viewLJIIZILJ6 = UiSizeChangeExtKt.LJIIZILJ(R.id.dwm, viewLIZIZ);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ6, Float.valueOf(45.0f), Float.valueOf(48.0f), 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ6, Float.valueOf(9.0f), Float.valueOf(10.0f), fValueOf3, fValueOf3);
        View viewLJIIZILJ7 = UiSizeChangeExtKt.LJIIZILJ(R.id._3zu_res_0x7f0ac26f, viewLIZIZ);
        Float fValueOf4 = Float.valueOf(45.0f);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ7, fValueOf4, fValueOf4, 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ7, Float.valueOf(10.0f), Float.valueOf(14.0f), fValueOf3, fValueOf3);
        View viewLJIIZILJ8 = UiSizeChangeExtKt.LJIIZILJ(R.id.bdo, viewLIZIZ);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ8, Float.valueOf(43.0f), Float.valueOf(38.0f), 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ8, null, Float.valueOf(-5.0f), null, null);
        View viewLJIIZILJ9 = UiSizeChangeExtKt.LJIIZILJ(R.id.bfq, viewLIZIZ);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ9, fValueOf4, fValueOf4, 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ9, null, Float.valueOf(-6.0f), null, null);
        View viewLJIIZILJ10 = UiSizeChangeExtKt.LJIIZILJ(R.id.mlt, viewLIZIZ);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ10, Float.valueOf(48.0f), Float.valueOf(35.0f), 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ10, null, Float.valueOf(-9.0f), null, null);
        View viewLJIIZILJ11 = UiSizeChangeExtKt.LJIIZILJ(R.id.mlp, viewLIZIZ);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ11, Float.valueOf(47.0f), Float.valueOf(36.0f), 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ11, Float.valueOf(-1.0f), Float.valueOf(-17.0f), null, null);
        View viewLJIIZILJ12 = UiSizeChangeExtKt.LJIIZILJ(R.id.bfn, viewLIZIZ);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ12, Float.valueOf(51.0f), Float.valueOf(62.0f), 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ12, Float.valueOf(-3.0f), Float.valueOf(-1.0f), null, null);
        View viewLJIIZILJ13 = UiSizeChangeExtKt.LJIIZILJ(R.id.mzs, viewLIZIZ);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ13, Float.valueOf(23.5f), Float.valueOf(20.6f), 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ13, fValueOf3, Float.valueOf(4.0f), Float.valueOf(8.0f), fValueOf3);
        View viewLJIIZILJ14 = UiSizeChangeExtKt.LJIIZILJ(R.id.jbw, viewLIZIZ);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ14, fValueOf, Float.valueOf(29.0f), 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ14, fValueOf3, Float.valueOf(44.0f), fValueOf3, fValueOf3);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ14);
        View viewLJIIZILJ15 = UiSizeChangeExtKt.LJIIZILJ(R.id.jbj, viewLIZIZ);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ15, Float.valueOf(18.0f), Float.valueOf(18.0f), 1.0f);
        ViewGroup.LayoutParams layoutParams2 = null;
        if (viewLJIIZILJ15 != null) {
            layoutParams2 = viewLJIIZILJ15.getLayoutParams();
        }
        if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.removeRule(14);
            layoutParams.addRule(11);
        }
        UiSizeChangeExtKt.LJ(viewLJIIZILJ15, fValueOf3, Float.valueOf(-2.0f), Float.valueOf(9.0f), fValueOf3);
        ViewGroup.LayoutParams layoutParams3 = viewLIZIZ.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams3).leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ViewGroup.LayoutParams layoutParams4 = viewLIZIZ.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams4).topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return viewLIZIZ;
    }
}
