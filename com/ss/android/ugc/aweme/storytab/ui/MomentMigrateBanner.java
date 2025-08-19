package com.ss.android.ugc.aweme.storytab.ui;

import X.C0XNL;
import X.C11B6;
import X.C1397030mLi;
import X.C1397040mLj;
import X.C19452010wl;
import X.InterfaceC1383690m0C;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.storytab.logic.banner.StoryTabMomentMigrateBannerConfig;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public final class MomentMigrateBanner extends FrameLayout implements C11B6 {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    @Override // X.C11B6
    public View getView() {
        return this;
    }

    private final View getBannerRootView() {
        return (View) this.a.getValue();
    }

    private final DuxImageView getIvGuideIcon() {
        return (DuxImageView) this.c.getValue();
    }

    private final TextView getTvBannerSubTitle() {
        return (TextView) this.e.getValue();
    }

    private final TextView getTvBannerTitle() {
        return (TextView) this.d.getValue();
    }

    private final DuxImageView getTvCloseBtnAction() {
        return (DuxImageView) this.b.getValue();
    }

    @Override // X.C11B6
    public final void onShow() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("moment_to_story_guide_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.storytab.ui.MomentMigrateBanner", "com.ss.android.ugc.aweme.storytab.ui.MomentMigrateBanner", "onShow", "()V", "0");
    }

    @Override // X.C11B6
    public void setOnCloseClick(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        DuxImageView tvCloseBtnAction = getTvCloseBtnAction();
        if (tvCloseBtnAction != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, tvCloseBtnAction, new ALambdaS913S0100000_29(block, (Function0<Unit>) 574));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto6.ui.MomentMigrateBanner", "com_ss_android_ugc_aweme_storytab_ui_MomentMigrateBanner_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentMigrateBanner(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 747));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 751));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 748));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 750));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 749));
        View.inflate(context, R.layout.__res_0x7f0d2624, this);
        DuxImageView tvCloseBtnAction = getTvCloseBtnAction();
        if (tvCloseBtnAction != null) {
            ViewExtensionsKt.expandTouchArea(tvCloseBtnAction, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        TextView tvBannerTitle = getTvBannerTitle();
        if (tvBannerTitle != null) {
            C1397040mLj c1397040mLj = StoryTabMomentMigrateBannerConfig.LIZ;
            BrandService brandService = BrandService.INSTANCE;
            String strLIZLLL = ((C1397040mLj) StoryTabMomentMigrateBannerConfig.LIZIZ.getValue()).LIZLLL();
            strLIZLLL = (strLIZLLL == null || !(StringsKt__StringsKt.isBlank(strLIZLLL) ^ true)) ? "你可以在这里找到你发布的所有{social_brand}" : strLIZLLL;
            brandService.getClass();
            tvBannerTitle.setText(brandService.getString(strLIZLLL, BrandService.LIZIZ));
        }
        TextView tvBannerSubTitle = getTvBannerSubTitle();
        if (tvBannerSubTitle != null) {
            String strLIZJ = ((C1397040mLj) StoryTabMomentMigrateBannerConfig.LIZIZ.getValue()).LIZJ();
            tvBannerSubTitle.setText((strLIZJ == null || !(true ^ StringsKt__StringsKt.isBlank(strLIZJ))) ? "已发布的内容可见范围不会发生变化" : strLIZJ);
        }
        C1397030mLi.LIZ(getIvGuideIcon());
        C19452010wl c19452010wl = C19452010wl.LIZIZ;
        InterfaceC1383690m0C interfaceC1383690m0CLIZIZ = c19452010wl.LIZIZ();
        DuxImageView ivGuideIcon = getIvGuideIcon();
        LargeFontRule largeFontRule = LargeFontRule.MAX_115;
        interfaceC1383690m0CLIZIZ.LIZLLL(ivGuideIcon, 28, 28, largeFontRule);
        c19452010wl.LIZIZ().LIZIZ(getTvBannerTitle(), 14, largeFontRule);
        c19452010wl.LIZIZ().LIZIZ(getTvBannerSubTitle(), 12, largeFontRule);
        c19452010wl.LIZIZ().LIZIZ(getTvCloseBtnAction(), 12, largeFontRule);
    }

    @Override // X.C11B6
    public final void LIZ(int i, int i2, int i3) {
        View bannerRootView = getBannerRootView();
        if (bannerRootView != null) {
            ViewExtensionFunctionsKt.setMargin(bannerRootView, 0, i2, 0, 0);
        }
    }
}
