package com.ss.android.ugc.tools.view.widget.textimageview;

import X.C0QZ3;
import X.C0XNL;
import X.C1373670lk2;
import X.C1827270xXe;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.views.CircleDraweeView;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.CircleProgressView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class NewEffectResourceStickerView extends EffectResourceStickerView {
    @Override // com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView, X.C1827820xYX
    public final int LJI() {
        return R.layout.__res_0x7f0d3721;
    }

    public static class Builder extends C1827270xXe {
        public int downloadIconRes;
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
        public NewEffectResourceStickerView build() {
            return new NewEffectResourceStickerView(getContext(), isCircle(), getRoundRadius(), getImageWidth(), getImageHeight(), getContainerWidth(), getContainerHeight(), getPlaceHolderRes(), getEnableText(), this.marginTop, this.marginLeft, getTextMarginTop(), getTextMarginBottom(), this.textSelectedColor, isTextMarquee(), getEnableBorder(), getBorderWidth(), getBorderColorRes(), getDotColorRes(), getDotWidth(), getRoundRadiusForIcon(), this.downloadIconRes, this.loadingIconRes, getEnableDotView(), isMatchImageSize(), isUseNewTextEllipse(), this.simpleLayoutMode, getEnableNewStickerPanel(), getEnableExpandBorder(), getEnableCellStyle(), isMultiStickerItem());
        }

        public final void setDownloadIconRes(int i) {
            this.downloadIconRes = i;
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

    @Override // X.C1827820xYX
    public View getBorderLayout() throws Resources.NotFoundException {
        if (getEnableBorder() && getBorderView() == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            View viewLIZLLL = LIZLLL(context);
            addView(viewLIZLLL);
            setBorderView(viewLIZLLL);
        }
        return getBorderView();
    }

    public final ViewGroup.LayoutParams LJJI() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iDip2Px = (int) UIUtils.dip2Px(context, getBorderWidth());
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int containerWidth = (getContainerWidth() - (iDip2Px * 2)) - (((int) UIUtils.dip2Px(context2, getBorderPadding())) * 2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        if (getEnableCellStyle() && !this.H) {
            layoutParams.topMargin = iDip2Px;
            return new FrameLayout.LayoutParams(containerWidth, containerWidth);
        }
        if (LJIIL()) {
            return new FrameLayout.LayoutParams(-1, -1);
        }
        return new FrameLayout.LayoutParams(getImgWidth(), getImgHeight());
    }

    @Override // X.C1827820xYX
    public final void LIZ() {
        int imgWidth;
        int imgHeight;
        int i;
        int imgLayoutWidth;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iDip2Px = (int) UIUtils.dip2Px(context, getBorderWidth());
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iDip2Px2 = (int) UIUtils.dip2Px(context2, getBorderPadding());
        if (getEnableBorder() && !getEnableExpandBorder()) {
            imgWidth = (iDip2Px * 2) + (iDip2Px2 * 2) + getImgWidth();
        } else {
            imgWidth = getImgWidth();
        }
        setImgLayoutWidth(imgWidth);
        if (getEnableBorder() && !getEnableExpandBorder()) {
            imgHeight = (iDip2Px * 2) + (iDip2Px2 * 2) + getImgHeight();
        } else {
            imgHeight = getImgHeight();
        }
        setImgLayoutHeight(imgHeight);
        if (getEnableBorder()) {
            if (getEnableExpandBorder()) {
                float containerWidth = getContainerWidth();
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                float fLIZ = (containerWidth - (C1373670lk2.LIZ(context3, getImageMarginLeft()) * 2)) - (iDip2Px * 2);
                if (fLIZ > 0.0f) {
                    if (getEnableCellStyle()) {
                        i = -1;
                    } else {
                        i = (int) fLIZ;
                    }
                    setImgLayoutWidth(i);
                    if (getEnableCellStyle()) {
                        imgLayoutWidth = -2;
                    } else {
                        imgLayoutWidth = getImgLayoutWidth();
                    }
                    setImgLayoutHeight(imgLayoutWidth);
                }
            }
            if (getEnableNewStickerPanel() && this.H) {
                setImgLayoutWidth(-1);
                setImgLayoutHeight(getImgLayoutWidth());
            }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.w.textimageview.NewEffectResourceStickerView", "com_ss_android_ugc_tools_view_widget_textimageview_NewEffectResourceStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView, X.C1827820xYX
    public final View LIZLLL(Context context) throws Resources.NotFoundException {
        int imgWidth;
        float roundRadius;
        GradientDrawable gradientDrawableLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        int iDip2Px = (int) UIUtils.dip2Px(context, getBorderWidth());
        int iDip2Px2 = (int) UIUtils.dip2Px(context, getBorderPadding());
        int imgHeight = -1;
        if (getEnableCellStyle() && !this.H) {
            imgWidth = getContainerWidth();
        } else if (LJIIL()) {
            imgWidth = -1;
        } else {
            imgWidth = (iDip2Px * 2) + (iDip2Px2 * 2) + getImgWidth();
        }
        if (getEnableCellStyle() && !this.H) {
            imgHeight = getContainerWidth();
        } else if (!LJIIL()) {
            imgHeight = (iDip2Px * 2) + (iDip2Px2 * 2) + getImgHeight();
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(imgWidth, imgHeight);
        layoutParams.gravity = 1;
        View view = new View(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), getBorderColorRes());
        if (this.a) {
            C0QZ3 c0qz3 = new C0QZ3();
            c0qz3.LIZLLL(1);
            c0qz3.LIZIZ(0);
            c0qz3.LJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, iDip2Px);
            gradientDrawableLIZ = c0qz3.LIZ();
        } else {
            C0QZ3 c0qz32 = new C0QZ3();
            c0qz32.LIZLLL(0);
            c0qz32.LIZIZ(0);
            c0qz32.LJ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, iDip2Px);
            if (this.H) {
                roundRadius = UIUtils.dip2Px(context, 12.0f);
            } else {
                roundRadius = getRoundRadius();
            }
            c0qz32.LIZJ(roundRadius);
            gradientDrawableLIZ = c0qz32.LIZ();
        }
        view.setBackground(gradientDrawableLIZ);
        return view;
    }

    @Override // com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView, X.C1827820xYX
    public final View LJFF(Context context) throws Throwable {
        int imgWidth;
        int imgHeight;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!getEnableSimplifyLayout()) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3721, frameLayout, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hj__res_0x7f0a34df);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (LJIIL()) {
                imgWidth = getImgLayoutWidth();
            } else {
                imgWidth = getImgWidth();
            }
            if (getEnableCellStyle()) {
                imgHeight = imgWidth;
            } else if (LJIIL()) {
                imgHeight = getImgLayoutHeight();
            } else {
                imgHeight = getImgHeight();
            }
            layoutParams.width = (int) (imgWidth * 1.2d);
            layoutParams.height = (int) (imgHeight * 1.2d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, LJJI());
            frameLayout.setClipToOutline(true);
            frameLayout.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0xYb
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.LIZ.getRoundRadiusForIcon());
                }
            });
            return frameLayout;
        }
        return LJIILJJIL(context);
    }

    @Override // com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView
    public final View LJIILJJIL(Context context) {
        int imgHeight;
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(R.id.hjj);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.tools.view.widget.textimageview.NewEffectResourceStickerView.buildImageViewContainerView()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, LJJI());
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0xYa
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.LIZ.getRoundRadiusForIcon());
            }
        });
        CircleDraweeView circleDraweeView = new CircleDraweeView(context);
        circleDraweeView.setId(R.id.hj__res_0x7f0a34df);
        SceneContextHookUtil.setViewInvokePoint(circleDraweeView, "com.ss.android.ugc.tools.view.widget.textimageview.NewEffectResourceStickerView.buildImageViewContainerView()");
        circleDraweeView.setScaleType(ImageView.ScaleType.FIT_XY);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iDip2Px = (int) UIUtils.dip2Px(context2, getBorderWidth());
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        int containerWidth = (getContainerWidth() - (iDip2Px * 2)) - (((int) UIUtils.dip2Px(context3, getBorderPadding())) * 2);
        if (getEnableCellStyle() && this.H) {
            containerWidth = getImgLayoutWidth();
        } else if (!getEnableCellStyle()) {
            if (LJIIL()) {
                containerWidth = getImgLayoutWidth();
            } else {
                containerWidth = getImgWidth();
            }
        }
        if (getEnableCellStyle()) {
            imgHeight = containerWidth;
        } else if (LJIIL()) {
            imgHeight = getImgLayoutHeight();
        } else {
            imgHeight = getImgHeight();
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (containerWidth * 1.2d), (int) (imgHeight * 1.2d));
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(circleDraweeView, layoutParams);
        frameLayout.addView(circleDraweeView);
        ViewStub viewStub = new ViewStub(context);
        viewStub.setId(R.id._4rw_res_0x7f0ac778);
        SceneContextHookUtil.setViewInvokePoint(viewStub, "com.ss.android.ugc.tools.view.widget.textimageview.NewEffectResourceStickerView.buildImageViewContainerView()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub, new FrameLayout.LayoutParams(-1, -2));
        viewStub.setLayoutResource(R.layout.__res_0x7f0d374b);
        frameLayout.addView(viewStub);
        ImageView imageView = new ImageView(context);
        imageView.setId(R.id.lm2);
        SceneContextHookUtil.setViewInvokePoint(imageView, "com.ss.android.ugc.tools.view.widget.textimageview.NewEffectResourceStickerView.buildImageViewContainerView()");
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        int iDip2Px2 = (int) UIUtils.dip2Px(16.0f);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iDip2Px2, iDip2Px2);
        layoutParams2.gravity = 8388693;
        int iDip2Px3 = (int) UIUtils.dip2Px(1.0f);
        layoutParams2.setMargins(iDip2Px3, iDip2Px3, iDip2Px3, iDip2Px3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
        imageView.setVisibility(0);
        imageView.setImageDrawable(imageView.getResources().getDrawable(R.drawable.__res_0x7f080652));
        frameLayout.addView(imageView);
        CircleProgressView circleProgressView = new CircleProgressView(context, null);
        circleProgressView.setId(R.id.kf__res_0x7f0a4712);
        SceneContextHookUtil.setViewInvokePoint(circleProgressView, "com.ss.android.ugc.tools.view.widget.textimageview.NewEffectResourceStickerView.buildImageViewContainerView()");
        int iDip2Px4 = (int) UIUtils.dip2Px(16.0f);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iDip2Px4, iDip2Px4);
        layoutParams3.gravity = 8388693;
        int iDip2Px5 = (int) UIUtils.dip2Px(1.0f);
        layoutParams3.setMargins(iDip2Px5, iDip2Px5, iDip2Px5, iDip2Px5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(circleProgressView, layoutParams3);
        circleProgressView.setVisibility(8);
        circleProgressView.setBackground(circleProgressView.getResources().getDrawable(R.drawable.av_ic_effects_downloading_bg));
        circleProgressView.setCircleRadius(UIUtils.dip2Px(5.0f));
        frameLayout.addView(circleProgressView);
        return frameLayout;
    }

    @Override // X.C1827820xYX
    public final void LJIIIIZZ(final boolean z, boolean z2) throws Resources.NotFoundException {
        super.LJIIIIZZ(z, z2);
        View imageViewContainer = getImageViewContainer();
        imageViewContainer.setClipToOutline(true);
        imageViewContainer.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0xYZ
            /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
            @Override // android.view.ViewOutlineProvider
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void getOutline(android.view.View r9, android.graphics.Outline r10) {
                /*
                    r8 = this;
                    java.lang.String r0 = "view"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    java.lang.String r0 = "outline"
                    r2 = r10
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                    r3 = 0
                    int r5 = r9.getWidth()
                    int r6 = r9.getHeight()
                    com.ss.android.ugc.tools.view.widget.textimageview.NewEffectResourceStickerView r1 = r8.LIZ
                    boolean r0 = r2
                    if (r0 == 0) goto L3b
                    boolean r0 = r1.LJIIL()
                    if (r0 != 0) goto L2e
                    int r0 = r1.getBorderWidth()
                    float r0 = (float) r0
                    float r7 = com.ss.android.ugc.tools.utils.UIUtils.dip2Px(r0)
                L29:
                    r4 = r3
                    r2.setRoundRect(r3, r4, r5, r6, r7)
                    return
                L2e:
                    boolean r0 = r1.getEnableCellStyle()
                    if (r0 == 0) goto L3b
                    r0 = 1094713344(0x41400000, float:12.0)
                    float r7 = com.ss.android.ugc.tools.utils.UIUtils.dip2Px(r0)
                    goto L29
                L3b:
                    int r0 = r1.getRoundRadiusForIcon()
                    float r7 = (float) r0
                    goto L29
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1827840xYZ.getOutline(android.view.View, android.graphics.Outline):void");
            }
        });
    }

    @Override // X.C1827820xYX
    public final void LIZIZ(boolean z, LinearLayout rootViewLayout) {
        FrameLayout.LayoutParams layoutParams;
        int i;
        Intrinsics.checkNotNullParameter(rootViewLayout, "rootViewLayout");
        if (getEnableCellStyle()) {
            if (this.H) {
                i = -1;
            } else {
                i = -2;
            }
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, i);
            layoutParams2.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rootViewLayout, layoutParams2);
            rootViewLayout.setOrientation(1);
            return;
        }
        int containerWidth = getContainerWidth();
        Context context = rootViewLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLIZ = containerWidth - (((int) C1373670lk2.LIZ(context, getBorderWidth())) * 2);
        int containerHeight = getContainerHeight();
        Context context2 = rootViewLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iLIZ2 = containerHeight - (((int) C1373670lk2.LIZ(context2, getBorderWidth())) * 2);
        if (getEnableExpandBorder() && !this.H) {
            layoutParams = new FrameLayout.LayoutParams(iLIZ, iLIZ2);
        } else {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        }
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rootViewLayout, layoutParams);
        rootViewLayout.setOrientation(1);
        if (getEnableExpandBorder()) {
            C0QZ3 c0qz3 = new C0QZ3();
            c0qz3.LIZLLL(0);
            c0qz3.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(rootViewLayout.getContext().getResources(), R.color.__res_0x7f06015c));
            c0qz3.LIZJ(getRoundRadius());
            rootViewLayout.setBackground(c0qz3.LIZ());
        }
    }

    @Override // X.C1827820xYX
    public final void LJIIIZ(View imageViewContainer, FrameLayout imageLayoutContainer, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(imageViewContainer, "imageViewContainer");
        Intrinsics.checkNotNullParameter(imageLayoutContainer, "imageLayoutContainer");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i2);
        layoutParams.gravity = 1;
        if (getEnableExpandBorder() && !this.H && !getEnableCellStyle()) {
            Context context = imageLayoutContainer.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            layoutParams.topMargin = (int) UIUtils.dip2Px(context, getImageMarginTop());
            Context context2 = imageLayoutContainer.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            layoutParams.setMarginStart((int) UIUtils.dip2Px(context2, getImageMarginLeft()));
            Context context3 = imageLayoutContainer.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            layoutParams.leftMargin = (int) UIUtils.dip2Px(context3, getImageMarginLeft());
            Context context4 = imageLayoutContainer.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            layoutParams.rightMargin = (int) UIUtils.dip2Px(context4, getImageMarginLeft());
            Context context5 = imageLayoutContainer.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            layoutParams.setMarginEnd((int) UIUtils.dip2Px(context5, getImageMarginLeft()));
        }
        if (getEnableCellStyle() && !this.H) {
            Context context6 = imageLayoutContainer.getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            layoutParams.topMargin = (int) UIUtils.dip2Px(context6, 3.0f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageLayoutContainer, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(imageViewContainer.getLayoutParams());
        layoutParams2.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewContainer, layoutParams2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewEffectResourceStickerView(Context context, boolean z, int i, int i2, int i3, int i4, int i5, int i6, boolean z2, int i7, int i8, int i9, int i10, int i11, boolean z3, boolean z4, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12) {
        super(context, z, i, i2, i3, i4, i5, i6, z2, i7, i8, i9, i10, 0, 0, i11, 0, false, 0.0f, z3, z4, i12, i13, i14, i15, i16, i17, i18, z5, z6, false, false, false, z7, z8, z9, z10, z11, z12, 0, false, null, 0, false, false, -1073283072, 32521);
        Intrinsics.checkNotNullParameter(context, "context");
        LJIILLIIL();
    }
}
