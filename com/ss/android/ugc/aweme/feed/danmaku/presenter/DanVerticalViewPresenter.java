package com.ss.android.ugc.aweme.feed.danmaku.presenter;

import X.AbstractC2339708zQ;
import X.C095Q;
import X.C0XAI;
import X.C21620319cc;
import Y.ACListenerS3S0400000_4;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.FeedLandscapeLargeFontExp;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class DanVerticalViewPresenter extends AbstractC2339708zQ {
    public C095Q b;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        this.b = null;
        super.onUnBind();
    }

    @Override // X.AbstractC2339708zQ
    public final void T(C0XAI model) {
        View viewViewNullable;
        View viewViewNullable2;
        Intrinsics.checkNotNullParameter(model, "model");
        Aweme aweme = model.getAweme();
        if (aweme == null) {
            return;
        }
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        if (c21620319cc.LIZJ().LJIJI() != null) {
            View viewViewNullable3 = getQuery().find(R.id.fmd).viewNullable();
            if (viewViewNullable3 != null) {
                ViewGroup.LayoutParams layoutParams = viewViewNullable3.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r7.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                ViewGroup.LayoutParams layoutParams2 = viewViewNullable3.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r7.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                ViewExtensionFunctionsKt.setMargin(viewViewNullable3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r7.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r7.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r7.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r7.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                viewViewNullable3.requestLayout();
            }
        } else if (c21620319cc.LIZLLL() && FeedLandscapeLargeFontExp.LIZ()) {
            if (c21620319cc.LIZIZ() != FeedFontMode.SCALE_100 && (viewViewNullable2 = getQuery().find(R.id.fmd).viewNullable()) != null) {
                ViewGroup.LayoutParams layoutParams3 = viewViewNullable2.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 23, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                ViewGroup.LayoutParams layoutParams4 = viewViewNullable2.getLayoutParams();
                if (layoutParams4 != null) {
                    layoutParams4.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 23, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                viewViewNullable2.requestLayout();
            }
        } else if (LargeFontModeService.LIZ().isElderModeEnable() && (viewViewNullable = getQuery().find(R.id.fmd).viewNullable()) != null) {
            ViewGroup.LayoutParams layoutParams5 = viewViewNullable.getLayoutParams();
            if (layoutParams5 != null) {
                layoutParams5.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            ViewGroup.LayoutParams layoutParams6 = viewViewNullable.getLayoutParams();
            if (layoutParams6 != null) {
                layoutParams6.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            viewViewNullable.requestLayout();
        }
        View view = getView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS3S0400000_4(view, aweme, this, model, 3));
    }
}
