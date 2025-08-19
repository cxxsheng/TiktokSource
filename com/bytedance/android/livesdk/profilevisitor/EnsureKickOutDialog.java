package com.bytedance.android.livesdk.profilevisitor;

import X.C07I9;
import X.C0XNL;
import X.C1261570ipE;
import X.C1478810oTc;
import X.C1486070ofK;
import X.C1EOK;
import X.C2283401EJb;
import X.C818860VxZ;
import X.InterfaceC2283411EJc;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.roommanage.LiveRoomManageAppLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes34.dex */
public class EnsureKickOutDialog extends Dialog implements View.OnClickListener, InterfaceC2283411EJc {
    public String mAnchorId;
    public C2283401EJb mBannedPresenter;
    public TextView mCancel;
    public Context mContext;
    public TextView mKickOut;
    public long mRoomId;
    public String mSecUserId;
    public String mUserId;

    public void com_bytedance_android_livesdk_profilevisitor_EnsureKickOutDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_profilevisitor_EnsureKickOutDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_profilevisitor_EnsureKickOutDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_profilevisitor_EnsureKickOutDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_profilevisitor_EnsureKickOutDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // X.InterfaceC2283411EJc
    public void hideLoading() {
    }

    @Override // X.InterfaceC2283411EJc
    public void onBannedListResponse(C1EOK c1eok, Exception exc) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_profilevisitor_EnsureKickOutDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_profilevisitor_EnsureKickOutDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_profilevisitor_EnsureKickOutDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // X.InterfaceC2283411EJc
    public void showLoading() {
    }

    private void handleKickOut() {
        if (!NetworkUtils.isNetworkAvailable(this.mContext)) {
            C1478810oTc.LIZ(this.mContext, R.string.__res_0x7f11947c);
        } else {
            this.mBannedPresenter.LIZIZ(this.mRoomId, this.mUserId, this.mSecUserId, true);
        }
    }

    private void initDialog() {
        this.mCancel = (TextView) findViewById(R.id._1um_res_0x7f0ab501);
        this.mKickOut = (TextView) findViewById(R.id._2i__res_0x7f0ab981);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mCancel, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mKickOut, this);
        C2283401EJb c2283401EJb = new C2283401EJb();
        this.mBannedPresenter = c2283401EJb;
        c2283401EJb.a = this;
    }

    private boolean isAnchor() {
        if (UserIdCompat.CC.isValidUid(this.mAnchorId) && UserIdCompat.CC.compareEqual(this.mAnchorId, ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().getCurrentUserIdStr())) {
            return true;
        }
        return false;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_profilevisitor_EnsureKickOutDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_profilevisitor_EnsureKickOutDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(EnsureKickOutDialog ensureKickOutDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(ensureKickOutDialog, false);
        }
        ensureKickOutDialog.com_bytedance_android_livesdk_profilevisitor_EnsureKickOutDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_profilevisitor_EnsureKickOutDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(EnsureKickOutDialog ensureKickOutDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(ensureKickOutDialog, true);
        }
        ensureKickOutDialog.com_bytedance_android_livesdk_profilevisitor_EnsureKickOutDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_profilevisitor_EnsureKickOutDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(EnsureKickOutDialog ensureKickOutDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(ensureKickOutDialog, false);
        }
        ensureKickOutDialog.com_bytedance_android_livesdk_profilevisitor_EnsureKickOutDialog__onStop$___twin___();
    }

    @Override // X.InterfaceC2283411EJc
    public void onBannedSuccess(boolean z) {
        if (isShowing()) {
            dismiss();
            RxBus.LIZJ().LIZ(new C07I9());
        }
        RxBus rxBusLIZJ = RxBus.LIZJ();
        final boolean z2 = true;
        final String str = this.mUserId;
        rxBusLIZJ.LIZ(new Object(z2, str) { // from class: X.07I8
        });
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d39e1, (ViewGroup) null));
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
            window.setLayout(-2, -2);
        }
        initDialog();
    }

    public void com_bytedance_android_livesdk_profilevisitor_EnsureKickOutDialog__onClick$___twin___(View view) {
        int id = view.getId();
        if (id == R.id._2i__res_0x7f0ab981) {
            handleKickOut();
            if (isShowing()) {
                dismiss();
            }
            LiveRoomManageAppLogger.LJIJI(this.mUserId, "yes", isAnchor());
            return;
        }
        if (id != R.id._1um_res_0x7f0ab501) {
            return;
        }
        LiveRoomManageAppLogger.LJIJI(this.mUserId, "no", isAnchor());
        if (isShowing()) {
            dismiss();
        }
        RxBus.LIZJ().LIZ(new C07I9());
    }

    public static void com_bytedance_android_livesdk_profilevisitor_EnsureKickOutDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(EnsureKickOutDialog ensureKickOutDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_profilevisitor_EnsureKickOutDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ensureKickOutDialog, view);
        } else {
            OperateMonitor.onClick(view, ensureKickOutDialog.getClass().getName());
            com_bytedance_android_livesdk_profilevisitor_EnsureKickOutDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ensureKickOutDialog, view);
        }
    }

    @Override // X.InterfaceC2283411EJc
    public void onBannedFailed(boolean z, Exception exc) {
        ExceptionUtils.handleException(getContext(), exc);
        if (isShowing()) {
            dismiss();
            RxBus.LIZJ().LIZ(new C07I9());
        }
    }

    public static void com_bytedance_android_livesdk_profilevisitor_EnsureKickOutDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(EnsureKickOutDialog ensureKickOutDialog, View view) {
        String simpleName;
        ensureKickOutDialog.com_bytedance_android_livesdk_profilevisitor_EnsureKickOutDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(ensureKickOutDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.pro26.EnsureKickOutDialog", "com_bytedance_android_livesdk_profilevisitor_EnsureKickOutDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public EnsureKickOutDialog(Context context, long j, String str, String str2, String str3) {
        super(context, R.style.__res_0x7f120bef);
        this.mContext = context;
        this.mRoomId = j;
        this.mAnchorId = str;
        this.mUserId = str2;
        this.mSecUserId = str3;
    }
}
