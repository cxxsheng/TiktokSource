package com.ss.android.ugc.aweme.compliance.protection.widgets.phone_number;

import X.C0XNL;
import X.C1452905fg;
import X.C1453605fn;
import X.C1453705fo;
import X.InterfaceC1453105fi;
import X.InterfaceC1453305fk;
import X.InterfaceC1453405fl;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.model.CountryCode;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes23.dex */
public final class TeenPhoneNumberInputView extends ConstraintLayout implements TextWatcher, InterfaceC1453405fl, InputFilter {
    public final PhoneNumberUtil.PhoneNumber a;
    public InterfaceC1453105fi b;
    public View.OnClickListener c;
    public View.OnClickListener d;
    public TextWatcher e;
    public final Lazy f;

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public final void setOnPhoneNumberChangedListener(InterfaceC1453305fk interfaceC1453305fk) {
    }

    public final DmtEditText getEditText() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_j_res_0x7f0a7f0c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (DmtEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final TeenChooseCountryDialog getTeenChooseCountryDialog() {
        return (TeenChooseCountryDialog) this.f.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D1() {
        C1453605fn c1453605fn;
        if (this.e != null) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_j_res_0x7f0a7f0c)).removeTextChangedListener(this.e);
        }
        if (this.a.getCountryCode() == 86) {
            C1453705fo c1453705fo = new C1453705fo();
            c1453705fo.b = false;
            c1453605fn = c1453705fo;
        } else {
            c1453605fn = new C1453605fn();
        }
        this.e = c1453605fn;
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_j_res_0x7f0a7f0c)).removeTextChangedListener(this);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_j_res_0x7f0a7f0c)).addTextChangedListener(this.e);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_j_res_0x7f0a7f0c)).addTextChangedListener(this);
    }

    public final void setPhoneNumberWatcher(InterfaceC1453105fi interfaceC1453105fi) {
        this.b = interfaceC1453105fi;
    }

    public final void setClearClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c = listener;
    }

    public final void setCountryCodeClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d = listener;
    }

    private final void setPhoneNumber(PhoneNumberUtil.PhoneNumber phoneNumber) {
        int length;
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_j_res_0x7f0a7f0c)).setText(PhoneNumberUtil.LIZ(new StringBuilder(String.valueOf(phoneNumber.getNationalNumber()))));
        EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_j_res_0x7f0a7f0c);
        Editable text = ((AppCompatEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_j_res_0x7f0a7f0c)).getText();
        if (text != null) {
            length = text.length();
        } else {
            length = 0;
        }
        editText.setSelection(length);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.wid.pho54.tee72", "com_ss_android_ugc_aweme_compliance_protection_widgets_phone_number_TeenPhoneNumberInputView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1453405fl
    public final void LJJLIIIJILLIZJL(CountryCode countryCode) {
        boolean z;
        InterfaceC1453105fi interfaceC1453105fi;
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        if (this.a.getCountryCode() != countryCode.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        this.a.setCountryCode(countryCode.LIZIZ());
        PhoneNumberUtil.PhoneNumber phoneNumber = this.a;
        phoneNumber.setCountryIso(phoneNumber.getCountryIso());
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_m_res_0x7f0a262b)).setText(countryCode.LIZLLL);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_m_res_0x7f0a262b);
        if (textView != null) {
            C1452905fg.LIZ(textView);
        }
        D1();
        if (z && (interfaceC1453105fi = this.b) != null) {
            interfaceC1453105fi.LIZ(this.a, 1);
        }
    }

    public final void setFixCountryCode(CountryCode countryCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_m_res_0x7f0a262b)).setText(countryCode.LIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_m_res_0x7f0a262b), null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_m_res_0x7f0a262b).setContentDescription(((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_m_res_0x7f0a262b)).getText());
        ViewCompat.setAccessibilityDelegate(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_m_res_0x7f0a262b), new AccessibilityDelegateCompat() { // from class: X.05AT
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                host.setClickable(false);
                if (Build.VERSION.SDK_INT >= 28) {
                    host.setScreenReaderFocusable(true);
                }
            }
        });
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_k_res_0x7f0a7f0d)).setVisibility(8);
        UIUtils uIUtils = UIUtils.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iDip2Px = (int) uIUtils.dip2Px(context, 12.0f);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_m_res_0x7f0a262b)).setPadding(iDip2Px, 0, iDip2Px, 0);
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int i;
        String string;
        String strReplace$default;
        String string2;
        String str = "";
        try {
            PhoneNumberUtil.PhoneNumber phoneNumber = this.a;
            if (editable == null || (string = editable.toString()) == null) {
                string = "";
            }
            phoneNumber.setRawInput(string);
            if (editable == null || (string2 = editable.toString()) == null || (strReplace$default = StringsKt__StringsJVMKt.replace$default(string2, " ", "", false, 4, (Object) null)) == null) {
                strReplace$default = "";
            }
            if (strReplace$default.length() > 0) {
                this.a.setNationalNumber(Long.parseLong(strReplace$default));
            } else {
                this.a.setNationalNumber(0L);
            }
            str = strReplace$default;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.wid.pho54.tee72", "aftecha1", "java/lang/NumberFormatException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "teen_phone_number_input_view");
            this.a.setNationalNumber(0L);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_d_res_0x7f0a7f06);
        if (str.length() > 0 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_j_res_0x7f0a7f0c).hasFocus()) {
            i = 0;
        } else {
            i = 8;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        InterfaceC1453105fi interfaceC1453105fi = this.b;
        if (interfaceC1453105fi != null) {
            interfaceC1453105fi.LIZ(this.a, 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TeenPhoneNumberInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenPhoneNumberInputView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        PhoneNumberUtil.PhoneNumber phoneNumber = new PhoneNumberUtil.PhoneNumber();
        this.a = phoneNumber;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS527S0200000_2(context, this, 33));
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0a7b, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040180, R.attr.__res_0x7f0402a7, R.attr.__res_0x7f04099b, R.attr.__res_0x7f040da8});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            ViewExtensionFunctionsKt.setBold((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_m_res_0x7f0a262b), true, false);
            ViewExtensionFunctionsKt.setBold((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_j_res_0x7f0a7f0c), true, false);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_j_res_0x7f0a7f0c)).getHint();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_d_res_0x7f0a7f06), new ACListenerS40S0100000_2(this, 1818));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_m_res_0x7f0a262b);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('+');
        sb.append(phoneNumber.getCountryCode());
        textView.setText(StringBuilderCache.release(sb));
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_k_res_0x7f0a7f0d).getVisibility() == 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_m_res_0x7f0a262b);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            C1452905fg.LIZ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        D1();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_m_res_0x7f0a262b), new ACListenerS40S0100000_2(this, 1819));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_k_res_0x7f0a7f0d), new ACListenerS40S0100000_2(this, 1820));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_j_res_0x7f0a7f0c).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.05fh
            /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
            @Override // android.view.View.OnFocusChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onFocusChange(android.view.View r4, boolean r5) {
                /*
                    r3 = this;
                    com.ss.android.ugc.aweme.compliance.protection.widgets.phone_number.TeenPhoneNumberInputView r1 = r3.a
                    r0 = 2131394310(0x7f0a7f06, float:1.84093E38)
                    android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
                    if (r5 == 0) goto L27
                    com.ss.android.ugc.aweme.compliance.protection.widgets.phone_number.TeenPhoneNumberInputView r1 = r3.a
                    r0 = 2131394316(0x7f0a7f0c, float:1.8409313E38)
                    android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
                    androidx.appcompat.widget.AppCompatEditText r0 = (androidx.appcompat.widget.AppCompatEditText) r0
                    android.text.Editable r0 = r0.getText()
                    r1 = 0
                    if (r0 == 0) goto L27
                    int r0 = r0.length()
                    if (r0 <= 0) goto L27
                L23:
                    r2.setVisibility(r1)
                    return
                L27:
                    r1 = 8
                    goto L23
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewOnFocusChangeListenerC1453005fh.onFocusChange(android.view.View, boolean):void");
            }
        });
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_j_res_0x7f0a7f0c)).setFilters(new InputFilter[]{this});
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_j_res_0x7f0a7f0c);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setOnKeyListener(new View.OnKeyListener() { // from class: X.058S
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                    AppCompatEditText appCompatEditText;
                    Editable text;
                    if (i2 == 67 && keyEvent != null && keyEvent.getAction() == 0 && (appCompatEditText = (AppCompatEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.s_j_res_0x7f0a7f0c)) != null && (text = appCompatEditText.getText()) != null && text.length() != 0) {
                        this.a.getClass();
                    }
                    return false;
                }
            });
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
        if (dimensionPixelSize > 0) {
            float f = dimensionPixelSize;
            ((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_m_res_0x7f0a262b)).setTextSize(0, f);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_j_res_0x7f0a7f0c)).setTextSize(0, f);
        }
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1));
        if (numValueOf.intValue() > 0) {
            int iIntValue = numValueOf.intValue();
            View rootView = getRootView();
            if (rootView != null) {
                rootView.setBackground(null);
            }
            View rootView2 = getRootView();
            if (rootView2 != null) {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{typedArrayObtainStyledAttributes.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#07161823")), typedArrayObtainStyledAttributes.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#07161823"))});
                gradientDrawable.setCornerRadius(iIntValue);
                rootView2.setBackground(gradientDrawable);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        CountryCode countryCode = CountryCode.LJ;
        setFixCountryCode(CountryCode.LJ);
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        int length;
        if (spanned == null || charSequence == null) {
            return null;
        }
        if (this.a.getCountryCode() == 86) {
            length = 13;
            if (charSequence.length() > 13) {
                String strReplace$default = StringsKt__StringsJVMKt.replace$default(charSequence.toString(), " ", "", false, 4, (Object) null);
                if (strReplace$default == null) {
                    strReplace$default = "";
                }
                if (strReplace$default.length() <= 11) {
                    length = charSequence.length();
                }
            }
        } else {
            length = 100;
        }
        int length2 = length - (spanned.length() - (i4 - i3));
        if (length2 <= 0) {
            return "";
        }
        if (length2 >= i2 - i) {
            return null;
        }
        int i5 = length2 + i;
        if (Character.isHighSurrogate(charSequence.charAt(i5 - 1)) && i5 - 1 == i) {
            return "";
        }
        return charSequence.subSequence(i, i5);
    }
}
