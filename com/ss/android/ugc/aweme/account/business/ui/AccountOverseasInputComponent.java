package com.ss.android.ugc.aweme.account.business.ui;

import X.C03G5;
import X.C0V6J;
import X.C0VGK;
import X.C0XNL;
import X.C1EHZ;
import X.C796060V4n;
import X.InterfaceC799830VJa;
import android.content.Context;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.ui.button.TextClearButton;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS29S0010000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes13.dex */
public final class AccountOverseasInputComponent extends ConstraintLayout implements InterfaceC799830VJa<C0VGK, C0V6J> {
    public final C1EHZ<C0VGK> a;
    public final DmtEditText b;
    public final TextClearButton c;

    public final TextClearButton getClear() {
        return this.c;
    }

    public final DmtEditText getInputView() {
        return this.b;
    }

    public final C1EHZ<C0VGK> getUiStateDiffer() {
        return this.a;
    }

    public final String getInputText() {
        return String.valueOf(this.b.getText());
    }

    public final void E1() {
        String str;
        C0VGK c0vgk;
        C0VGK c0vgk2 = (C0VGK) this.a.LIZ();
        if (c0vgk2 != null) {
            str = c0vgk2.LIZ;
        } else {
            str = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str) && (c0vgk = (C0VGK) this.a.LIZ()) != null && c0vgk.LIZLLL) {
            ViewExtensionsKt.LJIIIIZZ(this.c);
        } else {
            ViewExtensionsKt.makeGone(this.c);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountOverseasInputComponent", "com_ss_android_ugc_aweme_account_business_ui_AccountOverseasInputComponent_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AccountOverseasInputComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountOverseasInputComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d03e6, this);
        this.a = new C1EHZ<>(new C0VGK("", null, 0, 0, 62));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lyt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (DmtEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dur);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (TextClearButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    public final void D1(Fragment fragment, C0VGK uiState, Function1<? super C0V6J, Unit> intentHandler) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(intentHandler, "intentHandler");
        DmtEditText dmtEditText = this.b;
        dmtEditText.setHint(uiState.LIZIZ);
        dmtEditText.setInputType(uiState.LIZJ);
        if (uiState.LJ > 0) {
            dmtEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(uiState.LJ)});
        }
        C796060V4n c796060V4n = new C796060V4n();
        c796060V4n.a = new ALambdaS492S0200000_19((Function1) intentHandler, (Function1<? super C0V6J, Unit>) this, (AccountOverseasInputComponent) 64);
        dmtEditText.addTextChangedListener(c796060V4n);
        dmtEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountOverseasInputComponent$init$1$2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.getUiStateDiffer().LIZLLL(new ALambdaS29S0010000_19(z, 6));
            }
        });
        this.a.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountOverseasInputComponent$init$1$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0VGK) obj).LIZ;
            }
        }).observe(fragment, new C03G5(new ALambdaS886S0100000_2(dmtEditText, 164)));
        this.a.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountOverseasInputComponent$init$1$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0VGK) obj).LJFF;
            }
        }).observe(fragment, new C03G5(new ALambdaS903S0100000_19(this, 344)));
        TextClearButton textClearButton = this.c;
        this.a.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountOverseasInputComponent$init$2$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0VGK) obj).LIZ;
            }
        }).observe(fragment, new C03G5(new ALambdaS903S0100000_19(this, 345)));
        this.a.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountOverseasInputComponent$init$2$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0VGK) obj).LIZLLL);
            }
        }).observe(fragment, new C03G5(new ALambdaS903S0100000_19(this, 346)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textClearButton, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountOverseasInputComponent$init$2$5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AccountOverseasInputComponent$init$2$5.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AccountOverseasInputComponent$init$2$5 accountOverseasInputComponent$init$2$5, View view) {
                String simpleName;
                accountOverseasInputComponent$init$2$5.a.getUiStateDiffer().LIZLLL(AFLambdaS377S0000000_19.get$arr$(242));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(accountOverseasInputComponent$init$2$5.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountOverseasInputComponent$init$2$5", "com_ss_android_ugc_aweme_account_business_ui_AccountOverseasInputComponent$init$2$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.a.LIZLLL(new ALambdaS903S0100000_19(uiState, 347));
    }
}
