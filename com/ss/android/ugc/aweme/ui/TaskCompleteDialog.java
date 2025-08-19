package com.ss.android.ugc.aweme.ui;

import X.C1261570ipE;
import X.C1289304uO;
import X.C818860VxZ;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class TaskCompleteDialog extends Dialog {
    public static final C1289304uO Companion = new Object() { // from class: X.04uO
    };
    public final Runnable dismissRunnable;
    public final Activity mActivity;
    public final Lazy mHandler$delegate;
    public DmtTextView mTvTips;
    public long showDuration;
    public String tipsMsg;

    public void com_ss_android_ugc_aweme_ui_TaskCompleteDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_ui_TaskCompleteDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_ui_TaskCompleteDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_ui_TaskCompleteDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_ui_TaskCompleteDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_ui_TaskCompleteDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_ui_TaskCompleteDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private final Handler getMHandler() {
        return (Handler) this.mHandler$delegate.getValue();
    }

    public final void safeDismiss() {
        try {
            if (!this.mActivity.isFinishing()) {
                dismiss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ui.tas27", "safdis", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void setShowDuration(long j) {
        this.showDuration = j;
    }

    public final void setTips(String str) {
        this.tipsMsg = str;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_ui_TaskCompleteDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_ui_TaskCompleteDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(TaskCompleteDialog taskCompleteDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(taskCompleteDialog, false);
        }
        taskCompleteDialog.com_ss_android_ugc_aweme_ui_TaskCompleteDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_ui_TaskCompleteDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(TaskCompleteDialog taskCompleteDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(taskCompleteDialog, true);
        }
        taskCompleteDialog.com_ss_android_ugc_aweme_ui_TaskCompleteDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_ui_TaskCompleteDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(TaskCompleteDialog taskCompleteDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(taskCompleteDialog, false);
        }
        taskCompleteDialog.com_ss_android_ugc_aweme_ui_TaskCompleteDialog__onStop$___twin___();
    }

    private final void dismissDelayed(long j) {
        QmiHandler.removeCallbacks2(getMHandler(), this.dismissRunnable);
        getMHandler().postDelayed(this.dismissRunnable, j);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskCompleteDialog(Activity mActivity) {
        super(mActivity);
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        this.mActivity = mActivity;
        this.showDuration = 1000L;
        this.mHandler$delegate = LazyKt__LazyJVMKt.lazy((TaskCompleteDialog$mHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.ui.TaskCompleteDialog$mHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "TaskCompleteDialog$mHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.dismissRunnable = new Runnable() { // from class: X.04uN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.safeDismiss();
            }
        };
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d14c1);
        DmtTextView dmtTextView = (DmtTextView) findViewById(R.id._3do_res_0x7f0abeec);
        this.mTvTips = dmtTextView;
        if (dmtTextView != null) {
            dmtTextView.setText(this.tipsMsg);
        }
        dismissDelayed(this.showDuration);
    }
}
