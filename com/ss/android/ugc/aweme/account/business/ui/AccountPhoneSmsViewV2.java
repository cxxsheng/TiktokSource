package com.ss.android.ugc.aweme.account.business.ui;

import X.C0VGM;
import X.C0VGN;
import X.C0XNL;
import X.C1EHZ;
import X.C507350JoI;
import X.C796060V4n;
import X.InterfaceC799830VJa;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import defpackage.v2;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS29S0010000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes13.dex */
public final class AccountPhoneSmsViewV2 extends AccountPhoneSmsView implements InterfaceC799830VJa {
    public final C1EHZ<C0VGM> e;
    public EditText f;

    @Override // com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView
    public void setCountdownView(AccountCountDownView accountCountDownView) {
    }

    public final void V1(boolean z) {
        if (z) {
            EditText editText = this.f;
            if (editText != null) {
                editText.requestFocus();
            }
            KeyboardUtils.openKeyboardImplicit(this.f);
            return;
        }
        EditText editText2 = this.f;
        if (editText2 != null) {
            editText2.clearFocus();
        }
        KeyboardUtils.dismissKeyboard(this.f);
    }

    @Override // com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountPhoneSmsViewV2", "com_ss_android_ugc_aweme_account_business_ui_AccountPhoneSmsViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AccountPhoneSmsViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView
    public final void I1(Context context, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d03d3, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountPhoneSmsViewV2(Context context, AttributeSet attributeSet, int i) {
        ConstraintLayout.LayoutParams layoutParams;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0403bd, R.attr.__res_0x7f040956}, 0, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(1, false)) {
            Integer[] numArr = {Integer.valueOf(R.id.wjr), Integer.valueOf(R.id.wjs), Integer.valueOf(R.id.wjt), Integer.valueOf(R.id.wju)};
            int i2 = 0;
            do {
                ViewGroup.LayoutParams layoutParams2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, numArr[i2].intValue()).getLayoutParams();
                if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                    layoutParams.dimensionRatio = null;
                }
                i2++;
            } while (i2 < 4);
        }
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            float dimension = typedArrayObtainStyledAttributes.getDimension(0, TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            Integer[] numArr2 = {Integer.valueOf(R.id.ym__res_0x7f0aa0e0), Integer.valueOf(R.id.ym_), Integer.valueOf(R.id.ym__res_0x7f0aa0e2), Integer.valueOf(R.id.ym__res_0x7f0aa0e3)};
            int i3 = 0;
            do {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, numArr2[i3].intValue())).setTextSize(0, dimension);
                i3++;
            } while (i3 < 4);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.e = new C1EHZ<>(new C0VGM(0));
    }

    public final void T1(Fragment fragment, C0VGM uiState, Function1<?, Unit> intentHandler) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(intentHandler, "intentHandler");
        this.e.LIZLLL(new ALambdaS903S0100000_19(uiState, 356));
        EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ym9);
        this.f = editText;
        editText.addTextChangedListener(this);
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(4)});
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(editText, 1333));
        C796060V4n c796060V4n = new C796060V4n();
        c796060V4n.a = new ALambdaS903S0100000_19(this, 358);
        editText.addTextChangedListener(c796060V4n);
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsViewV2$init$2$3
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.e.LIZLLL(new ALambdaS29S0010000_19(z, 9));
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ym__res_0x7f0aa0e0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fg__res_0x7f0a27d6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ym_);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fha);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ym__res_0x7f0aa0e2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fhb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ym__res_0x7f0aa0e3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fhc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        Pair[] pairArr = {new Pair(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new C0VGN(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2)), new Pair(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new C0VGN(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4)), new Pair(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new C0VGN(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6)), new Pair(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, new C0VGN(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8))};
        this.e.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsViewV2$init$3$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0VGM) obj).LIZ;
            }
        }).observe(fragment, new C507350JoI(new ALambdaS903S0100000_19(pairArr, (Pair<TextView, C0VGN>[]) 359)));
        this.e.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsViewV2$init$3$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0VGM) obj).LIZIZ);
            }
        }).observe(fragment, new C507350JoI(new ALambdaS492S0200000_19(pairArr, (Pair<TextView, C0VGN>[]) this, (AccountPhoneSmsViewV2) 66)));
    }
}
