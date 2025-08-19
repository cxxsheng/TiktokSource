package com.ss.android.ugc.aweme.goldbooster.popup.activity;

import X.AbstractC1141970fiK;
import X.C1142530fjE;
import X.C1143210fkK;
import X.C1143310fkU;
import X.InterfaceC1143300fkT;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS56S0100000_19;
import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.BaseBinderDialog;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ActivityPopupDialog extends BaseBinderDialog<C1143210fkK> implements DialogInterface.OnShowListener {
    public static final C1143310fkU Companion = new Object() { // from class: X.0fkU
    };
    public InterfaceC1143300fkT callBack;
    public C1143210fkK data;
    public DialogInterface.OnShowListener outerShowListener;
    public AbstractC1141970fiK<C1143210fkK> viewBinder;

    public final InterfaceC1143300fkT getCallBack() {
        return this.callBack;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.android.ugc.aweme.BaseBinderDialog
    public C1143210fkK getData() {
        return this.data;
    }

    @Override // com.ss.android.ugc.aweme.BaseBinderDialog
    public AbstractC1141970fiK<C1143210fkK> getViewBinder() {
        return this.viewBinder;
    }

    public final void invokeOuterShow() {
        DialogInterface.OnShowListener onShowListener = this.outerShowListener;
        if (onShowListener != null) {
            onShowListener.onShow(this);
        }
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        onCloseClick();
        super.onBackPressed();
    }

    public final void onCloseClick() {
        InterfaceC1143300fkT interfaceC1143300fkT = this.callBack;
        if (interfaceC1143300fkT != null) {
            interfaceC1143300fkT.LIZ(this);
        }
    }

    public final void onConfirmClick() {
        InterfaceC1143300fkT interfaceC1143300fkT = this.callBack;
        if (interfaceC1143300fkT != null) {
            interfaceC1143300fkT.LIZJ(this);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        GoldBoosterKtxKt.LIZ(new ALambdaS856S0100000_25(this, 192));
    }

    public final void onRealDismiss() {
        AbstractC1141970fiK<C1143210fkK> viewBinder = getViewBinder();
        if (viewBinder != null) {
            viewBinder.LIZLLL(this);
        }
        InterfaceC1143300fkT interfaceC1143300fkT = this.callBack;
        if (interfaceC1143300fkT != null) {
            interfaceC1143300fkT.onDismiss(this);
        }
        super.dismiss();
        this.outerShowListener = null;
    }

    public final void setCallBack(InterfaceC1143300fkT interfaceC1143300fkT) {
        this.callBack = interfaceC1143300fkT;
    }

    @Override // com.ss.android.ugc.aweme.BaseBinderDialog
    public void setData(C1143210fkK c1143210fkK) {
        this.data = c1143210fkK;
    }

    @Override // android.app.Dialog
    public void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        this.outerShowListener = onShowListener;
    }

    @Override // com.ss.android.ugc.aweme.BaseBinderDialog
    public void setViewBinder(AbstractC1141970fiK<C1143210fkK> abstractC1141970fiK) {
        this.viewBinder = abstractC1141970fiK;
    }

    public final void updatePopupInfo(C1143210fkK c1143210fkK) {
        setData(c1143210fkK);
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        getViewBinder();
        invokeOuterShow();
        AbstractC1141970fiK<C1143210fkK> viewBinder = getViewBinder();
        if (viewBinder != null) {
            viewBinder.LJ(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.BaseBinderDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View view = view(C1142530fjE.LIZIZ);
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS56S0100000_19(this, 61));
        }
        View view2 = view(C1142530fjE.LIZJ);
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS56S0100000_19(this, 62));
        }
        setCanceledOnTouchOutside(false);
        C1143210fkK data = getData();
        if (data != null && data.LJIILIIL()) {
            View view3 = view(C1142530fjE.LIZ);
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new View.OnClickListener() { // from class: X.04go
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        ViewEventTracker.onViewClick(view4);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view4);
                        } else {
                            OperateMonitor.onClick(view4, ViewOnClickListenerC1205104go.class.getName());
                            LIZ(this, view4);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1205104go viewOnClickListenerC1205104go, View view4) {
                        String simpleName;
                        viewOnClickListenerC1205104go.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1205104go.toString());
                                sb.append(',');
                                if (view4 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view4.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.po.act.ActivityPopupDialog$onCreate$3", "com_ss_android_ugc_aweme_goldbooster_popup_activity_ActivityPopupDialog$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            View view4 = view(C1142530fjE.LJ);
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS40S0100000_2(this, 2285));
            }
        }
        super.setOnShowListener(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityPopupDialog(Activity ctx, C1143210fkK c1143210fkK) {
        super(ctx, R.style.Theme.Translucent.NoTitleBar);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        setData(c1143210fkK);
    }
}
