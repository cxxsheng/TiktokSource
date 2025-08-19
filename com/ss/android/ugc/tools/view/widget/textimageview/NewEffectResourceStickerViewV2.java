package com.ss.android.ugc.tools.view.widget.textimageview;

import X.C0XNL;
import X.C1827270xXe;
import android.content.Context;
import android.graphics.Outline;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.MarqueeTextViewV2;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class NewEffectResourceStickerViewV2 extends EffectResourceStickerView {
    @Override // com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView, X.C1827820xYX
    public final int LJI() {
        return R.layout.__res_0x7f0d3721;
    }

    public static class Builder extends C1827270xXe {
        public int downloadIconRes;
        public boolean enhancedLoadingEnabled;
        public int loadingIconRes;
        public int marginLeft;
        public int marginTop;
        public boolean shouldShowDownloadImg;
        public boolean simpleLayoutMode;
        public int textSelectedColor;
        public boolean useCenterLoadingImg;

        public final int getDownloadIconRes() {
            return this.downloadIconRes;
        }

        public final boolean getEnhancedLoadingEnabled() {
            return this.enhancedLoadingEnabled;
        }

        public final int getLoadingIconRes() {
            return this.loadingIconRes;
        }

        public final int getMarginLeft() {
            return this.marginLeft;
        }

        public final int getMarginTop() {
            return this.marginTop;
        }

        public final boolean getShouldShowDownloadImg() {
            return this.shouldShowDownloadImg;
        }

        public final boolean getSimpleLayoutMode() {
            return this.simpleLayoutMode;
        }

        public final int getTextSelectedColor() {
            return this.textSelectedColor;
        }

        public final boolean getUseCenterLoadingImg() {
            return this.useCenterLoadingImg;
        }

        @Override // X.C1827270xXe
        public NewEffectResourceStickerViewV2 build() {
            return new NewEffectResourceStickerViewV2(getContext(), isCircle(), getRoundRadius(), getImageWidth(), getImageHeight(), getContainerWidth(), getContainerHeight(), getPlaceHolderRes(), getEnableText(), this.marginTop, this.marginLeft, getTextMarginTop(), getTextMarginBottom(), getTextMarginLeft(), getTextMarginRight(), this.textSelectedColor, isTextMarquee(), getEnableBorder(), getBorderWidth(), getBorderColorRes(), getDotColorRes(), getDotWidth(), getRoundRadiusForIcon(), this.downloadIconRes, this.loadingIconRes, getEnableDotView(), isMatchImageSize(), isUseNewTextEllipse(), this.simpleLayoutMode, getEnableNewStickerPanel(), getEnableExpandBorder(), isMultiStickerItem(), this.enhancedLoadingEnabled);
        }

        public final void setDownloadIconRes(int i) {
            this.downloadIconRes = i;
        }

        public final void setEnhancedLoadingEnabled(boolean z) {
            this.enhancedLoadingEnabled = z;
        }

        public final void setLoadingIconRes(int i) {
            this.loadingIconRes = i;
        }

        public final void setMarginLeft(int i) {
            this.marginLeft = i;
        }

        public final void setMarginTop(int i) {
            this.marginTop = i;
        }

        public final void setShouldShowDownloadImg(boolean z) {
            this.shouldShowDownloadImg = z;
        }

        public final void setSimpleLayoutMode(boolean z) {
            this.simpleLayoutMode = z;
        }

        public final void setTextSelectedColor(int i) {
            this.textSelectedColor = i;
        }

        public final void setUseCenterLoadingImg(boolean z) {
            this.useCenterLoadingImg = z;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.marginTop = 12;
            this.marginLeft = 20;
            this.downloadIconRes = R.drawable.__res_0x7f080652;
            this.loadingIconRes = R.drawable.__res_0x7f080658;
            this.textSelectedColor = R.color.__res_0x7f060928;
            this.shouldShowDownloadImg = true;
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.w.textimageview.NewEffectResourceStickerViewV2", "com_ss_android_ugc_tools_view_widget_textimageview_NewEffectResourceStickerViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView, X.C1827820xYX
    public final View LJII(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        MarqueeTextViewV2 marqueeTextViewV2 = new MarqueeTextViewV2(context, null, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(marqueeTextViewV2, new FrameLayout.LayoutParams(-2, -2));
        marqueeTextViewV2.setGravity(1);
        marqueeTextViewV2.setMaxHeight((int) UIUtils.dip2Px(14.0f));
        marqueeTextViewV2.setPadding((int) UIUtils.dip2Px(3.0f), 0, (int) UIUtils.dip2Px(3.0f), 0);
        marqueeTextViewV2.setTextAlignment(4);
        if (this.B) {
            marqueeTextViewV2.setSingleLine();
            marqueeTextViewV2.setEllipsize(TextUtils.TruncateAt.END);
        }
        return marqueeTextViewV2;
    }

    @Override // com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView, X.C1827820xYX
    public final View LJFF(Context context) throws Throwable {
        FrameLayout.LayoutParams layoutParams;
        int imgWidth;
        int imgHeight;
        FrameLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!getEnableSimplifyLayout()) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3721, frameLayout, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hj__res_0x7f0a34df);
            ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (LJIIL()) {
                imgWidth = getImgLayoutWidth();
            } else {
                imgWidth = getImgWidth();
            }
            if (LJIIL()) {
                imgHeight = getImgLayoutHeight();
            } else {
                imgHeight = getImgHeight();
            }
            layoutParams3.width = imgWidth;
            layoutParams3.height = imgHeight;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams3);
            if (LJIIL()) {
                layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            } else {
                layoutParams2 = new FrameLayout.LayoutParams(getImgWidth(), getImgHeight());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
            frameLayout.setClipToOutline(true);
            frameLayout.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0xYc
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.LIZ.getRoundRadiusForIcon());
                }
            });
            return frameLayout;
        }
        View viewLJIILJJIL = LJIILJJIL(context);
        if (getEnableExpandBorder()) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        } else {
            layoutParams = new FrameLayout.LayoutParams(getImgWidth(), getImgHeight());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIILJJIL, layoutParams);
        return viewLJIILJJIL;
    }

    @Override // X.C1827820xYX
    public final void LIZIZ(boolean z, LinearLayout rootViewLayout) {
        Intrinsics.checkNotNullParameter(rootViewLayout, "rootViewLayout");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) UIUtils.dip2Px(80.0f), -2);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rootViewLayout, layoutParams);
        rootViewLayout.setOrientation(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewEffectResourceStickerViewV2(Context context, boolean z, int i, int i2, int i3, int i4, int i5, int i6, boolean z2, int i7, int i8, int i9, int i10, int i11, int i12, int i13, boolean z3, boolean z4, int i14, int i15, int i16, int i17, int i18, int i19, int i20, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12) {
        super(context, z, i, i2, i3, i4, i5, i6, z2, i7, i8, i9, i10, i11, i12, i13, 0, false, 0.0f, z3, z4, i14, i15, i16, i17, i18, i19, i20, z5, z6, false, false, false, z7, z8, z9, z10, false, z11, 0, false, null, 0, false, false, -1073283072, 32065);
        Intrinsics.checkNotNullParameter(context, "context");
        LJIILLIIL();
    }
}
