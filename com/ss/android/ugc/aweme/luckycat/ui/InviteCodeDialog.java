package com.ss.android.ugc.aweme.luckycat.ui;

import X.C0WGC;
import X.C0WGD;
import X.C0WGE;
import X.C0WGM;
import X.C0WJ2;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import Y.ACListenerS50S0100000_13;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopKey;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class InviteCodeDialog extends Dialog implements C0WGM {
    public static final C0WGC Companion = new Object() { // from class: X.0WGC
    };
    public final Activity ctx;
    public C0WGD mCallback;
    public ImageView mCloseIv;
    public final C0WJ2 mDialogInfo;
    public C0WGE mEntity;
    public final IGoldBoosterDialog mIGoldBoosterDialog;
    public TextView mInviteBtn;
    public TextView mTipTv;
    public TextView mTitleTv;

    public void com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }

    public final Activity getCtx() {
        return this.ctx;
    }

    @Override // android.app.Dialog
    public boolean isShowing() {
        return super.isShowing();
    }

    private final boolean isViewValid() {
        return !this.ctx.isFinishing();
    }

    @Override // android.app.Dialog, X.C0WGM
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (!isViewValid()) {
            this.mIGoldBoosterDialog.mobShowFailureEvent("activity is finish", this.mDialogInfo, false);
            return;
        }
        this.mIGoldBoosterDialog.mobShowSuccessEvent(this.mDialogInfo, 0, false);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("key", "invitation_code");
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("polaris_money_award_dialog_show", jSONObject, "com.ss.android.ugc.aweme.luckycat.ui.InviteCodeDialog", "com.ss.android.ugc.aweme.luckycat.ui.InviteCodeDialog", "show", "()V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lu.ui.inv5", "s", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    private final void initView() {
        String str;
        TextView textView;
        JSONObject jSONObject;
        TextView textView2;
        setContentView(R.layout.__res_0x7f0d1481);
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        window.setLayout(-1, -1);
        View viewFindViewById = findViewById(R.id.iv_close);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
        this.mCloseIv = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.z5w);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.mInviteBtn = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.tv_title);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
        this.mTitleTv = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.tv_tips);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        this.mTipTv = (TextView) viewFindViewById4;
        ImageView imageView = this.mCloseIv;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS50S0100000_13(this, 201));
        }
        TextView textView3 = this.mInviteBtn;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS50S0100000_13(this, 202));
        }
        C0WGE c0wge = this.mEntity;
        String strOptString = null;
        if (c0wge != null) {
            str = c0wge.LIZ;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str) && (textView2 = this.mTitleTv) != null) {
            textView2.setText(str);
        }
        C0WGE c0wge2 = this.mEntity;
        if (c0wge2 != null && (jSONObject = c0wge2.LIZJ) != null) {
            strOptString = jSONObject.optString("tip_text");
        }
        if (!TextUtils.isEmpty(strOptString) && (textView = this.mTipTv) != null) {
            textView.setText(strOptString);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(InviteCodeDialog inviteCodeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(inviteCodeDialog, false);
        }
        inviteCodeDialog.com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(InviteCodeDialog inviteCodeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(inviteCodeDialog, true);
        }
        inviteCodeDialog.com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(InviteCodeDialog inviteCodeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(inviteCodeDialog, false);
        }
        inviteCodeDialog.com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mIGoldBoosterDialog.mobTriggerEvent(null, this.mDialogInfo, false);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InviteCodeDialog(Activity ctx) {
        super(ctx, R.style.__res_0x7f120830);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.ctx = ctx;
        this.mIGoldBoosterDialog = GoldBoosterDialogDowngradeImpl.LIZ();
        this.mDialogInfo = new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.INVITE_CODE.getValue(), -1);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_InviteCodeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    @Override // X.C0WGM
    public void initDialog(C0WGE c0wge, C0WGD c0wgd) {
        this.mEntity = c0wge;
        this.mCallback = c0wgd;
        initView();
    }
}
