package com.ss.android.ad.splash.slide.giftmeet;

import X.AbstractC21360818br;
import X.C0X7D;
import X.C0XNL;
import X.C11HN;
import X.C1571770qtY;
import X.C18ZN;
import X.C21342218Xh;
import X.C21342318Xi;
import X.C21348218Zp;
import X.C21359518be;
import X.C21364118cO;
import X.C21365118cY;
import X.C21366018ch;
import X.C21367018cr;
import X.C21368018d1;
import X.C21369618dH;
import X.C21369718dI;
import X.C2145508Ly;
import X.InterfaceC21355618b1;
import X.InterfaceC21363218cF;
import X.InterfaceC21363318cG;
import X.InterfaceC21372118dg;
import X.InterfaceC21372218dh;
import Y.ARunnableS380S0100000_44;
import Y.AUListenerS192S0100000_4;
import Y.AUListenerS20S0201000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.model.AdImageInfo;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.slide.SlideStrategyType;
import com.ss.android.ad.splash.slide.giftmeet.SplashGiftMeetContainerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import defpackage.v2;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class SplashGiftMeetContainerView extends C21366018ch implements InterfaceC21372218dh {
    public InterfaceC21363318cG d;
    public TextView e;
    public ValueAnimator f;
    public InterfaceC21355618b1 g;
    public final Lazy h;

    private final FrameLayout getMContainerView() {
        return (FrameLayout) this.h.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public final View getBackgroundView() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(new int[]{0, 1459617792});
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setShape(0);
        gradientDrawable.setGradientType(0);
        View view = new View(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, C0X7D.LIZLLL(BalanceExecutionNormalLow.ID, view)));
        view.setBackground(gradientDrawable);
        return view;
    }

    @Override // X.InterfaceC21372218dh
    public final void LIZLLL(C21365118cY slideOverInfo) {
        Intrinsics.checkNotNullParameter(slideOverInfo, "slideOverInfo");
        if (slideOverInfo.LIZ) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("refer", "slide");
            HashMap<String, Object> map2 = new HashMap<>();
            SlideStrategyType slideStrategyType = slideOverInfo.LJFF;
            if (slideStrategyType == SlideStrategyType.SLIDE_STRATEGY_NORMAL) {
                map2.put("line_segment_distance", Float.valueOf(slideOverInfo.LJI));
            } else if (slideStrategyType == SlideStrategyType.SLIDE_STRATEGY_TRACK) {
                map2.put("slide_distance", Float.valueOf(slideOverInfo.LJI));
            }
            AbstractC21360818br mEventCallBack = getMEventCallBack();
            if (mEventCallBack != null) {
                mEventCallBack.LJI(null, new PointF(slideOverInfo.LIZIZ, slideOverInfo.LIZJ), map, map2, 3);
                return;
            }
            return;
        }
        AbstractC21360818br mEventCallBack2 = getMEventCallBack();
        if (mEventCallBack2 == null) {
            return;
        }
        mEventCallBack2.LJFF(new PointF(slideOverInfo.LIZLLL, slideOverInfo.LJ), null, null);
    }

    @Override // X.C21366018ch, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (motionEvent == null) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            InterfaceC21363318cG interfaceC21363318cG = this.d;
            if (interfaceC21363318cG != null) {
                interfaceC21363318cG.onTouchEvent(motionEvent);
            }
            zOnTouchEvent = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.sli9.giftmeet.SplashGiftMeetContainerView", "com_ss_android_ad_splash_slide_giftmeet_SplashGiftMeetContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final boolean LJIIJ(C21368018d1 creativeArea) throws Throwable {
        C21342218Xh c21342218Xh;
        C21342218Xh c21342218Xh2;
        C21364118cO c21364118cO;
        C21342218Xh c21342218Xh3;
        File file;
        File file2;
        Typeface typefaceLIZ;
        TextView textView;
        Intrinsics.checkNotNullParameter(creativeArea, "creativeArea");
        addView(getMContainerView());
        C18ZN mStyleConfig = getMStyleConfig();
        if (mStyleConfig == null || (c21342218Xh = creativeArea.LJ) == null || (c21342218Xh2 = creativeArea.LIZLLL) == null || (c21364118cO = creativeArea.LIZ) == null || (c21342218Xh3 = creativeArea.LJFF) == null) {
            return false;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        InterfaceC21363318cG interfaceC21363318cGLIZ = C21369618dH.LIZ(context, new C21369718dI(c21364118cO.LJ, c21364118cO.LJFF, c21364118cO.LIZIZ, c21364118cO.LIZJ, c21364118cO.LIZLLL, c21364118cO.LJI));
        if (interfaceC21363318cGLIZ != null) {
            interfaceC21363318cGLIZ.LJ(this);
        } else {
            interfaceC21363318cGLIZ = null;
        }
        this.d = interfaceC21363318cGLIZ;
        final Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        C2145508Ly c2145508Ly = new C2145508Ly(context2) { // from class: X.08Jo
            public float i;
            public float j;
            public Animator k;

            @Override // X.C2145508Ly
            public Animator getAnimator() {
                return this.k;
            }

            @Override // X.C2145508Ly
            public float getCurrentAlpha() {
                return this.j;
            }

            @Override // X.C2145508Ly
            public float getTranslationDistance() {
                return this.i;
            }

            @Override // X.C2145508Ly
            public void setTranslationDistance(float f) {
                this.i = f;
            }

            @Override // X.C2145508Ly
            public void setAnimator(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "<set-?>");
                this.k = animator;
            }

            @Override // X.C2145508Ly
            public void setCurrentAlpha(float f) {
                this.j = f;
                setAlpha(f);
                invalidate();
            }

            @Override // X.C2145508Ly, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.sli9.giftmeet.SplashGiftMeetSlideArrowView", "com_ss_android_ad_splash_slide_giftmeet_SplashGiftMeetSlideArrowView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            {
                Intrinsics.checkNotNullParameter(context2, "context");
                new LinkedHashMap();
                super(context2);
                this.i = C0X7D.LIZIZ(6.0f, this);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -getTranslationDistance(), 0.0f);
                valueAnimatorOfFloat.setDuration(1600L);
                valueAnimatorOfFloat.setRepeatMode(1);
                valueAnimatorOfFloat.setRepeatCount(-1);
                valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 50));
                this.k = valueAnimatorOfFloat;
            }
        };
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C0X7D.LIZLLL(16, c2145508Ly), C0X7D.LIZLLL(18, c2145508Ly));
        layoutParams.topMargin = C0X7D.LIZLLL(41, c2145508Ly);
        layoutParams.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2145508Ly, layoutParams);
        getMContainerView().addView(c2145508Ly);
        c2145508Ly.getAnimator().start();
        int i = (int) mStyleConfig.LIZ;
        int iLIZLLL = C0X7D.LIZLLL(186, this);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        C21348218Zp c21348218Zp = new C21348218Zp(context3);
        ImageView imageViewLIZ = c21348218Zp.LIZ(null);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i, iLIZLLL);
        layoutParams2.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLIZ, layoutParams2);
        imageViewLIZ.setScaleType(ImageView.ScaleType.FIT_XY);
        AdImageParams adImageParams = new AdImageParams();
        String strLJIILLIIL = C21342318Xi.LJIILLIIL(c21342218Xh2);
        if (strLJIILLIIL != null) {
            file = new File(strLJIILLIIL);
        } else {
            file = null;
        }
        adImageParams.LIZJ = file;
        c21348218Zp.LIZJ(adImageParams, null);
        getMContainerView().addView(imageViewLIZ);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "context");
        C21348218Zp c21348218Zp2 = new C21348218Zp(context4);
        int iLIZLLL2 = C0X7D.LIZLLL(351, this);
        int iLIZLLL3 = C0X7D.LIZLLL(180, this);
        ImageView imageViewLIZ2 = c21348218Zp2.LIZ(null);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iLIZLLL2, iLIZLLL3);
        layoutParams3.topMargin = C0X7D.LIZLLL(36, imageViewLIZ2);
        layoutParams3.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLIZ2, layoutParams3);
        AdImageParams adImageParams2 = new AdImageParams(null, iLIZLLL2, iLIZLLL3);
        adImageParams2.LJII = false;
        String strLJIILLIIL2 = C21342318Xi.LJIILLIIL(c21342218Xh3);
        if (strLJIILLIIL2 != null) {
            file2 = new File(strLJIILLIIL2);
        } else {
            file2 = null;
        }
        adImageParams2.LIZJ = file2;
        adImageParams2.LJI = 0;
        c21348218Zp2.LIZIZ(new InterfaceC21372118dg() { // from class: X.18dW
            @Override // X.InterfaceC21372118dg
            public final void LIZ() {
            }

            @Override // X.InterfaceC21372118dg
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC21372118dg
            public final void LIZLLL() {
            }

            @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
            public final void onFailed(String str, Throwable th) {
            }

            @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
            public final void onSuccess(AdImageInfo imageInfo) {
                Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
            }

            @Override // X.InterfaceC21372118dg
            public final void LIZJ(InterfaceC21355618b1 animatable) {
                Intrinsics.checkNotNullParameter(animatable, "animatable");
                this.LIZ.g = animatable;
            }
        }, adImageParams2);
        getMContainerView().addView(imageViewLIZ2);
        int iLIZLLL4 = C0X7D.LIZLLL(87, this);
        final int iLIZLLL5 = C0X7D.LIZLLL(100, this);
        final int iLIZLLL6 = C0X7D.LIZLLL(100, this);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(iLIZLLL5, iLIZLLL6);
        layoutParams4.gravity = 1;
        layoutParams4.topMargin = iLIZLLL4;
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "context");
        final ImageView imageViewLIZJ = C21367018cr.LIZJ(context5, c21342218Xh, layoutParams4, null);
        if (imageViewLIZJ != null) {
            getMContainerView().addView(imageViewLIZJ);
            TimonTransmit.android_view_View_post(imageViewLIZJ, new Runnable() { // from class: X.18dF
                @Override // java.lang.Runnable
                public final void run() {
                    ImageView imageView = imageViewLIZJ;
                    int i2 = iLIZLLL5;
                    int i3 = iLIZLLL6;
                    SplashGiftMeetContainerView this$0 = this;
                    Intrinsics.checkNotNullParameter(imageView, "$imageView");
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(imageView, iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    int i6 = i2 + i4;
                    int i7 = i3 + i5;
                    InterfaceC21363318cG interfaceC21363318cG = this$0.d;
                    if (interfaceC21363318cG != null) {
                        interfaceC21363318cG.LIZJ(new RectF(i4, i5, i6, i7));
                    }
                }
            });
        } else {
            imageViewLIZJ = null;
        }
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.__res_0x7f085c82);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(C0X7D.LIZLLL(72, imageView), C0X7D.LIZLLL(10, imageView));
        layoutParams5.gravity = 1;
        layoutParams5.topMargin = C0X7D.LIZLLL(181, imageView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams5);
        getMContainerView().addView(imageView);
        TextView textView2 = new TextView(getContext());
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams6.topMargin = C0X7D.LIZLLL(191, textView2);
        layoutParams6.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams6);
        textView2.setTextSize(20.0f);
        textView2.setTextColor(-1);
        String str = creativeArea.LIZIZ;
        List<C11HN> list = creativeArea.LIZJ;
        SpannableString spannableString = new SpannableString(str);
        if (list != null && !list.isEmpty()) {
            int length = str.length();
            for (C11HN c11hn : list) {
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(C21342318Xi.LJIIL(-1, c11hn.LIZ));
                int i2 = c11hn.LIZIZ;
                int i3 = c11hn.LIZJ + i2;
                if (i2 < i3 && i3 <= length) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, i2, i3, 18);
                }
            }
        }
        textView2.setText(spannableString);
        getMContainerView().addView(textView2);
        textView2.setTypeface(Typeface.defaultFromStyle(1));
        this.e = textView2;
        InterfaceC21363218cF interfaceC21363218cF = (InterfaceC21363218cF) BaseSdkServiceManager.getService$default(C1571770qtY.a, InterfaceC21363218cF.class, null, 2, null);
        if (interfaceC21363218cF != null && (typefaceLIZ = interfaceC21363218cF.LIZ()) != null && (textView = this.e) != null) {
            textView.setTypeface(typefaceLIZ);
        }
        if (imageViewLIZJ != null) {
            int iLIZLLL7 = C0X7D.LIZLLL(8, this);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 2.0f);
            valueAnimatorOfFloat.setDuration(1600L);
            valueAnimatorOfFloat.setRepeatMode(1);
            valueAnimatorOfFloat.setRepeatCount(-1);
            valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS20S0201000_1(iLIZLLL7, imageView, imageViewLIZJ, 2));
            valueAnimatorOfFloat.start();
            this.f = valueAnimatorOfFloat;
        }
        TimonTransmit.android_view_View_postDelayed(this, new ARunnableS380S0100000_44(this, 18), 300L);
        return true;
    }

    public SplashGiftMeetContainerView(Context context, C21359518be complianceStyleProviderWrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(complianceStyleProviderWrapper, "complianceStyleProviderWrapper");
        new LinkedHashMap();
        super(context, complianceStyleProviderWrapper);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS569S0200000_44(context, this, 4));
    }

    @Override // X.InterfaceC21372218dh
    public final void LIZ(float f, float f2) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("refer", "button");
        AbstractC21360818br mEventCallBack = getMEventCallBack();
        if (mEventCallBack != null) {
            mEventCallBack.LJI(null, new PointF(f, f2), map, null, 0);
        }
    }
}
