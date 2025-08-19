package com.ss.android.ugc.aweme.account.business.ui;

import X.C0XNL;
import X.C1EHZ;
import X.C507330JoG;
import X.C803420VWv;
import X.InterfaceC799830VJa;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginLimitLargeFontExp;
import defpackage.v2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public final class AccountOtherLoginSectionItemView extends LinearLayout implements InterfaceC799830VJa {
    public final C1EHZ<C803420VWv> a;

    public final C1EHZ<C803420VWv> getUiDiffer() {
        return this.a;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountOtherLoginSectionItemView", "com_ss_android_ugc_aweme_account_business_ui_AccountOtherLoginSectionItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountOtherLoginSectionItemView(Context context, AttributeSet attributeSet) {
        boolean z;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d03e5, this);
        AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.icon);
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kqk);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04068a, R.attr.__res_0x7f0406a4, R.attr.__res_0x7f040d82}, 0, 0);
        String string = typedArrayObtainStyledAttributes.getString(2);
        if (string != null) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mfn);
            if (textView != null) {
                textView.setText(string);
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0d5_res_0x7f0aac09);
            if (textView2 != null) {
                textView2.setText(string);
            }
        }
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(0, 0));
        if (numValueOf.intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        numValueOf = z ? numValueOf : null;
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            if (appCompatImageView != null) {
                appCompatImageView.setImageResource(iIntValue);
                if (AccountLoginLimitLargeFontExp.LIZ()) {
                    ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
                    if (layoutParams != null) {
                        int i = layoutParams.width;
                        float f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                        float f2 = i;
                        layoutParams.width = MathKt__MathJVMKt.roundToInt(f > 1.15f ? (f2 / f) * 1.15f : f2);
                        int i2 = layoutParams.height;
                        float f3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                        float f4 = i2;
                        layoutParams.height = MathKt__MathJVMKt.roundToInt(f3 > 1.15f ? (f4 / f3) * 1.15f : f4);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatImageView, layoutParams);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
            }
            if (appCompatImageView2 != null) {
                appCompatImageView2.setImageResource(iIntValue);
                if (AccountLoginLimitLargeFontExp.LIZ()) {
                    ViewGroup.LayoutParams layoutParams2 = appCompatImageView2.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i3 = layoutParams2.width;
                        float f5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                        float f6 = i3;
                        layoutParams2.width = MathKt__MathJVMKt.roundToInt(f5 > 1.15f ? (f6 / f5) * 1.15f : f6);
                        int i4 = layoutParams2.height;
                        float f7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                        float f8 = i4;
                        layoutParams2.height = MathKt__MathJVMKt.roundToInt(f7 > 1.15f ? (f8 / f7) * 1.15f : f8);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatImageView2, layoutParams2);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
            }
        }
        Integer numValueOf2 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(1, 0));
        if (numValueOf2.intValue() != 0) {
            int iIntValue2 = numValueOf2.intValue();
            if (appCompatImageView != null) {
                appCompatImageView.setImageTintList(ColorStateList.valueOf(iIntValue2));
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kbc);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && AccountLoginLimitLargeFontExp.LIZ()) {
            ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (layoutParams3 != null) {
                int i5 = layoutParams3.width;
                float f9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                float f10 = i5;
                layoutParams3.width = MathKt__MathJVMKt.roundToInt(f9 > 1.15f ? (f10 / f9) * 1.15f : f10);
                int i6 = layoutParams3.height;
                float f11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                float f12 = i6;
                layoutParams3.height = MathKt__MathJVMKt.roundToInt(f11 > 1.15f ? (f12 / f11) * 1.15f : f12);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams3);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kqj);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && AccountLoginLimitLargeFontExp.LIZ()) {
            ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            if (layoutParams4 != null) {
                int i7 = layoutParams4.width;
                float f13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                float f14 = i7;
                layoutParams4.width = MathKt__MathJVMKt.roundToInt(f13 > 1.15f ? (f14 / f13) * 1.15f : f14);
                int i8 = layoutParams4.height;
                float f15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                float f16 = i8;
                layoutParams4.height = MathKt__MathJVMKt.roundToInt(f15 > 1.15f ? (f16 / f15) * 1.15f : f16);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams4);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        this.a = new C1EHZ<>(new C803420VWv(null, false, 63));
    }

    public final void LIZ(Fragment fragment, C803420VWv uiState, Function1 intentHandler) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(intentHandler, "intentHandler");
        this.a.LIZLLL(new ALambdaS903S0100000_19(uiState, 334));
        if (uiState.LIZ == AccountOtherLoginSectionItemStyle.HORIZONTAL_STYLE) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mfn);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.icon);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kbc);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kqj);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0d5_res_0x7f0aac09);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kqk);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
            ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
            if (uiState.LIZIZ) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
                return;
            } else {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
                return;
            }
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mfn);
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.icon);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kbc);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kqj);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0d5_res_0x7f0aac09);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kqk);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
        ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8);
        ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9);
        ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9);
        this.a.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionItemView$initVerticalStyle$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C803420VWv) obj).LIZJ);
            }
        }).observe(fragment, new C507330JoG(new ALambdaS885S0100000_1(textView, 51)));
        this.a.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionItemView$initVerticalStyle$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C803420VWv) obj).LIZLLL;
            }
        }).observe(fragment, new C507330JoG(new ALambdaS898S0100000_14(duxImageView, 506)));
        this.a.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionItemView$initVerticalStyle$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C803420VWv) obj).LJ;
            }
        }).observe(fragment, new C507330JoG(new ALambdaS898S0100000_14(frameLayout, 507)));
        this.a.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionItemView$initVerticalStyle$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C803420VWv) obj).LJFF);
            }
        }).observe(fragment, new C507330JoG(new ALambdaS475S0200000_2(frameLayout, fragment, 16)));
    }
}
