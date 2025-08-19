package com.ss.android.ad.splash.slide.gradient;

import X.AbstractC21360818br;
import X.C0X7D;
import X.C0XNL;
import X.C21359518be;
import X.C21365118cY;
import X.C21366418cl;
import X.C21369618dH;
import X.C21369718dI;
import X.C2145508Ly;
import X.InterfaceC21363318cG;
import X.InterfaceC21372218dh;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.PointF;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.model.compliance.GradientTextSlideArea;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class GradientTextSlideContainer extends C21366418cl implements InterfaceC21372218dh {
    public InterfaceC21363318cG d;

    @Override // X.InterfaceC21372218dh
    public final void LIZ(float f, float f2) {
    }

    @Override // X.InterfaceC21372218dh
    public final void LIZLLL(C21365118cY slideOverInfo) {
        Intrinsics.checkNotNullParameter(slideOverInfo, "slideOverInfo");
        if (slideOverInfo.LIZ) {
            AbstractC21360818br mEventCallBack = getMEventCallBack();
            if (mEventCallBack != null) {
                mEventCallBack.LJI(null, new PointF(slideOverInfo.LIZIZ, slideOverInfo.LIZJ), null, null, 3);
                return;
            }
            return;
        }
        AbstractC21360818br mEventCallBack2 = getMEventCallBack();
        if (mEventCallBack2 == null) {
            return;
        }
        mEventCallBack2.LJFF(new PointF(0.0f, 0.0f), null, null);
    }

    @Override // X.C21366418cl, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        InterfaceC21363318cG interfaceC21363318cG;
        if (motionEvent != null && (interfaceC21363318cG = this.d) != null) {
            zOnTouchEvent = interfaceC21363318cG.onTouchEvent(motionEvent);
        } else {
            zOnTouchEvent = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.sli9.gradient.GradientTextSlideContainer", "com_ss_android_ad_splash_slide_gradient_GradientTextSlideContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [X.049D, android.view.View, android.widget.TextView] */
    public final void LJIIJ(GradientTextSlideArea gradientTextSlideArea) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(gradientTextSlideArea, "gradientTextSlideArea");
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        layoutParams.addRule(14);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        linearLayout.setPadding(0, 0, 0, C0X7D.LIZLLL(54, linearLayout));
        linearLayout.setGravity(17);
        addView(linearLayout);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C2145508Ly c2145508Ly = new C2145508Ly(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C0X7D.LIZLLL(16, c2145508Ly), C0X7D.LIZLLL(18, c2145508Ly));
        layoutParams2.topMargin = C0X7D.LIZLLL(41, c2145508Ly);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2145508Ly, layoutParams2);
        linearLayout.addView(c2145508Ly);
        c2145508Ly.getAnimator().start();
        final Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        ?? r8 = new TextView(context2) { // from class: X.049D
            public boolean a;
            public Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? extends LinearGradient> b;

            public final Function4<Integer, Integer, Integer, Integer, LinearGradient> getMGetShader() {
                return this.b;
            }

            public final void setMGetShader(Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? extends LinearGradient> function4) {
                this.b = function4;
            }

            {
                Intrinsics.checkNotNullParameter(context2, "context");
                new LinkedHashMap();
                super(context2);
                setTextColor(-1);
            }

            @Override // android.widget.TextView, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.sli9.gradient.SplashAdGradientTextView", "com_ss_android_ad_splash_slide_gradient_SplashAdGradientTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.widget.TextView, android.view.View
            public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
                LinearGradient linearGradientInvoke;
                super.onLayout(z, i, i2, i3, i4);
                if (z && !this.a) {
                    Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, ? extends LinearGradient> function4 = this.b;
                    if (function4 != null && (linearGradientInvoke = function4.invoke(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4))) != null) {
                        getPaint().setShader(linearGradientInvoke);
                    }
                    this.a = true;
                }
            }
        };
        r8.setText(gradientTextSlideArea.LIZ);
        r8.setTextSize(1, 18.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = C0X7D.LIZLLL(17, r8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r8, layoutParams3);
        List<String> list = gradientTextSlideArea.LIZJ;
        if ((!list.isEmpty()) && list.size() == 2) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                try {
                    objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) it.next()));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.sli9.gradient.GradientTextSlideContainer", "attachView", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = -1;
                }
                arrayList.add(Integer.valueOf(((Number) objCreateFailure).intValue()));
            }
            final int[] iArr = {((Number) arrayList.get(0)).intValue(), -1, ((Number) arrayList.get(1)).intValue()};
            final float[] fArr = {0.0f, 0.5f, 1.0f};
            r8.setMGetShader(new Function4<Integer, Integer, Integer, Integer, LinearGradient>() { // from class: com.ss.android.ad.splash.slide.gradient.GradientTextSlideContainer$attachView$firstText$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ LinearGradient invoke(Integer num, Integer num2, Integer num3, Integer num4) {
                    int iIntValue = num.intValue();
                    num2.intValue();
                    int iIntValue2 = num3.intValue();
                    num4.intValue();
                    return new LinearGradient(0.0f, 0.0f, iIntValue2 - iIntValue, 0.0f, iArr, fArr, Shader.TileMode.CLAMP);
                }
            });
        }
        linearLayout.addView(r8);
        TextView textView = new TextView(getContext());
        textView.setText(gradientTextSlideArea.LIZIZ);
        textView.setTextSize(1, 13.0f);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = C0X7D.LIZLLL(7, textView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams4);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BFFFFFFF"));
        linearLayout.addView(textView);
        C21369718dI c21369718dI = new C21369718dI(0, false, gradientTextSlideArea.LIZLLL, gradientTextSlideArea.LJ, gradientTextSlideArea.LJFF, gradientTextSlideArea.LJI);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        InterfaceC21363318cG interfaceC21363318cGLIZ = C21369618dH.LIZ(context3, c21369718dI);
        this.d = interfaceC21363318cGLIZ;
        if (interfaceC21363318cGLIZ != null) {
            interfaceC21363318cGLIZ.LJ(this);
        }
    }

    public GradientTextSlideContainer(Context context, C21359518be complianceStyleProviderWrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(complianceStyleProviderWrapper, "complianceStyleProviderWrapper");
        new LinkedHashMap();
        super(context, complianceStyleProviderWrapper);
    }
}
