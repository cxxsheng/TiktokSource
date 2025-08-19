package com.ss.android.ugc.aweme.compliance.protection.widgets;

import X.C0K4G;
import X.C0V3H;
import X.C0XNL;
import X.C2282871EHa;
import X.C2282891EHc;
import X.C2282901EHd;
import X.InterfaceC1448105eu;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Transformations;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS271S0300000_49;
import kotlin.jvm.internal.ALambdaS51S0010000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;

/* loaded from: classes46.dex */
public final class TeenRoundRectEditText extends ConstraintLayout implements TextWatcher {
    public InterfaceC1448105eu a;
    public EditText b;
    public final C2282871EHa<C2282891EHc> c;

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public final View getEditText() {
        return this.b;
    }

    public final void setOnTextWatcher(InterfaceC1448105eu interfaceC1448105eu) {
        this.a = interfaceC1448105eu;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String string;
        this.c.LIZ(new ALambdaS933S0100000_49(editable, 152));
        InterfaceC1448105eu interfaceC1448105eu = this.a;
        if (interfaceC1448105eu != null) {
            if (editable != null) {
                string = editable.toString();
            } else {
                string = null;
            }
            interfaceC1448105eu.LIZ(string);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.wid.TeenRoundRectEditText", "com_ss_android_ugc_aweme_compliance_protection_widgets_TeenRoundRectEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TeenRoundRectEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenRoundRectEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0a7c, this);
        this.c = new C2282871EHa<>(new C2282891EHc(0));
    }

    public final void D1(Fragment fragment, C2282891EHc uiState, Function1<?, Unit> intentHandler) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(intentHandler, "intentHandler");
        this.c.LIZ(new ALambdaS933S0100000_49(uiState, 153));
        EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s4p);
        this.b = editText;
        if (editText != null) {
            editText.addTextChangedListener(this);
            editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(4)});
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(editText, 1816));
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ss.android.ugc.aweme.compliance.protection.widgets.TeenRoundRectEditText$init$2$2
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.a.c.LIZ(new ALambdaS51S0010000_49(z, 0));
                }
            });
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s4q);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fg__res_0x7f0a27d6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s4r);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fha);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s4s);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fhb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s4t);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fhc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        Pair[] pairArr = {new Pair(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new C2282901EHd(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2)), new Pair(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new C2282901EHd(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4)), new Pair(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new C2282901EHd(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6)), new Pair(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, new C2282901EHd(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8))};
        C2282871EHa<C2282891EHc> c2282871EHa = this.c;
        TeenRoundRectEditText$init$3$1 property = new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.compliance.protection.widgets.TeenRoundRectEditText$init$3$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2282891EHc) obj).LIZ;
            }
        };
        c2282871EHa.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        Transformations.distinctUntilChanged(Transformations.map(c2282871EHa.LIZ, new ALambdaS933S0100000_49(property, (KProperty1<C0V3H, Object>) 154))).observe(fragment, new C0K4G(new ALambdaS271S0300000_49(pairArr, (Pair<TextView, C2282901EHd>[]) this, (TeenRoundRectEditText) fragment, (Fragment) 10)));
    }
}
