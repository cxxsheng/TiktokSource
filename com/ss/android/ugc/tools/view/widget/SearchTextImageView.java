package com.ss.android.ugc.tools.view.widget;

import X.C0XNL;
import X.C1827270xXe;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class SearchTextImageView extends EffectResourceStickerView {
    public StyleTextView G2;
    public StyleTextView H2;

    @Override // com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView, X.C1827820xYX
    public final int LJI() {
        return R.layout.__res_0x7f0d3722;
    }

    /* loaded from: classes31.dex */
    public static class Builder extends C1827270xXe {
        public int downloadIconRes;
        public int loadingIconRes;
        public int textSelectedColor;

        public final int getDownloadIconRes() {
            return this.downloadIconRes;
        }

        public final int getLoadingIconRes() {
            return this.loadingIconRes;
        }

        public final int getTextSelectedColor() {
            return this.textSelectedColor;
        }

        @Override // X.C1827270xXe
        public SearchTextImageView build() {
            return new SearchTextImageView(getContext(), isCircle(), getRoundRadius(), getImageWidth(), getImageHeight(), getPlaceHolderRes(), getEnableText(), getTextMarginTop(), getTextMarginBottom(), this.textSelectedColor, isTextMarquee(), getEnableBorder(), getBorderWidth(), getBorderColorRes(), getDotColorRes(), getDotWidth(), getRoundRadiusForIcon(), this.downloadIconRes, this.loadingIconRes, getEnableDotView(), isMatchImageSize());
        }

        public final void setDownloadIconRes(int i) {
            this.downloadIconRes = i;
        }

        public final void setLoadingIconRes(int i) {
            this.loadingIconRes = i;
        }

        public final void setTextSelectedColor(int i) {
            this.textSelectedColor = i;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.downloadIconRes = R.drawable.__res_0x7f080652;
            this.loadingIconRes = R.drawable.__res_0x7f080658;
            this.textSelectedColor = R.color.__res_0x7f060928;
        }
    }

    public final StyleTextView getStickerTitleText() {
        StyleTextView styleTextView = this.G2;
        if (styleTextView != null) {
            return styleTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stickerTitleText");
        return null;
    }

    public final StyleTextView getStickerUseNumberText() {
        StyleTextView styleTextView = this.H2;
        if (styleTextView != null) {
            return styleTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stickerUseNumberText");
        return null;
    }

    public final void setStickerTitleText(StyleTextView styleTextView) {
        Intrinsics.checkNotNullParameter(styleTextView, "<set-?>");
        this.G2 = styleTextView;
    }

    public final void setStickerUseNumberText(StyleTextView styleTextView) {
        Intrinsics.checkNotNullParameter(styleTextView, "<set-?>");
        this.H2 = styleTextView;
    }

    @Override // X.C1827820xYX
    public void setText(CharSequence charSequence) {
        super.setText(charSequence);
        getStickerTitleText().setText(charSequence);
    }

    @Override // com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView, X.C1827820xYX
    public final View LJII(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        StyleTextView styleTextView = new StyleTextView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(styleTextView, layoutParams);
        styleTextView.setGravity(8388611);
        return styleTextView;
    }

    @Override // com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView, X.C1827820xYX, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.w.SearchTextImageView", "com_ss_android_ugc_tools_view_widget_SearchTextImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView, X.C1827820xYX
    public final View LJFF(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3722, frameLayout, false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xga);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setStickerTitleText((StyleTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xgb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        setStickerUseNumberText((StyleTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        frameLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -2));
        return frameLayout;
    }

    @Override // X.C1827820xYX
    public final void LIZIZ(boolean z, LinearLayout rootViewLayout) {
        int i;
        Intrinsics.checkNotNullParameter(rootViewLayout, "rootViewLayout");
        if (z) {
            i = -1;
        } else {
            i = -2;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, -2);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rootViewLayout, layoutParams);
        rootViewLayout.setOrientation(1);
    }

    @Override // X.C1827820xYX
    public final void LJIIIZ(View imageViewContainer, FrameLayout imageLayoutContainer, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(imageViewContainer, "imageViewContainer");
        Intrinsics.checkNotNullParameter(imageLayoutContainer, "imageLayoutContainer");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageLayoutContainer, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(imageViewContainer.getLayoutParams());
        layoutParams2.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewContainer, layoutParams2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchTextImageView(Context context, boolean z, int i, int i2, int i3, int i4, boolean z2, int i5, int i6, int i7, boolean z3, boolean z4, int i8, int i9, int i10, int i11, int i12, int i13, int i14, boolean z5, boolean z6) {
        super(context, z, i, i2, i3, 0, 0, i4, z2, 0, 0, i5, i6, 0, 0, i7, 0, false, 0.0f, z3, z4, i8, i9, i10, i11, i12, i13, i14, z5, z6, false, false, false, false, false, false, false, false, false, 0, false, null, 0, false, false, -1073281440, 32759);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
