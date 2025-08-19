package com.ss.android.ugc.aweme.luckycat.ui;

import X.C0WJ2;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.C824680WGp;
import X.InterfaceC824630WGk;
import X.InterfaceC824670WGo;
import Y.ACListenerS33S0200000_20;
import Y.ACListenerS57S0100000_20;
import android.app.Activity;
import android.app.Dialog;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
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
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class PopUpInfoDialog extends Dialog implements InterfaceC824670WGo {
    public final Activity ctx;
    public SimpleDraweeView mBgView;
    public InterfaceC824630WGk mCallback;
    public View mCloseImg;
    public final C0WJ2 mDialogInfo;
    public final IGoldBoosterDialog mIGoldBoosterDialog;
    public C824680WGp mPopUpInfo;
    public RelativeLayout mRoot;

    public void com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface, X.InterfaceC824670WGo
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

    @Override // android.app.Dialog, X.InterfaceC824670WGo
    public void show() {
        this.mIGoldBoosterDialog.mobShowSuccessEvent(this.mDialogInfo, 0, false);
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(PopUpInfoDialog popUpInfoDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(popUpInfoDialog, false);
        }
        popUpInfoDialog.com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(PopUpInfoDialog popUpInfoDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(popUpInfoDialog, true);
        }
        popUpInfoDialog.com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(PopUpInfoDialog popUpInfoDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(popUpInfoDialog, false);
        }
        popUpInfoDialog.com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public final void sendClickEvent(C824680WGp c824680WGp) {
        String str;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from", "mine_pop");
            if (c824680WGp != null) {
                str = c824680WGp.LIZJ;
            } else {
                str = null;
            }
            jSONObject.put("activity_name", str);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("click_invite_friend", jSONObject, "com.ss.android.ugc.aweme.luckycat.ui.PopUpInfoDialog", "com.ss.android.ugc.aweme.luckycat.ui.PopUpInfoDialog", "sendClickEvent", "(Lcom/bytedance/ug/sdk/luckycat/impl/model/RedPacketPopUpInfo;)V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lu.ui.pop10", "sencle", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopUpInfoDialog(Activity ctx) {
        super(ctx, R.style.__res_0x7f120839);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.ctx = ctx;
        this.mIGoldBoosterDialog = GoldBoosterDialogDowngradeImpl.LIZ();
        this.mDialogInfo = new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.ACTIVITY_RED_PACKET.getValue(), -1);
        setContentView(R.layout.__res_0x7f0d1486);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        this.mCloseImg = findViewById(R.id.f2h);
        View viewFindViewById = findViewById(R.id.d_f);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.RelativeLayout");
        this.mRoot = (RelativeLayout) viewFindViewById;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PopUpInfoDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    private final void initBg(View.OnClickListener onClickListener) {
        C824680WGp c824680WGp = this.mPopUpInfo;
        if (c824680WGp != null) {
            if (!TextUtils.isEmpty(null)) {
                try {
                    File file = new File((String) null);
                    if (file.isFile()) {
                        if (file.exists()) {
                            try {
                                File file2 = new File((String) null);
                                SimpleDraweeView simpleDraweeView = this.mBgView;
                                if (simpleDraweeView != null) {
                                    simpleDraweeView.setImageURI(Uri.fromFile(file2));
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lu.ui.pop10", "inbg", "java/lang/Throwable", ProfileManager.VERSION);
                                return;
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lu.ui.pop10", "inbg", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            SimpleDraweeView simpleDraweeView2 = this.mBgView;
            if (simpleDraweeView2 != null) {
                simpleDraweeView2.setImageURI(Uri.parse(c824680WGp.LIZ));
            }
        }
    }

    @Override // X.InterfaceC824670WGo
    public void initDialog(C824680WGp c824680WGp, InterfaceC824630WGk interfaceC824630WGk) {
        this.mIGoldBoosterDialog.mobTriggerEvent(null, this.mDialogInfo, false);
        if (c824680WGp == null) {
            this.mIGoldBoosterDialog.mobShowFailureEvent("Data is null", this.mDialogInfo, false);
            return;
        }
        this.mCallback = interfaceC824630WGk;
        this.mPopUpInfo = c824680WGp;
        initBg(new ACListenerS33S0200000_20(c824680WGp, this, 70));
        View view = this.mCloseImg;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS57S0100000_20(this, 131));
        }
    }
}
