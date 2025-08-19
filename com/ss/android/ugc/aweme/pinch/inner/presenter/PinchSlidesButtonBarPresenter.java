package com.ss.android.ugc.aweme.pinch.inner.presenter;

import X.AbstractC1072510duI;
import X.C1072340du1;
import X.C1214030haY;
import X.C14HE;
import X.C1658270t94;
import X.C1658410t9I;
import X.C1669430tR4;
import X.C21629519e6;
import X.C552300Leb;
import X.C920003bv;
import X.InterfaceC1072480duF;
import X.ViewOnTouchListenerC2204408db;
import Y.ACListenerS61S0100000_24;
import Y.AObjectS162S0100000_24;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.pinch.model.PinchDetailFeedParam;
import com.ss.android.ugc.aweme.familiar.feed.pinch.experiment.PinchLargeFontExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pinch.ui.SlidesPinchBar;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public class PinchSlidesButtonBarPresenter extends AbstractC1072510duI implements InterfaceC1072480duF {
    public final ViewGroup k;
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public SlidesPinchBar f11563m;
    public RelativeLayout n;
    public AppCompatImageView o;
    public DmtTextView p;
    public final Lazy q;
    public CountDownTimer r;
    public CountDownTimer s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11564t;
    public AnimatorSet u;
    public int v;
    public int w;
    public String x;
    public String y;
    public final View z;

    public int LJIJI() {
        return R.layout.__res_0x7f0d10b3;
    }

    public final C1214030haY LJIJJLI() {
        return (C1214030haY) this.f11564t.getValue();
    }

    @Override // X.AbstractC1072510duI
    public final void LJIIL() {
        Fragment fragment;
        C1658410t9I c1658410t9I = this.f;
        if (c1658410t9I != null) {
            C1658270t94 c1658270t94 = this.b;
            if (c1658270t94 != null) {
                fragment = c1658270t94.LIZIZ;
            } else {
                fragment = null;
            }
            c1658410t9I.V30(fragment, new AObjectS162S0100000_24(this, 94));
        }
    }

    @Override // X.AbstractC1072510duI
    public final void LJIILLIIL() {
        this.k.setVisibility(8);
        CountDownTimer countDownTimer = this.r;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        CountDownTimer countDownTimer2 = this.s;
        if (countDownTimer2 != null) {
            countDownTimer2.cancel();
        }
        AnimatorSet animatorSet = this.u;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final String LJIJJ() {
        int i = ((Keva) this.q.getValue()).getInt("v_search_img_pure_entrance_guide_show_cnt_", 0);
        if (LJIJJLI().LIZJ() && i < LJIJJLI().LIZ() && LJIJ()) {
            return this.x;
        }
        return null;
    }

    public void LJIL() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id.q_u_res_0x7f0a7221);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RelativeLayout relativeLayout = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.n = relativeLayout;
        RelativeLayout relativeLayout2 = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llVSearchContainer");
            relativeLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        RelativeLayout relativeLayout3 = this.n;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llVSearchContainer");
        } else {
            relativeLayout2 = relativeLayout3;
        }
        relativeLayout2.requestLayout();
    }

    @Override // X.AbstractC1072510duI
    public final void LJIILJJIL() {
        SlidesPinchBar slidesPinchBar;
        this.k.setVisibility(0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id._4g7_res_0x7f0ac5ca);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        SlidesPinchBar slidesPinchBar2 = (SlidesPinchBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id.yk5);
        this.f11563m = slidesPinchBar2;
        if (slidesPinchBar2 != null) {
            slidesPinchBar2.setVisibility(0);
        }
        C1658270t94 c1658270t94 = this.b;
        if (c1658270t94 != null && (slidesPinchBar = this.f11563m) != null) {
            slidesPinchBar.LIZ(c1658270t94);
        }
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id.dw8);
        this.l = frameLayout;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS61S0100000_24(this, NitaOptAB.OPEN_ALL));
        }
        FrameLayout frameLayout2 = this.l;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout2, new ViewOnTouchListenerC2204408db(0.5f, 1.0f));
        }
        if (C1669430tR4.LIZJ()) {
            FrameLayout frameLayout3 = this.l;
            if (frameLayout3 != null) {
                LayoutParamExtensionsKt.LJI(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), frameLayout3);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id.vl4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                LayoutParamExtensionsKt.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        LJIIZILJ();
    }

    public void LJIIZILJ() {
        if (PinchLargeFontExperiment.LIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id.c_x_res_0x7f0a19ab);
            int i = PinchLargeFontExperiment.LIZIZ;
            int i2 = PinchLargeFontExperiment.LIZJ;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(i, i2, i, i2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id.q_u_res_0x7f0a7221);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            C1072340du1.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id._3i8_res_0x7f0abfcc)).setTextSize(17.0f);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id.ntg);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                if (layoutParams != null) {
                    float f = 23;
                    layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.requestLayout();
            }
        }
    }

    public final boolean LJIJ() {
        int width;
        int i;
        int i2;
        int marginStart;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        View view = this.z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vl4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id.ntg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(appCompatImageView, "<set-?>");
        this.o = appCompatImageView;
        FrameLayout frameLayout = this.l;
        if (frameLayout != null) {
            width = frameLayout.getWidth();
        } else {
            width = 0;
        }
        int width2 = (view.getWidth() - width) - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth();
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        DmtTextView dmtTextView = null;
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            i = marginLayoutParams2.rightMargin;
        } else {
            i = 0;
        }
        int i3 = width2 - i;
        RelativeLayout relativeLayout = this.n;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llVSearchContainer");
            relativeLayout = null;
        }
        ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            i2 = marginLayoutParams.rightMargin;
        } else {
            i2 = 0;
        }
        int i4 = i3 - (i2 * 2);
        RelativeLayout relativeLayout2 = this.n;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llVSearchContainer");
            relativeLayout2 = null;
        }
        int paddingLeft = i4 - (relativeLayout2.getPaddingLeft() * 2);
        AppCompatImageView appCompatImageView2 = this.o;
        if (appCompatImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivVSearch");
            appCompatImageView2 = null;
        }
        int width3 = paddingLeft - appCompatImageView2.getWidth();
        DmtTextView dmtTextView2 = this.p;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVSearch");
            dmtTextView2 = null;
        }
        ViewGroup.LayoutParams layoutParams3 = dmtTextView2.getLayoutParams();
        if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
            marginStart = MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) layoutParams3);
        } else {
            marginStart = 0;
        }
        int i5 = width3 - marginStart;
        DmtTextView dmtTextView3 = this.p;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVSearch");
            dmtTextView3 = null;
        }
        float fMeasureText = dmtTextView3.getPaint().measureText(this.x);
        DmtTextView dmtTextView4 = this.p;
        if (dmtTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVSearch");
        } else {
            dmtTextView = dmtTextView4;
        }
        dmtTextView.setText(this.x);
        if (i5 <= fMeasureText) {
            return false;
        }
        return true;
    }

    public void LJI() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int iLJIIJ;
        Activity activity;
        Intent intent;
        Bundle extras;
        PinchDetailFeedParam pinchDetailFeedParam;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        int i = C14HE.LJIIL;
        Aweme aweme = null;
        if (C920003bv.LIZ.LJIIIIZZ) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id.vl4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundResource(R.drawable.__res_0x7f081e58);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id.c_x_res_0x7f0a19ab);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setBackgroundResource(R.drawable.__res_0x7f081e58);
            }
            C1658410t9I c1658410t9I = this.f;
            if (c1658410t9I != null) {
                aweme = c1658410t9I.H;
            }
            if (C21629519e6.LJJJIL(aweme) && LJIJJLI().LJFF() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id.q_u_res_0x7f0a7221)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(R.drawable.__res_0x7f081e58);
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id.vl4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setBackgroundResource(R.drawable.__res_0x7f081e59);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id.c_x_res_0x7f0a19ab);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setBackgroundResource(R.drawable.__res_0x7f081e59);
            }
            C1658410t9I c1658410t9I2 = this.f;
            if (c1658410t9I2 != null) {
                aweme = c1658410t9I2.H;
            }
            if (C21629519e6.LJJJIL(aweme) && LJIJJLI().LJFF() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id.q_u_res_0x7f0a7221)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f081e59);
            }
        }
        Context context = this.e;
        if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null && (pinchDetailFeedParam = (PinchDetailFeedParam) extras.getParcelable("pinch_detail_param")) != null) {
            iLJIIJ = C14HE.LJIIIIZZ(Boolean.valueOf(pinchDetailFeedParam.n));
        } else {
            iLJIIJ = C14HE.LJIIJ(this.e);
        }
        if (iLJIIJ < 49) {
            FrameLayout frameLayout = this.l;
            if (frameLayout != null) {
                C1072340du1.LJFF(0, 0, frameLayout);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id.onr);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                C552300Leb.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id.vl4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                C552300Leb.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id.yk5);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 != null) {
                C552300Leb.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id.q_u_res_0x7f0a7221);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 != null) {
                C552300Leb.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinchSlidesButtonBarPresenter(View rootView, ViewGroup parentView) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.k = parentView;
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(560));
        this.f11564t = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(561));
        this.z = LayoutInflater.from(this.e).inflate(LJIJI(), parentView);
    }
}
