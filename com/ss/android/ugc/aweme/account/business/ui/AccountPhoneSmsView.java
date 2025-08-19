package com.ss.android.ugc.aweme.account.business.ui;

import X.C0VEN;
import X.C0VGF;
import X.C0XNL;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class AccountPhoneSmsView extends ConstraintLayout implements TextWatcher {
    public Map<Integer, View> a;
    public C0VGF b;
    public AccountCountDownView c;
    public View d;

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public final boolean E1() {
        return getCountDownView().LIZIZ();
    }

    public final boolean L1() {
        AccountCountDownView countDownView = getCountDownView();
        if (countDownView != null) {
            return countDownView.e;
        }
        return false;
    }

    public final AccountCountDownView getCountDownView() {
        AccountCountDownView accountCountDownView = this.c;
        if (accountCountDownView == null) {
            return (AccountCountDownView) D1(R.id.e9w);
        }
        return accountCountDownView;
    }

    public final DmtEditText getEditText() {
        return (DmtEditText) D1(R.id.ym9);
    }

    public final void H1() {
        LambdaSubscriber lambdaSubscriber = getCountDownView().d;
        if (lambdaSubscriber != null) {
            lambdaSubscriber.dispose();
        }
        AccountCountDownView countDownView = getCountDownView();
        if (countDownView.k > 0) {
            countDownView.l = System.currentTimeMillis();
        }
    }

    public final String getSmsCode() {
        return String.valueOf(((AppCompatEditText) D1(R.id.ym9)).getText());
    }

    public final void setCountdownViewDelegate(AccountCountDownView accountCountDownView) {
        this.c = accountCountDownView;
    }

    public final void setOnSmsCodeWatcher(C0VGF c0vgf) {
        this.b = c0vgf;
    }

    public final void setPhoneNumberIsAvailable(boolean z) {
        getCountDownView().setActionEnabled(z);
    }

    public final void setActionClickListener(View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        getCountDownView().setActionClickListener(clickListener);
    }

    public final void setCountdownViewHint(String hint) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        getCountDownView().setCountDownHint(hint);
    }

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        View viewD1 = D1(R.id.dtd);
        if (viewD1 != null) {
            int i = 0;
            if (String.valueOf(editable).length() <= 0 || !D1(R.id.ym9).hasFocus()) {
                i = 8;
            }
            viewD1.setVisibility(i);
        }
        C0VGF c0vgf = this.b;
        if (c0vgf != null) {
            c0vgf.LIZ(String.valueOf(editable));
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountPhoneSmsView", "com_ss_android_ugc_aweme_account_business_ui_AccountPhoneSmsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setCountdownView(AccountCountDownView accountCountDownView) {
        ViewGroup viewGroup;
        if (accountCountDownView == null) {
            return;
        }
        ViewParent parent = accountCountDownView.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, accountCountDownView);
        }
        this.c = accountCountDownView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) D1(R.id.e9x));
        ((ViewGroup) D1(R.id.e9x)).addView(accountCountDownView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountPhoneSmsView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        I1(context, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountPhoneSmsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        I1(context, attributeSet);
    }

    public void I1(Context context, AttributeSet attributeSet) {
        EditText editText;
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d03d2, this);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.root_view);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040c70});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040180, R.attr.__res_0x7f0402a7, R.attr.__res_0x7f04099b, R.attr.__res_0x7f040da8});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes2.getBoolean(3, false)) {
            ViewExtensionFunctionsKt.setBold((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ym9), true, false);
        }
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes2.getDimensionPixelSize(1, -1));
        if (numValueOf.intValue() > 0) {
            int iIntValue = numValueOf.intValue();
            View view = this.d;
            if (view != null) {
                view.setBackground(null);
            }
            View view2 = this.d;
            if (view2 != null) {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{typedArrayObtainStyledAttributes2.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#07161823")), typedArrayObtainStyledAttributes2.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#07161823"))});
                gradientDrawable.setCornerRadius(iIntValue);
                view2.setBackground(gradientDrawable);
            }
        }
        ((TextView) D1(R.id.ym9)).addTextChangedListener(this);
        ((TextView) D1(R.id.ym9)).setFilters(new InputFilter[]{new InputFilter.LengthFilter(4)});
        D1(R.id.ym9).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.04sP
            /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
            @Override // android.view.View.OnFocusChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onFocusChange(android.view.View r4, boolean r5) {
                /*
                    r3 = this;
                    com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView r1 = r3.a
                    r0 = 2131369184(0x7f0a1ce0, float:1.835834E38)
                    android.view.View r2 = r1.D1(r0)
                    if (r2 == 0) goto L28
                    if (r5 == 0) goto L29
                    com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView r1 = r3.a
                    r0 = 2131402975(0x7f0aa0df, float:1.8426875E38)
                    android.view.View r0 = r1.D1(r0)
                    androidx.appcompat.widget.AppCompatEditText r0 = (androidx.appcompat.widget.AppCompatEditText) r0
                    android.text.Editable r0 = r0.getText()
                    r1 = 0
                    if (r0 == 0) goto L29
                    int r0 = r0.length()
                    if (r0 <= 0) goto L29
                L25:
                    r2.setVisibility(r1)
                L28:
                    return
                L29:
                    r1 = 8
                    goto L25
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewOnFocusChangeListenerC1277004sP.onFocusChange(android.view.View, boolean):void");
            }
        });
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        if (dimensionPixelSize > 0) {
            float f = dimensionPixelSize;
            ((TextView) D1(R.id.ym9)).setTextSize(0, f);
            ((AppCompatTextView) D1(R.id.e9m)).setTextSize(0, f);
            ((AppCompatTextView) D1(R.id.u4)).setTextSize(0, f);
        }
        View viewD1 = D1(R.id.dtd);
        if (viewD1 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewD1, new ACListenerS40S0100000_2(this, 1332));
        }
        typedArrayObtainStyledAttributes.recycle();
        typedArrayObtainStyledAttributes2.recycle();
        Integer num = C0VEN.LIZIZ.LJIIIIZZ(context).LIZIZ;
        if (num != null) {
            int iIntValue2 = num.intValue();
            if (Build.VERSION.SDK_INT >= 29 && (editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ym9)) != null) {
                editText.setTextCursorDrawable(ContextCompat.getDrawable(context, iIntValue2));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountPhoneSmsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        I1(context, attributeSet);
    }

    public final void P1(int i, int i2, LifecycleOwner lifeCycleOwner, LifecycleOwner lifecycleOwner, Function0 function0) {
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        D1(R.id.ym9).requestFocus();
        KeyboardUtils.openKeyboardImplicit(D1(R.id.ym9));
        getCountDownView().LIZJ(i2, i, lifeCycleOwner, lifecycleOwner, function0);
    }

    public static void Q1(AccountPhoneSmsView accountPhoneSmsView, LifecycleOwner lifecycleOwner, LifecycleOwner lifecycleOwner2, int i, int i2, Function0 function0, int i3) {
        int i4 = i2;
        LifecycleOwner lifecycleOwner3 = lifecycleOwner2;
        AFLambdaS317S0000000_19 aFLambdaS317S0000000_19 = function0;
        int i5 = i;
        if ((i3 & 2) != 0) {
            lifecycleOwner3 = null;
        }
        if ((i3 & 4) != 0) {
            i5 = AccountCountDownView.n;
        }
        if ((i3 & 8) != 0) {
            i4 = -1;
        }
        if ((i3 & 16) != 0) {
            aFLambdaS317S0000000_19 = AFLambdaS317S0000000_19.get$arr$(265);
        }
        accountPhoneSmsView.P1(i5, i4, lifecycleOwner, lifecycleOwner3, aFLambdaS317S0000000_19);
    }
}
