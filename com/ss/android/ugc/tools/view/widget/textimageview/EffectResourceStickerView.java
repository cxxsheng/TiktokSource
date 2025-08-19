package com.ss.android.ugc.tools.view.widget.textimageview;

import X.C0U20;
import X.C0XNL;
import X.C1827270xXe;
import X.C1827820xYX;
import X.C1827830xYY;
import X.C2314321Fbf;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.views.CircleDraweeView;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.CircleProgressView;
import com.ss.android.ugc.tools.view.widget.MarqueeTextView;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class EffectResourceStickerView extends C1827820xYX {
    public final Lazy C1;
    public final Lazy H1;
    public final float L0;
    public ImageView L1;
    public final int P0;
    public final Lazy P1;
    public final Lazy T1;
    public final int V0;
    public final Lazy V1;
    public final boolean b1;
    public final Animation b2;
    public final boolean g1;
    public final Animation g2;
    public final boolean p1;
    public boolean p2;
    public final int u1;
    public final Lazy u2;
    public final boolean v1;
    public InvokeDownloadingMethod v2;
    public CircleProgressView x1;
    public Integer x2;
    public ImageView y1;
    public static final int y2 = (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 2.0f);
    public static final int C2 = (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 3.0f);

    @Override // X.C1827820xYX
    public int LJI() {
        return R.layout.__res_0x7f0d3721;
    }

    public static class Builder extends C1827270xXe {
        public float borderAdjustDP;
        public int centerLoadingIconRes;
        public int downloadIconRes;
        public boolean enableTemplateEdit;
        public boolean enhancedLoadingEnabled;
        public int loadingIconRes;
        public Integer shadowBorderBGColor;
        public boolean shouldShowDownloadImg;
        public boolean simpleLayoutMode;
        public boolean textLengthMachIconSize;
        public int textSelectedColor;
        public boolean useCenterLoadingImg;
        public boolean useRetryView;
        public boolean useShadowBorder;

        public final float getBorderAdjustDP() {
            return this.borderAdjustDP;
        }

        public final int getCenterLoadingIconRes() {
            return this.centerLoadingIconRes;
        }

        public final int getDownloadIconRes() {
            return this.downloadIconRes;
        }

        public final boolean getEnableTemplateEdit() {
            return this.enableTemplateEdit;
        }

        public final boolean getEnhancedLoadingEnabled() {
            return this.enhancedLoadingEnabled;
        }

        public final int getLoadingIconRes() {
            return this.loadingIconRes;
        }

        public final Integer getShadowBorderBGColor() {
            return this.shadowBorderBGColor;
        }

        public final boolean getShouldShowDownloadImg() {
            return this.shouldShowDownloadImg;
        }

        public final boolean getSimpleLayoutMode() {
            return this.simpleLayoutMode;
        }

        public final boolean getTextLengthMachIconSize() {
            return this.textLengthMachIconSize;
        }

        public final int getTextSelectedColor() {
            return this.textSelectedColor;
        }

        public final boolean getUseCenterLoadingImg() {
            return this.useCenterLoadingImg;
        }

        public final boolean getUseRetryView() {
            return this.useRetryView;
        }

        public final boolean getUseShadowBorder() {
            return this.useShadowBorder;
        }

        @Override // X.C1827270xXe
        public EffectResourceStickerView build() {
            return new EffectResourceStickerView(getContext(), isCircle(), getRoundRadius(), getImageWidth(), getImageHeight(), getContainerWidth(), getContainerHeight(), getPlaceHolderRes(), getEnableText(), getImageMarginTop(), getImageMarginLeft(), getTextMarginTop(), getTextMarginBottom(), 0, 0, this.textSelectedColor, getTextDefaultColor(), getEnableSelectBold(), this.borderAdjustDP, isTextMarquee(), getEnableBorder(), getBorderWidth(), getBorderColorRes(), getDotColorRes(), getDotWidth(), getRoundRadiusForIcon(), this.downloadIconRes, this.loadingIconRes, getEnableDotView(), isMatchImageSize(), this.shouldShowDownloadImg, this.useCenterLoadingImg, this.useShadowBorder, isUseNewTextEllipse(), this.simpleLayoutMode, getEnableNewStickerPanel(), getEnableExpandBorder(), getEnableCellStyle(), isMultiStickerItem(), this.centerLoadingIconRes, this.useRetryView, this.shadowBorderBGColor, getTextSize(), this.enableTemplateEdit, this.textLengthMachIconSize, 24576, 512);
        }

        public final void setBorderAdjustDP(float f) {
            this.borderAdjustDP = f;
        }

        public final void setCenterLoadingIconRes(int i) {
            this.centerLoadingIconRes = i;
        }

        public final void setDownloadIconRes(int i) {
            this.downloadIconRes = i;
        }

        public final void setEnableTemplateEdit(boolean z) {
            this.enableTemplateEdit = z;
        }

        public final void setEnhancedLoadingEnabled(boolean z) {
            this.enhancedLoadingEnabled = z;
        }

        public final void setLoadingIconRes(int i) {
            this.loadingIconRes = i;
        }

        public final void setShadowBorderBGColor(Integer num) {
            this.shadowBorderBGColor = num;
        }

        public final void setShouldShowDownloadImg(boolean z) {
            this.shouldShowDownloadImg = z;
        }

        public final void setSimpleLayoutMode(boolean z) {
            this.simpleLayoutMode = z;
        }

        public final void setTextLengthMachIconSize(boolean z) {
            this.textLengthMachIconSize = z;
        }

        public final void setTextSelectedColor(int i) {
            this.textSelectedColor = i;
        }

        public final void setUseCenterLoadingImg(boolean z) {
            this.useCenterLoadingImg = z;
        }

        public final void setUseRetryView(boolean z) {
            this.useRetryView = z;
        }

        public final void setUseShadowBorder(boolean z) {
            this.useShadowBorder = z;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.downloadIconRes = R.drawable.__res_0x7f080652;
            this.loadingIconRes = R.drawable.__res_0x7f080658;
            this.centerLoadingIconRes = R.drawable.__res_0x7f080655;
            this.textSelectedColor = R.color.__res_0x7f060928;
            this.shouldShowDownloadImg = true;
            this.borderAdjustDP = -1.0f;
        }
    }

    public final int getCenterLoadingIconRes() {
        return this.u1;
    }

    public final int getDownloadIconRes() {
        return this.P0;
    }

    public final boolean getEnableDotView() {
        return this.b1;
    }

    public final int getLoadingIconRes() {
        return this.V0;
    }

    public final boolean getShouldShowDownloadImg() {
        return this.g1;
    }

    public final boolean getTextLengthMachIconSize() {
        return this.v1;
    }

    public final boolean getUseCenterLoadingImg() {
        return this.p1;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class InvokeDownloadingMethod {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ InvokeDownloadingMethod[] $VALUES;
        public static final InvokeDownloadingMethod STATE_DOWNLOADED;
        public static final InvokeDownloadingMethod STATE_DOWNLOADING;
        public static final InvokeDownloadingMethod STATE_DOWNLOAD_PROGRESS;
        public static final InvokeDownloadingMethod STATE_NOT_DOWNLOAD;

        public static EnumEntries<InvokeDownloadingMethod> getEntries() {
            return $ENTRIES;
        }

        public static InvokeDownloadingMethod[] values() {
            return (InvokeDownloadingMethod[]) $VALUES.clone();
        }

        static {
            InvokeDownloadingMethod invokeDownloadingMethod = new InvokeDownloadingMethod("STATE_DOWNLOADED", 0);
            STATE_DOWNLOADED = invokeDownloadingMethod;
            InvokeDownloadingMethod invokeDownloadingMethod2 = new InvokeDownloadingMethod("STATE_DOWNLOADING", 1);
            STATE_DOWNLOADING = invokeDownloadingMethod2;
            InvokeDownloadingMethod invokeDownloadingMethod3 = new InvokeDownloadingMethod("STATE_DOWNLOAD_PROGRESS", 2);
            STATE_DOWNLOAD_PROGRESS = invokeDownloadingMethod3;
            InvokeDownloadingMethod invokeDownloadingMethod4 = new InvokeDownloadingMethod("STATE_NOT_DOWNLOAD", 3);
            STATE_NOT_DOWNLOAD = invokeDownloadingMethod4;
            InvokeDownloadingMethod[] invokeDownloadingMethodArr = {invokeDownloadingMethod, invokeDownloadingMethod2, invokeDownloadingMethod3, invokeDownloadingMethod4};
            $VALUES = invokeDownloadingMethodArr;
            $ENTRIES = EnumEntriesKt.enumEntries(invokeDownloadingMethodArr);
        }

        public static InvokeDownloadingMethod valueOf(String str) {
            return (InvokeDownloadingMethod) Enum.valueOf(InvokeDownloadingMethod.class, str);
        }

        public InvokeDownloadingMethod(String str, int i) {
        }
    }

    private final ImageView getDownloadImgCenterOpt() {
        return (ImageView) this.P1.getValue();
    }

    private final View getEditView() {
        return (View) this.V1.getValue();
    }

    private final ViewStub getEditViewLayoutStub() {
        return (ViewStub) this.T1.getValue();
    }

    private final ViewStub getLibraryLayoutStub() {
        return (ViewStub) this.u2.getValue();
    }

    private final View getRetryView() {
        return (View) this.H1.getValue();
    }

    private final ViewStub getRetryViewLayoutStub() {
        return (ViewStub) this.C1.getValue();
    }

    public final boolean getEnableSimplifyLayout() {
        if (getSimpleLayoutMode() && C2314321Fbf.LIZIZ.LJII()) {
            return true;
        }
        return false;
    }

    private final ImageView getDownloadImgCenter() {
        ViewStub libraryLayoutStub;
        if (getEnableSimplifyLayout()) {
            ViewStub libraryLayoutStub2 = getLibraryLayoutStub();
            if (libraryLayoutStub2 != null && libraryLayoutStub2.getParent() != null && (libraryLayoutStub = getLibraryLayoutStub()) != null) {
                libraryLayoutStub.inflate();
            }
            return getDownloadImgCenterOpt();
        }
        return this.L1;
    }

    public final void LJIJJLI() {
        this.v2 = InvokeDownloadingMethod.STATE_DOWNLOADED;
        if (this.p1) {
            LJIILIIL(false);
        }
        ImageView imageView = this.y1;
        CircleProgressView circleProgressView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadImg");
            imageView = null;
        }
        imageView.setVisibility(4);
        CircleProgressView circleProgressView2 = this.x1;
        if (circleProgressView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
        } else {
            circleProgressView = circleProgressView2;
        }
        circleProgressView.setVisibility(4);
        LJIIJ(true);
    }

    public final void LJIL() {
        this.v2 = InvokeDownloadingMethod.STATE_DOWNLOADING;
        if (this.p1) {
            LJIILIIL(true);
            return;
        }
        ImageView imageView = this.y1;
        CircleProgressView circleProgressView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadImg");
            imageView = null;
        }
        imageView.setVisibility(4);
        CircleProgressView circleProgressView2 = this.x1;
        if (circleProgressView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
            circleProgressView2 = null;
        }
        circleProgressView2.setVisibility(0);
        CircleProgressView circleProgressView3 = this.x1;
        if (circleProgressView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
        } else {
            circleProgressView = circleProgressView3;
        }
        circleProgressView.setProgress(0);
        LJIIJ(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InvokeDownloadingMethod invokeDownloadingMethod = this.v2;
        if (invokeDownloadingMethod != null) {
            int i = C1827830xYY.LIZ[invokeDownloadingMethod.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            Integer num = this.x2;
                            if (num != null) {
                                LJIJJ(num.intValue());
                                return;
                            } else {
                                LJIL();
                                return;
                            }
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    LJIL();
                    return;
                }
                LJJ();
                return;
            }
            LJIJJLI();
        }
    }

    public final void LJIILLIIL() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lm2);
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        imageView.setImageResource(this.P0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        this.y1 = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kf__res_0x7f0a4712);
        CircleProgressView circleProgressView = (CircleProgressView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        circleProgressView.setBgCircleColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(circleProgressView.getResources(), R.color.__res_0x7f061c0c));
        circleProgressView.setProgressColor(-1);
        circleProgressView.setMaxProgress(100);
        circleProgressView.setCircleWidth(y2);
        circleProgressView.setBgCircleWidth(C2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "apply(...)");
        this.x1 = circleProgressView;
        if (!C2314321Fbf.LIZIZ.LJII()) {
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.m9j);
            if (imageView2 != null) {
                imageView2.setImageResource(this.u1);
            } else {
                imageView2 = null;
            }
            this.L1 = imageView2;
        }
    }

    public final void LJJ() {
        this.v2 = InvokeDownloadingMethod.STATE_NOT_DOWNLOAD;
        CircleProgressView circleProgressView = null;
        if (this.p2 && this.g1 && !this.p1) {
            ImageView imageView = this.y1;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("downloadImg");
                imageView = null;
            }
            imageView.setVisibility(0);
        } else {
            ImageView imageView2 = this.y1;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("downloadImg");
                imageView2 = null;
            }
            imageView2.setVisibility(4);
        }
        if (this.p1) {
            LJIILIIL(false);
        }
        CircleProgressView circleProgressView2 = this.x1;
        if (circleProgressView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
        } else {
            circleProgressView = circleProgressView2;
        }
        circleProgressView.setVisibility(4);
        LJIIJ(false);
    }

    public final void setShowDownloadIcon(boolean z) {
        this.p2 = z;
    }

    public final void LJIIZILJ(boolean z) {
        int i;
        ImageView imageView = this.y1;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadImg");
            imageView = null;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
    }

    @Override // X.C1827820xYX
    public View LIZLLL(Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLIZLLL = super.LIZLLL(context);
        float f = this.L0;
        if (f >= 0.0f) {
            int iDip2Px = (int) UIUtils.dip2Px(context, f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(getImgWidth() + iDip2Px, getImgHeight() + iDip2Px);
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZLLL, layoutParams);
        }
        return viewLIZLLL;
    }

    @Override // X.C1827820xYX
    public View LJFF(Context context) throws Resources.NotFoundException {
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!getEnableSimplifyLayout()) {
            return super.LJFF(context);
        }
        View viewLJIILJJIL = LJIILJJIL(context);
        if (this.y) {
            layoutParams = new FrameLayout.LayoutParams(-1, -2);
        } else {
            layoutParams = new FrameLayout.LayoutParams(getImgWidth(), getImgHeight());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIILJJIL, layoutParams);
        return viewLJIILJJIL;
    }

    @Override // X.C1827820xYX
    public final void LJIIJ(boolean z) {
        boolean z2;
        ViewStub editViewLayoutStub;
        if (!getEnableTemplateEdit()) {
            return;
        }
        ViewStub editViewLayoutStub2 = getEditViewLayoutStub();
        if (editViewLayoutStub2 != null && editViewLayoutStub2.getParent() != null && (editViewLayoutStub = getEditViewLayoutStub()) != null) {
            editViewLayoutStub.inflate();
        }
        View editView = getEditView();
        if (editView != null) {
            if (z && getSelected() && this.v2 == InvokeDownloadingMethod.STATE_DOWNLOADED) {
                z2 = true;
            } else {
                z2 = false;
            }
            C0U20.LIZIZ(editView, z2);
        }
    }

    public final void LJIILIIL(boolean z) {
        ImageView downloadImgCenter;
        if (z) {
            if (this.g2 == null) {
                return;
            }
            ImageView downloadImgCenter2 = getDownloadImgCenter();
            if ((downloadImgCenter2 == null || downloadImgCenter2.getAnimation() == null) && (downloadImgCenter = getDownloadImgCenter()) != null) {
                downloadImgCenter.setVisibility(0);
                downloadImgCenter.startAnimation(this.g2);
                return;
            }
            return;
        }
        ImageView downloadImgCenter3 = getDownloadImgCenter();
        if (downloadImgCenter3 != null) {
            downloadImgCenter3.setVisibility(4);
            downloadImgCenter3.clearAnimation();
        }
    }

    public final void LJIJI(boolean z) {
        ViewStub retryViewLayoutStub;
        ViewStub retryViewLayoutStub2 = getRetryViewLayoutStub();
        if (retryViewLayoutStub2 != null && retryViewLayoutStub2.getParent() != null && (retryViewLayoutStub = getRetryViewLayoutStub()) != null) {
            retryViewLayoutStub.inflate();
        }
        View retryView = getRetryView();
        if (retryView != null) {
            C0U20.LIZIZ(retryView, z);
        }
        LJIIJ(!z);
    }

    @Override // X.C1827820xYX, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.w.textimageview.EffectResourceStickerView", "com_ss_android_ugc_tools_view_widget_textimageview_EffectResourceStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C1827820xYX
    public View LJII(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        MarqueeTextView marqueeTextView = new MarqueeTextView(context, null, 6);
        marqueeTextView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        marqueeTextView.setHorizontalFadingEdgeEnabled(true);
        if (this.v1) {
            layoutParams = new FrameLayout.LayoutParams(getImgWidth(), getImgHeight());
        } else {
            marqueeTextView.setMaxEms(4);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(marqueeTextView, layoutParams);
        marqueeTextView.setGravity(17);
        if (this.B) {
            marqueeTextView.setSingleLine();
            marqueeTextView.setEllipsize(TextUtils.TruncateAt.END);
        }
        return marqueeTextView;
    }

    public final void LJIJ(boolean z) {
        ImageView imageView = null;
        if (z) {
            if (this.b2.hasStarted()) {
                return;
            }
            ImageView imageView2 = this.y1;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("downloadImg");
                imageView2 = null;
            }
            imageView2.clearAnimation();
            ImageView imageView3 = this.y1;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("downloadImg");
                imageView3 = null;
            }
            imageView3.setImageResource(this.V0);
            ImageView imageView4 = this.y1;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("downloadImg");
                imageView4 = null;
            }
            imageView4.setVisibility(0);
            ImageView imageView5 = this.y1;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("downloadImg");
            } else {
                imageView = imageView5;
            }
            imageView.startAnimation(this.b2);
            return;
        }
        if (!this.b2.hasStarted()) {
            return;
        }
        ImageView imageView6 = this.y1;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadImg");
            imageView6 = null;
        }
        imageView6.setImageResource(this.P0);
        ImageView imageView7 = this.y1;
        if (imageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadImg");
            imageView7 = null;
        }
        imageView7.setVisibility(4);
        ImageView imageView8 = this.y1;
        if (imageView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadImg");
        } else {
            imageView = imageView8;
        }
        imageView.clearAnimation();
    }

    public final void LJIJJ(int i) {
        this.v2 = InvokeDownloadingMethod.STATE_DOWNLOAD_PROGRESS;
        this.x2 = Integer.valueOf(i);
        if (this.p1) {
            LJIILIIL(true);
            return;
        }
        ImageView imageView = this.y1;
        CircleProgressView circleProgressView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadImg");
            imageView = null;
        }
        imageView.setVisibility(4);
        CircleProgressView circleProgressView2 = this.x1;
        if (circleProgressView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
            circleProgressView2 = null;
        }
        if (circleProgressView2.getVisibility() != 0) {
            CircleProgressView circleProgressView3 = this.x1;
            if (circleProgressView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressView");
                circleProgressView3 = null;
            }
            circleProgressView3.setVisibility(0);
        }
        CircleProgressView circleProgressView4 = this.x1;
        if (circleProgressView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressView");
        } else {
            circleProgressView = circleProgressView4;
        }
        circleProgressView.setProgress(i);
        LJIIJ(false);
    }

    public View LJIILJJIL(Context context) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setId(R.id.hjj);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView.buildImageViewContainerView()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -2));
        CircleDraweeView circleDraweeView = new CircleDraweeView(context);
        circleDraweeView.setId(R.id.hj__res_0x7f0a34df);
        SceneContextHookUtil.setViewInvokePoint(circleDraweeView, "com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView.addChild()");
        circleDraweeView.setScaleType(ImageView.ScaleType.FIT_XY);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(circleDraweeView, layoutParams);
        frameLayout.addView(circleDraweeView);
        ViewStub viewStub = new ViewStub(context);
        viewStub.setId(R.id._4rw_res_0x7f0ac778);
        SceneContextHookUtil.setViewInvokePoint(viewStub, "com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView.addChild()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub, new FrameLayout.LayoutParams(-1, -2));
        viewStub.setLayoutResource(R.layout.__res_0x7f0d374b);
        frameLayout.addView(viewStub);
        ImageView imageView = new ImageView(context);
        imageView.setId(R.id.lm2);
        SceneContextHookUtil.setViewInvokePoint(imageView, "com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView.addChild()");
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        int iDip2Px = (int) UIUtils.dip2Px(16.0f);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iDip2Px, iDip2Px);
        layoutParams2.gravity = 8388693;
        int iDip2Px2 = (int) UIUtils.dip2Px(1.0f);
        layoutParams2.setMargins(iDip2Px2, iDip2Px2, iDip2Px2, iDip2Px2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
        imageView.setVisibility(0);
        imageView.setImageDrawable(imageView.getResources().getDrawable(R.drawable.__res_0x7f080652));
        frameLayout.addView(imageView);
        CircleProgressView circleProgressView = new CircleProgressView(context, null);
        circleProgressView.setId(R.id.kf__res_0x7f0a4712);
        SceneContextHookUtil.setViewInvokePoint(circleProgressView, "com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView.addChild()");
        int iDip2Px3 = (int) UIUtils.dip2Px(16.0f);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iDip2Px3, iDip2Px3);
        layoutParams3.gravity = 8388693;
        int iDip2Px4 = (int) UIUtils.dip2Px(1.0f);
        layoutParams3.setMargins(iDip2Px4, iDip2Px4, iDip2Px4, iDip2Px4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(circleProgressView, layoutParams3);
        circleProgressView.setVisibility(8);
        circleProgressView.setBackground(circleProgressView.getResources().getDrawable(R.drawable.av_ic_effects_downloading_bg));
        circleProgressView.setCircleRadius(UIUtils.dip2Px(5.0f));
        frameLayout.addView(circleProgressView);
        if (getUseShadowBorder()) {
            View view = new View(context);
            view.setId(R.id.x0a);
            SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView.addChild()");
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -1);
            layoutParams4.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams4);
            float roundRadiusForIcon = getRoundRadiusForIcon();
            float fDip2Px = UIUtils.dip2Px(context, 4.0f);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(null, new RectF(fDip2Px, fDip2Px, fDip2Px, fDip2Px), new float[]{roundRadiusForIcon, roundRadiusForIcon, roundRadiusForIcon, roundRadiusForIcon, roundRadiusForIcon, roundRadiusForIcon, roundRadiusForIcon, roundRadiusForIcon}));
            Paint paint = shapeDrawable.getPaint();
            Integer shadowBorderBGColor = getShadowBorderBGColor();
            if (shadowBorderBGColor != null) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = shadowBorderBGColor.intValue();
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getResources(), R.color.__res_0x7f061b81);
            }
            paint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            view.setBackground(shapeDrawable);
            view.setVisibility(0);
            frameLayout.addView(view);
        }
        if (getUseRetryView()) {
            ViewStub viewStub2 = new ViewStub(context);
            viewStub2.setId(R.id._4rx_res_0x7f0ac779);
            SceneContextHookUtil.setViewInvokePoint(viewStub2, "com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView.addChild()");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub2, new FrameLayout.LayoutParams(-1, -2));
            viewStub2.setLayoutResource(R.layout.__res_0x7f0d374a);
            frameLayout.addView(viewStub2);
        }
        if (getEnableTemplateEdit()) {
            ViewStub viewStub3 = new ViewStub(context);
            viewStub3.setId(R.id._4rv_res_0x7f0ac777);
            SceneContextHookUtil.setViewInvokePoint(viewStub3, "com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView.addChild()");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub3, new FrameLayout.LayoutParams(-1, -1));
            viewStub3.setLayoutResource(R.layout.__res_0x7f0d3752);
            frameLayout.addView(viewStub3);
        }
        return frameLayout;
    }

    public final void LJIILL(int i, int i2) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            LJIJJ(i2);
                            return;
                        }
                        return;
                    }
                    LJIJJLI();
                    return;
                }
                LJJ();
                return;
            }
            LJIL();
            return;
        }
        LJIJJLI();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public EffectResourceStickerView(Context context, boolean z, int i, int i2, int i3, int i4, int i5, int i6, boolean z2, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, boolean z3, float f, boolean z4, boolean z5, int i15, int i16, int i17, int i18, int i19, int i20, int i21, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, int i22, boolean z17, Integer num, int i23, boolean z18, boolean z19, int i24, int i25) {
        int i26 = i7;
        boolean z20 = z19;
        boolean z21 = z18;
        int i27 = i23;
        Integer num2 = num;
        boolean z22 = z17;
        int i28 = i22;
        boolean z23 = z15;
        boolean z24 = z14;
        boolean z25 = z12;
        boolean z26 = z7;
        boolean z27 = z8;
        int i29 = i5;
        boolean z28 = z6;
        boolean z29 = z13;
        int i30 = i12;
        boolean z30 = z3;
        boolean z31 = z9;
        boolean z32 = z10;
        int i31 = i11;
        float f2 = f;
        boolean z33 = z11;
        int i32 = i8;
        boolean z34 = z16;
        int i33 = i14;
        int i34 = (i24 & 32) != 0 ? 0 : i4;
        i29 = (i24 & 64) != 0 ? 0 : i29;
        i26 = (i24 & 512) != 0 ? 0 : i26;
        i32 = (i24 & 1024) != 0 ? 0 : i32;
        i31 = (i24 & 8192) != 0 ? 0 : i31;
        i30 = (i24 & 16384) != 0 ? 0 : i30;
        i33 = (65536 & i24) != 0 ? R.color.__res_0x7f061c3a : i33;
        z30 = (131072 & i24) != 0 ? false : z30;
        f2 = (262144 & i24) != 0 ? -1.0f : f2;
        z28 = (268435456 & i24) != 0 ? true : z28;
        z26 = (536870912 & i24) != 0 ? false : z26;
        z27 = (1073741824 & i24) != 0 ? true : z27;
        z31 = (i24 & Integer.MIN_VALUE) != 0 ? false : z31;
        z32 = (i25 & 1) != 0 ? false : z32;
        z33 = (i25 & 2) != 0 ? false : z33;
        z25 = (i25 & 4) != 0 ? false : z25;
        z29 = (i25 & 16) != 0 ? false : z29;
        z24 = (i25 & 32) != 0 ? false : z24;
        z23 = (i25 & 64) != 0 ? false : z23;
        z34 = (i25 & 128) != 0 ? false : z34;
        i28 = (i25 & 256) != 0 ? R.drawable.__res_0x7f080655 : i28;
        z22 = (i25 & 1024) != 0 ? false : z22;
        num2 = (i25 & 2048) != 0 ? null : num2;
        i27 = (i25 & 4096) != 0 ? 11 : i27;
        z21 = (i25 & 8192) != 0 ? false : z21;
        z20 = (i25 & 16384) != 0 ? false : z20;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, z, i, i2, i3, i34, i29, i6, z2, i26, i32, i9, i10, i31, i30, i13, i33, z30, z4, z5, i15, i16, i17, i18, i19, z28, z26, false, 0, i27, z33, z25, z32, z29, z24, z23, z34, z22, num2, z21, 402653184, 0);
        this.L0 = f2;
        this.P0 = i20;
        this.V0 = i21;
        this.b1 = z28;
        this.g1 = z27;
        this.p1 = z31;
        this.u1 = i28;
        this.v1 = z20;
        this.C1 = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 954));
        this.H1 = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 953));
        this.P1 = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 949));
        this.T1 = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 951));
        this.V1 = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 950));
        this.b2 = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f010494);
        this.g2 = z31 ? AnimationUtils.loadAnimation(context, R.anim.__res_0x7f010494) : null;
        this.u2 = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 952));
        LJIILLIIL();
    }
}
