package com.bytedance.android.livesdk.widget;

import X.C0XNL;
import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes23.dex */
public class GuardDialog extends Dialog implements View.OnClickListener {
    public DialogInterface.OnClickListener cancelListener;
    public View mCancelBtn;
    public View mChargeBtn;
    public TextView mMessageView;
    public DialogInterface.OnClickListener sureListener;

    public void com_bytedance_android_livesdk_widget_GuardDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_widget_GuardDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_GuardDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_widget_GuardDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_widget_GuardDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_widget_GuardDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_widget_GuardDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_widget_GuardDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private void init() {
        setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d398a, (ViewGroup) null));
        this.mMessageView = (TextView) findViewById(R.id.j_t_res_0x7f0a460e);
        this.mChargeBtn = findViewById(R.id.j_u_res_0x7f0a460f);
        this.mCancelBtn = findViewById(R.id.j_s_res_0x7f0a460d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mChargeBtn, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mCancelBtn, this);
    }

    public GuardDialog setCancelListener(DialogInterface.OnClickListener onClickListener) {
        this.cancelListener = onClickListener;
        return this;
    }

    public GuardDialog setSureListener(DialogInterface.OnClickListener onClickListener) {
        this.sureListener = onClickListener;
        return this;
    }

    public GuardDialog(Context context) {
        this(context, R.style.__res_0x7f120bfa);
    }

    public GuardDialog setMessage(String str) {
        this.mMessageView.setText(str);
        return this;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_GuardDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_widget_GuardDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(GuardDialog guardDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(guardDialog, false);
        }
        guardDialog.com_bytedance_android_livesdk_widget_GuardDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_widget_GuardDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(GuardDialog guardDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(guardDialog, true);
        }
        guardDialog.com_bytedance_android_livesdk_widget_GuardDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_widget_GuardDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(GuardDialog guardDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(guardDialog, false);
        }
        guardDialog.com_bytedance_android_livesdk_widget_GuardDialog__onStop$___twin___();
    }

    public void com_bytedance_android_livesdk_widget_GuardDialog__onClick$___twin___(View view) {
        DialogInterface.OnClickListener onClickListener;
        if (view.getId() == R.id.j_u_res_0x7f0a460f) {
            DialogInterface.OnClickListener onClickListener2 = this.sureListener;
            if (onClickListener2 != null) {
                onClickListener2.onClick(this, 1);
                return;
            }
            return;
        }
        if (view.getId() != R.id.j_s_res_0x7f0a460d || (onClickListener = this.cancelListener) == null) {
            return;
        }
        onClickListener.onClick(this, 2);
    }

    public GuardDialog(Context context, int i) {
        super(context, i);
        init();
    }

    public static void com_bytedance_android_livesdk_widget_GuardDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(GuardDialog guardDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_widget_GuardDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(guardDialog, view);
        } else {
            OperateMonitor.onClick(view, guardDialog.getClass().getName());
            com_bytedance_android_livesdk_widget_GuardDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(guardDialog, view);
        }
    }

    public static void com_bytedance_android_livesdk_widget_GuardDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(GuardDialog guardDialog, View view) {
        String simpleName;
        guardDialog.com_bytedance_android_livesdk_widget_GuardDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(guardDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.GuardDialog", "com_bytedance_android_livesdk_widget_GuardDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
