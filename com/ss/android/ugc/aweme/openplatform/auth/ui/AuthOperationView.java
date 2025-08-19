package com.ss.android.ugc.aweme.openplatform.auth.ui;

import X.AbstractC284220AyH;
import X.C0XNL;
import X.C20606415dT;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AuthOperationView extends ConstraintLayout {
    public AuthViewMode a;
    public boolean b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    private final int getDp16() {
        return ((Number) this.c.getValue()).intValue();
    }

    private final int getDp20() {
        return ((Number) this.d.getValue()).intValue();
    }

    public final LinearLayout getAuthBottomModuleList() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public final DuxButton getAuthConfirmButton() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxButton) value;
    }

    public final DuxButton getAuthRefuseButton() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxButton) value;
    }

    public final DuxButton getAuthSwitchAccountButton() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxButton) value;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.aut.ui.AuthOperationView", "com_ss_android_ugc_aweme_openplatform_auth_ui_AuthOperationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAlwaysLight(boolean z) {
        AbstractC284220AyH abstractC284220AyH;
        this.b = z;
        if (z) {
            getAuthRefuseButton().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
            if (this.a == AuthViewMode.MODE_ORIGIN) {
                getAuthRefuseButton().setStrokeColor(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823")));
            } else {
                getAuthRefuseButton().setBackgroundTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823")));
            }
            getAuthSwitchAccountButton().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
        } else {
            getAuthRefuseButton().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
            if (this.a == AuthViewMode.MODE_ORIGIN) {
                getAuthRefuseButton().LIZ(R.style.__res_0x7f1203a5);
            } else {
                getAuthRefuseButton().LIZ(R.style.__res_0x7f120398);
            }
            getAuthSwitchAccountButton().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198));
        }
        LinearLayout authBottomModuleList = getAuthBottomModuleList();
        int childCount = authBottomModuleList.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(authBottomModuleList, i);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof AbstractC284220AyH) && (abstractC284220AyH = (AbstractC284220AyH) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                abstractC284220AyH.setAlwaysLight(this.b);
            }
        }
    }

    public final void setMode(AuthViewMode mode) {
        AbstractC284220AyH abstractC284220AyH;
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.a = mode;
        ViewGroup.LayoutParams layoutParams = getAuthRefuseButton().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ViewGroup.LayoutParams layoutParams3 = getAuthConfirmButton().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        ViewGroup.LayoutParams layoutParams5 = getAuthSwitchAccountButton().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
        UIUtils.dip2Px(getContext(), 32.0f);
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 8.0f);
        getAuthSwitchAccountButton().setText(R.string.__res_0x7f116561);
        switch (C20606415dT.LIZ[mode.ordinal()]) {
            case 1:
            case 2:
                layoutParams2.setMarginEnd(iDip2Px);
                layoutParams2.startToStart = getId();
                layoutParams2.endToStart = getAuthConfirmButton().getId();
                layoutParams4.startToEnd = getAuthRefuseButton().getId();
                layoutParams4.endToEnd = getId();
                layoutParams6.topToBottom = getAuthConfirmButton().getId();
                getAuthSwitchAccountButton().setText(R.string.__res_0x7f116560);
                getAuthRefuseButton().LIZ(R.style.__res_0x7f1203a5);
                break;
            case 3:
            case 4:
                layoutParams2.setMarginEnd(getDp16());
                layoutParams2.startToStart = getId();
                layoutParams2.endToStart = getAuthConfirmButton().getId();
                getAuthRefuseButton().LIZ(R.style.__res_0x7f120398);
                layoutParams4.startToEnd = getAuthRefuseButton().getId();
                layoutParams4.endToEnd = getId();
                layoutParams6.topToBottom = getAuthConfirmButton().getId();
                break;
            case 5:
                int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 180.0f);
                int iDip2Px3 = (int) UIUtils.dip2Px(getContext(), 60.0f);
                layoutParams4.startToStart = getId();
                layoutParams4.endToEnd = getId();
                layoutParams4.topToBottom = getAuthBottomModuleList().getId();
                layoutParams4.bottomToTop = getAuthRefuseButton().getId();
                ((ViewGroup.MarginLayoutParams) layoutParams4).width = iDip2Px2;
                getAuthRefuseButton().LIZ(R.style.__res_0x7f120398);
                ConstraintLayout.LayoutParams layoutParams7 = new ConstraintLayout.LayoutParams(iDip2Px2, (int) UIUtils.dip2Px(getContext(), 44.0f));
                layoutParams7.startToStart = getId();
                layoutParams7.endToEnd = getId();
                layoutParams7.topToBottom = getAuthConfirmButton().getId();
                layoutParams7.bottomToTop = getAuthSwitchAccountButton().getId();
                ((ViewGroup.MarginLayoutParams) layoutParams7).topMargin = getDp16();
                layoutParams7.setMarginEnd(0);
                layoutParams7.setMarginStart(0);
                ((ViewGroup.MarginLayoutParams) layoutParams7).width = iDip2Px2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getAuthRefuseButton(), layoutParams7);
                layoutParams6.topToBottom = getAuthRefuseButton().getId();
                layoutParams6.goneTopMargin = getDp20();
                layoutParams6.bottomToBottom = getId();
                setPadding(getPaddingLeft(), getDp20(), getPaddingRight(), iDip2Px3);
                break;
            case 6:
                int iDip2Px4 = (int) UIUtils.dip2Px(getContext(), 120.0f);
                layoutParams4.startToEnd = getAuthRefuseButton().getId();
                layoutParams4.endToEnd = getId();
                layoutParams4.topToBottom = getAuthBottomModuleList().getId();
                ((ViewGroup.MarginLayoutParams) layoutParams4).width = iDip2Px4;
                layoutParams2.startToStart = getId();
                layoutParams2.endToStart = getAuthConfirmButton().getId();
                layoutParams2.topToBottom = getAuthBottomModuleList().getId();
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = iDip2Px4;
                layoutParams2.setMarginEnd(getDp16());
                layoutParams2.horizontalChainStyle = 2;
                getAuthRefuseButton().LIZ(R.style.__res_0x7f120398);
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = iDip2Px4;
                layoutParams6.topToBottom = getAuthConfirmButton().getId();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        LinearLayout authBottomModuleList = getAuthBottomModuleList();
        int childCount = authBottomModuleList.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(authBottomModuleList, i);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof AbstractC284220AyH) && (abstractC284220AyH = (AbstractC284220AyH) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                abstractC284220AyH.setMode(mode);
            }
        }
        setAlwaysLight(this.b);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AuthOperationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthOperationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        AuthViewMode authViewMode = AuthViewMode.MODE_ORIGIN;
        this.a = authViewMode;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(context, 345));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(context, 346));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 422));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 424));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 423));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 425));
        ViewGroup.inflate(context, R.layout.__res_0x7f0d272a, this);
        setPadding(getPaddingLeft(), getDp20(), getPaddingRight(), getDp20());
        setMode(authViewMode);
    }
}
