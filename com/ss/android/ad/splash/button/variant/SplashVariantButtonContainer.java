package com.ss.android.ad.splash.button.variant;

import X.AbstractC21360818br;
import X.C0X7D;
import X.C0XNL;
import X.C1103404Dd;
import X.C21342318Xi;
import X.C21348218Zp;
import X.C21359518be;
import X.C21366018ch;
import X.C21367018cr;
import X.C21367318cu;
import X.C2168808Ux;
import Y.AObjectS135S0000000_44;
import Y.ARunnableS175S0200000_44;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.ui.button.wave.SplashAdCommonWaveButtonView;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import defpackage.v2;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class SplashVariantButtonContainer extends C21366018ch {
    public final C21359518be d;
    public List<? extends RectF> e;

    @Override // X.C21366018ch, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        List<? extends RectF> list = this.e;
        if (list == null) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else if (motionEvent == null) {
            zOnTouchEvent = super.onTouchEvent(null);
        } else {
            if (motionEvent.getAction() == 1) {
                Iterator<? extends RectF> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (it.next().contains(motionEvent.getX(), motionEvent.getY())) {
                        AbstractC21360818br mEventCallBack = getMEventCallBack();
                        if (mEventCallBack != null) {
                            mEventCallBack.LJI(null, new PointF(motionEvent.getX(), motionEvent.getY()), null, null, 0);
                        }
                    }
                }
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.but.variant.SplashVariantButtonContainer", "com_ss_android_ad_splash_button_variant_SplashVariantButtonContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIJ(C21367318cu variantButtonInfo) throws Throwable {
        int i;
        File file;
        Intrinsics.checkNotNullParameter(variantButtonInfo, "variantButtonInfo");
        setClipChildren(false);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C2168808Ux c2168808Ux = new C2168808Ux(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C0X7D.LIZLLL(315, c2168808Ux), C0X7D.LIZLLL(123, c2168808Ux));
        if (this.d.LIZJ.LIZ.LJ) {
            layoutParams.setMargins(0, 0, 0, C0X7D.LIZLLL(Math.max(variantButtonInfo.LJIIJJI.bottom, 44), c2168808Ux));
        } else {
            layoutParams.setMargins(0, 0, 0, C0X7D.LIZLLL(100, c2168808Ux));
        }
        layoutParams.gravity = 81;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2168808Ux, layoutParams);
        ALambdaS928S0100000_44 aLambdaS928S0100000_44 = new ALambdaS928S0100000_44(this, 25);
        c2168808Ux.e = aLambdaS928S0100000_44;
        c2168808Ux.d = variantButtonInfo;
        if (!C21342318Xi.LJJ(variantButtonInfo.LJFF)) {
            i = 0;
        } else if (!C21342318Xi.LJJ(variantButtonInfo.LJI) && !C21342318Xi.LJJ(variantButtonInfo.LJ)) {
            i = 1;
        } else {
            i = 2;
        }
        c2168808Ux.a = i;
        Context context2 = c2168808Ux.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        final C1103404Dd c1103404Dd = new C1103404Dd(context2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1103404Dd, new RelativeLayout.LayoutParams(C0X7D.LIZLLL(315, c1103404Dd), C0X7D.LIZLLL(93, c1103404Dd)));
        int i2 = c2168808Ux.a;
        c1103404Dd.g = aLambdaS928S0100000_44;
        c1103404Dd.h = i2;
        c1103404Dd.setWillNotDraw(false);
        c1103404Dd.setBackgroundDrawable(null);
        final Integer numLJIIJ = C0X7D.LJIIJ(variantButtonInfo.LJIIIZ);
        final Integer numLJIIJ2 = C0X7D.LJIIJ(variantButtonInfo.LJIIJ);
        if (numLJIIJ != null && numLJIIJ2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(c1103404Dd.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0Dc5
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(c1103404Dd.getViewTreeObserver(), this);
                    c1103404Dd.c.setShader(new LinearGradient(0.0f, 0.0f, c1103404Dd.getWidth(), 0.0f, numLJIIJ.intValue(), numLJIIJ2.intValue(), Shader.TileMode.CLAMP));
                    c1103404Dd.invalidate();
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
            Function1<? super HashMap<String, Object>, Unit> function1 = c1103404Dd.g;
            if (function1 != null) {
                HashMap map = new HashMap();
                map.put("button_type", "cus_define_background_color");
                function1.invoke(map);
            }
        } else {
            c1103404Dd.c.setColor(C21342318Xi.LJIIL(-1728053248, variantButtonInfo.LJIIIIZZ));
        }
        LinearLayout linearLayout = new LinearLayout(c1103404Dd.getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(c1103404Dd.getContext());
        textView.setTextColor(C21342318Xi.LJIIL(-1, variantButtonInfo.LIZIZ));
        textView.setText(variantButtonInfo.LIZ);
        textView.setMaxLines(1);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        TextView textView2 = new TextView(c1103404Dd.getContext());
        textView2.setTextColor(C21342318Xi.LJIIL(-1, variantButtonInfo.LIZLLL));
        textView2.setText(variantButtonInfo.LIZJ);
        textView2.setMaxLines(1);
        textView2.setTextSize(2, 13.0f);
        if (c1103404Dd.h == 0) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, C0X7D.LIZLLL(-2, c1103404Dd));
            layoutParams2.addRule(13, -1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams2);
            textView.setGravity(1);
            textView.setTextSize(2, 24.0f);
            linearLayout.addView(textView);
            textView2.setGravity(1);
            textView2.setTextSize(2, 13.0f);
            linearLayout.addView(textView2);
            c1103404Dd.addView(linearLayout);
        } else {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, C0X7D.LIZLLL(-2, c1103404Dd));
            layoutParams3.addRule(9, -1);
            layoutParams3.addRule(15, -1);
            layoutParams3.setMargins(C0X7D.LIZLLL(36, c1103404Dd), 0, 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams3);
            int i3 = c1103404Dd.h;
            if (i3 != 1) {
                if (i3 == 2) {
                    RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(C0X7D.LIZLLL(183, c1103404Dd), -1);
                    layoutParams4.addRule(11, -1);
                    String strLJIILLIIL = C21342318Xi.LJIILLIIL(variantButtonInfo.LJI);
                    if (strLJIILLIIL != null) {
                        File file2 = new File(strLJIILLIIL);
                        if (file2.exists()) {
                            Context context3 = c1103404Dd.getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "context");
                            C21348218Zp c21348218Zp = new C21348218Zp(context3);
                            View viewLIZ = c21348218Zp.LIZ(ImageView.ScaleType.CENTER_CROP);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, layoutParams4);
                            c1103404Dd.addView(viewLIZ);
                            Function1<? super HashMap<String, Object>, Unit> function12 = c1103404Dd.g;
                            if (function12 != null) {
                                HashMap map2 = new HashMap();
                                map2.put("button_type", "cus_define_image");
                                function12.invoke(map2);
                            }
                            AdImageParams adImageParams = new AdImageParams();
                            adImageParams.LIZJ = file2;
                            c21348218Zp.LIZJ(adImageParams, null);
                        }
                    }
                    String strLJIILLIIL2 = C21342318Xi.LJIILLIIL(variantButtonInfo.LJ);
                    if (strLJIILLIIL2 != null) {
                        File file3 = new File(strLJIILLIIL2);
                        if (file3.exists()) {
                            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(C0X7D.LIZLLL(132, c1103404Dd), C0X7D.LIZLLL(12, c1103404Dd));
                            c1103404Dd.setGravity(3);
                            layoutParams5.setMargins(0, 0, 0, C0X7D.LIZLLL(4, c1103404Dd));
                            Context context4 = c1103404Dd.getContext();
                            Intrinsics.checkNotNullExpressionValue(context4, "context");
                            C21348218Zp c21348218Zp2 = new C21348218Zp(context4);
                            ImageView imageViewLIZ = c21348218Zp2.LIZ(ImageView.ScaleType.FIT_START);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLIZ, layoutParams5);
                            linearLayout.addView(imageViewLIZ);
                            Function1<? super HashMap<String, Object>, Unit> function13 = c1103404Dd.g;
                            if (function13 != null) {
                                HashMap map3 = new HashMap();
                                map3.put("button_type", "cus_define_logo");
                                function13.invoke(map3);
                            }
                            AdImageParams adImageParams2 = new AdImageParams();
                            adImageParams2.LIZJ = file3;
                            c21348218Zp2.LIZJ(adImageParams2, null);
                        }
                    }
                    textView.setGravity(3);
                    textView.setTextSize(2, 20.0f);
                    linearLayout.addView(textView);
                    textView2.setGravity(3);
                    textView2.setTextSize(2, 13.0f);
                    linearLayout.addView(textView2);
                    c1103404Dd.addView(linearLayout);
                }
            } else {
                textView.setGravity(3);
                textView.setTextSize(2, 20.0f);
                linearLayout.addView(textView);
                textView2.setGravity(3);
                textView2.setTextSize(2, 13.0f);
                linearLayout.addView(textView2);
                c1103404Dd.addView(linearLayout);
            }
        }
        Context context5 = c2168808Ux.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "context");
        SplashAdCommonWaveButtonView splashAdCommonWaveButtonView = new SplashAdCommonWaveButtonView(context5, c1103404Dd);
        splashAdCommonWaveButtonView.LIZ(variantButtonInfo.LJIIJJI, 0.0f);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(12);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(splashAdCommonWaveButtonView, layoutParams6);
        c2168808Ux.b = splashAdCommonWaveButtonView;
        c2168808Ux.addView(splashAdCommonWaveButtonView);
        if (c2168808Ux.a != 0) {
            RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(C0X7D.LIZLLL(111, c2168808Ux), C0X7D.LIZLLL(111, c2168808Ux));
            layoutParams7.addRule(11, -1);
            layoutParams7.addRule(12, -1);
            layoutParams7.setMargins(0, 0, C0X7D.LIZLLL(18, c2168808Ux), C0X7D.LIZLLL(12, c2168808Ux));
            Context context6 = c2168808Ux.getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "context");
            C21348218Zp c21348218Zp3 = new C21348218Zp(context6);
            ImageView imageViewLIZ2 = c21348218Zp3.LIZ(ImageView.ScaleType.CENTER_CROP);
            c2168808Ux.c = imageViewLIZ2;
            if (imageViewLIZ2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLIZ2, layoutParams7);
            }
            String strLJIILLIIL3 = C21342318Xi.LJIILLIIL(variantButtonInfo.LJFF);
            AdImageParams adImageParams3 = new AdImageParams();
            if (strLJIILLIIL3 != null) {
                file = new File(strLJIILLIIL3);
            } else {
                file = null;
            }
            adImageParams3.LIZJ = file;
            c21348218Zp3.LIZJ(adImageParams3, null);
            ImageView imageView = c2168808Ux.c;
            if (imageView != null) {
                c2168808Ux.addView(imageView);
                Function1<? super HashMap<String, Object>, Unit> function14 = c2168808Ux.e;
                if (function14 != null) {
                    HashMap map4 = new HashMap();
                    map4.put("button_type", "cus_define_photo");
                    function14.invoke(map4);
                }
            }
        }
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(C0X7D.LIZLLL(82, c2168808Ux), C0X7D.LIZLLL(82, c2168808Ux));
        layoutParams8.addRule(11, -1);
        layoutParams8.addRule(12, -1);
        layoutParams8.setMargins(0, 0, C0X7D.LIZLLL(-5, c2168808Ux), C0X7D.LIZLLL(-44, c2168808Ux));
        Context context7 = c2168808Ux.getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "context");
        ImageView imageViewLIZ3 = C21367018cr.LIZ(context7, layoutParams8, variantButtonInfo.LJII, new AObjectS135S0000000_44(2), null);
        if (imageViewLIZ3 != null) {
            c2168808Ux.addView(imageViewLIZ3);
        }
        addView(c2168808Ux);
        TimonTransmit.android_view_View_post(this, new ARunnableS175S0200000_44(this, c2168808Ux, 4));
    }

    public SplashVariantButtonContainer(Context context, C21359518be complianceStyleProviderWrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(complianceStyleProviderWrapper, "complianceStyleProviderWrapper");
        new LinkedHashMap();
        super(context, complianceStyleProviderWrapper);
        this.d = complianceStyleProviderWrapper;
    }
}
