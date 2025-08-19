package com.ss.android.ugc.aweme.account.business.ui;

import X.AbstractC797710VAw;
import X.C0VB0;
import X.C0XNL;
import X.C1EHZ;
import X.C507380JoL;
import X.C797660VAr;
import X.C797730VAy;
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
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes13.dex */
public final class AccountSmsPasswordTabComponent extends ConstraintLayout implements InterfaceC799830VJa<C797660VAr, AbstractC797710VAw> {
    public DuxTextView a;
    public DuxTextView b;
    public final C1EHZ<C797660VAr> c;

    public final C1EHZ<C797660VAr> getUiStateDiffer() {
        return this.c;
    }

    public final void setTabClickable(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountSmsPasswordTabComponent", "com_ss_android_ugc_aweme_account_business_ui_AccountSmsPasswordTabComponent_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AccountSmsPasswordTabComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void D1(DuxTextView duxTextView, boolean z) {
        int i;
        Context context = duxTextView.getContext();
        if (z) {
            i = R.color.TextReverse;
        } else {
            i = R.color.__res_0x7f060192;
        }
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountSmsPasswordTabComponent(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0368, this, true);
        this.c = new C1EHZ<>(new C797660VAr(0));
    }

    public final void E1(Fragment fragment, C797660VAr uiState, final Function1<? super AbstractC797710VAw, Unit> intentHandler) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(intentHandler, "intentHandler");
        this.c.LIZLLL(new ALambdaS903S0100000_19(uiState, 370));
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ynj);
        DuxTextView duxTextView2 = null;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountSmsPasswordTabComponent$init$2$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AccountSmsPasswordTabComponent$init$2$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AccountSmsPasswordTabComponent$init$2$1 accountSmsPasswordTabComponent$init$2$1, View view) {
                    C797660VAr c797660VAr;
                    String simpleName;
                    C797660VAr c797660VAr2 = (C797660VAr) accountSmsPasswordTabComponent$init$2$1.a.getUiStateDiffer().LIZ();
                    if ((c797660VAr2 == null || c797660VAr2.LIZ != 0) && (c797660VAr = (C797660VAr) accountSmsPasswordTabComponent$init$2$1.a.getUiStateDiffer().LIZ()) != null && c797660VAr.LIZIZ) {
                        accountSmsPasswordTabComponent$init$2$1.a.getUiStateDiffer().LIZLLL(AFLambdaS377S0000000_19.get$arr$(249));
                        intentHandler.invoke(C0VB0.LIZ);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(accountSmsPasswordTabComponent$init$2$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountSmsPasswordTabComponent$init$2$1", "com_ss_android_ugc_aweme_account_business_ui_AccountSmsPasswordTabComponent$init$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        } else {
            duxTextView = null;
        }
        this.b = duxTextView;
        DuxTextView duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s42);
        if (duxTextView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountSmsPasswordTabComponent$init$3$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AccountSmsPasswordTabComponent$init$3$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AccountSmsPasswordTabComponent$init$3$1 accountSmsPasswordTabComponent$init$3$1, View view) {
                    C797660VAr c797660VAr;
                    String simpleName;
                    C797660VAr c797660VAr2 = (C797660VAr) accountSmsPasswordTabComponent$init$3$1.a.getUiStateDiffer().LIZ();
                    if ((c797660VAr2 == null || c797660VAr2.LIZ != 1) && (c797660VAr = (C797660VAr) accountSmsPasswordTabComponent$init$3$1.a.getUiStateDiffer().LIZ()) != null && c797660VAr.LIZIZ) {
                        accountSmsPasswordTabComponent$init$3$1.a.getUiStateDiffer().LIZLLL(AFLambdaS377S0000000_19.get$arr$(250));
                        intentHandler.invoke(C797730VAy.LIZ);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(accountSmsPasswordTabComponent$init$3$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountSmsPasswordTabComponent$init$3$1", "com_ss_android_ugc_aweme_account_business_ui_AccountSmsPasswordTabComponent$init$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            duxTextView2 = duxTextView3;
        }
        this.a = duxTextView2;
        this.c.LIZIZ(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountSmsPasswordTabComponent$init$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C797660VAr) obj).LIZ);
            }
        }).observe(fragment, new C507380JoL(new ALambdaS903S0100000_19(this, 371)));
    }
}
