package com.ss.android.ugc.aweme.account.business.ui;

import X.AbstractC797720VAx;
import X.C0BJJ;
import X.C0VGH;
import X.C0VJS;
import X.C0XNL;
import X.C1EHZ;
import X.C796060V4n;
import X.InterfaceC799830VJa;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.ui.button.TextClearButton;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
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
public final class AccountEmailInputComponent extends ConstraintLayout implements InterfaceC799830VJa<C0VGH, AbstractC797720VAx> {
    public final C1EHZ<C0VGH> a;
    public final DmtEditText b;
    public final TextClearButton c;

    public final TextClearButton getClear() {
        return this.c;
    }

    public final DmtEditText getEmailInputView() {
        return this.b;
    }

    public final C1EHZ<C0VGH> getUiStateDiffer() {
        return this.a;
    }

    public final boolean E1() {
        DmtEditText dmtEditText;
        DmtEditText dmtEditText2 = this.b;
        if (dmtEditText2 != null && dmtEditText2.hasFocus() && (dmtEditText = this.b) != null && C0VJS.LIZLLL(dmtEditText)) {
            return true;
        }
        return false;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountEmailInputComponent", "com_ss_android_ugc_aweme_account_business_ui_AccountEmailInputComponent_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AccountEmailInputComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountEmailInputComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0363, this);
        this.a = new C1EHZ<>(new C0VGH("", 14));
        this.b = (DmtEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hlc);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hk__res_0x7f0a3506);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (TextClearButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void D1(Fragment fragment, C0VGH uiState, Function1<? super AbstractC797720VAx, Unit> intentHandler) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(intentHandler, "intentHandler");
        DmtEditText dmtEditText = this.b;
        if (dmtEditText != null) {
            C796060V4n c796060V4n = new C796060V4n();
            c796060V4n.a = new ALambdaS492S0200000_19(this, (AccountEmailInputComponent) intentHandler, (Function1<? super AbstractC797720VAx, Unit>) 61);
            dmtEditText.addTextChangedListener(c796060V4n);
            dmtEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountEmailInputComponent$init$1$2
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    this.a.getUiStateDiffer().LIZLLL(new ALambdaS29S0010000_19(z, 4));
                }
            });
            this.a.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountEmailInputComponent$init$1$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0VGH) obj).LIZ;
                }
            }).observe(fragment, new C0BJJ(new ALambdaS886S0100000_2(dmtEditText, 163)));
            this.a.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountEmailInputComponent$init$1$5
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0VGH) obj).LIZLLL;
                }
            }).observe(fragment, new C0BJJ(new ALambdaS903S0100000_19(this, 322)));
        }
        this.a.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountEmailInputComponent$init$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C0VGH) obj).LIZJ);
            }
        }).observe(fragment, new C0BJJ(new ALambdaS903S0100000_19(this, 323)));
        TextClearButton textClearButton = this.c;
        this.a.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountEmailInputComponent$init$4$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0VGH) obj).LIZ;
            }
        }).observe(fragment, new C0BJJ(new ALambdaS903S0100000_19(textClearButton, 324)));
        this.a.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountEmailInputComponent$init$4$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0VGH) obj).LIZIZ);
            }
        }).observe(fragment, new C0BJJ(new ALambdaS492S0200000_19(this, textClearButton, 62)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textClearButton, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountEmailInputComponent$init$4$5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AccountEmailInputComponent$init$4$5.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AccountEmailInputComponent$init$4$5 accountEmailInputComponent$init$4$5, View view) {
                String simpleName;
                accountEmailInputComponent$init$4$5.a.getUiStateDiffer().LIZLLL(AFLambdaS377S0000000_19.get$arr$(232));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(accountEmailInputComponent$init$4$5.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountEmailInputComponent$init$4$5", "com_ss_android_ugc_aweme_account_business_ui_AccountEmailInputComponent$init$4$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
