package com.ss.android.ugc.incentive_social.goldlike;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C300660Bjh;
import X.C779860Ubl;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.keva.Keva;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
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
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes52.dex */
public final class GoldLikeSendDialog extends Dialog {
    public static Boolean hasShowSendDialog;
    public static Boolean shouldShowSendDialog;
    public View cancelBtn;
    public View confirmBtn;
    public FrameLayout container;
    public int goldLikeAmount;
    public boolean isConfirmed;
    public DuxCheckBox notRemindCheckBox;
    public TextView notRemindTv;
    public TextView subtitleTv;
    public static final C300660Bjh Companion = new C300660Bjh();
    public static final Lazy<Keva> keva$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(365));

    public void com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final int getGoldLikeAmount() {
        return this.goldLikeAmount;
    }

    public final boolean isConfirmed() {
        return this.isConfirmed;
    }

    private final View getCancelBtn() {
        if (this.cancelBtn == null) {
            this.cancelBtn = findViewById(R.id.j53);
        }
        return this.cancelBtn;
    }

    private final View getConfirmBtn() {
        if (this.confirmBtn == null) {
            this.confirmBtn = findViewById(R.id.j54);
        }
        return this.confirmBtn;
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C779860Ubl.LIZJ("gold_like_send_dialog", "show");
    }

    private final FrameLayout getContainer() {
        if (this.container == null) {
            this.container = (FrameLayout) findViewById(R.id.j38);
        }
        return this.container;
    }

    private final DuxCheckBox getNotRemindCheckBox() {
        if (this.notRemindCheckBox == null) {
            this.notRemindCheckBox = (DuxCheckBox) findViewById(R.id.j55);
        }
        return this.notRemindCheckBox;
    }

    private final TextView getNotRemindTv() {
        if (this.notRemindTv == null) {
            this.notRemindTv = (TextView) findViewById(R.id.j56);
        }
        return this.notRemindTv;
    }

    private final TextView getSubtitleTv() {
        if (this.subtitleTv == null) {
            this.subtitleTv = (TextView) findViewById(R.id.j57);
        }
        return this.subtitleTv;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        boolean z;
        super.dismiss();
        C779860Ubl.LIZJ("gold_like_send_dialog", "dismiss");
        if (this.isConfirmed) {
            C300660Bjh c300660Bjh = Companion;
            DuxCheckBox notRemindCheckBox = getNotRemindCheckBox();
            if (notRemindCheckBox != null && notRemindCheckBox.isChecked()) {
                z = true;
            } else {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(!z);
            c300660Bjh.getClass();
            if (boolValueOf != null && !Intrinsics.areEqual(boolValueOf, shouldShowSendDialog)) {
                shouldShowSendDialog = boolValueOf;
                C300660Bjh.LIZ().storeBoolean("should_show_dialog", boolValueOf.booleanValue());
            }
        }
        C300660Bjh c300660Bjh2 = Companion;
        Boolean bool = Boolean.TRUE;
        c300660Bjh2.getClass();
        if (bool != null && !Intrinsics.areEqual(bool, hasShowSendDialog)) {
            hasShowSendDialog = bool;
            C300660Bjh.LIZ().storeBoolean("has_show_dialog", true);
        }
    }

    private final void initView() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        FrameLayout container = getContainer();
        ViewGroup.LayoutParams layoutParams = null;
        if (container != null) {
            layoutParams = container.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.bottomMargin = StatusBarUtils.getStatusBarHeight(getContext()) / 2;
            FrameLayout container2 = getContainer();
            if (container2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(container2, marginLayoutParams);
            }
        }
        View confirmBtn = getConfirmBtn();
        if (confirmBtn != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(confirmBtn, new View.OnTouchListener() { // from class: X.07j7
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    int action = motionEvent.getAction();
                    if (action != 0) {
                        if (action == 1) {
                            view.setAlpha(1.0f);
                            return false;
                        }
                        return false;
                    }
                    view.setAlpha(0.9f);
                    return false;
                }
            });
        }
        this.isConfirmed = false;
        View confirmBtn2 = getConfirmBtn();
        if (confirmBtn2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(confirmBtn2, new ACListenerS40S0100000_2(this, 4450));
        }
        View cancelBtn = getCancelBtn();
        if (cancelBtn != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cancelBtn, new ACListenerS40S0100000_2(this, 4451));
        }
        TextView subtitleTv = getSubtitleTv();
        if (subtitleTv != null) {
            String string = getContext().getString(R.string.__res_0x7f113697);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            subtitleTv.setText(StringsKt__StringsJVMKt.replace$default(string, "{amount}", String.valueOf(this.goldLikeAmount), false, 4, (Object) null));
        }
        String string2 = getContext().getString(R.string.__res_0x7f113696);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        TextView notRemindTv = getNotRemindTv();
        if (notRemindTv != null) {
            notRemindTv.setText(string2);
        }
        DuxCheckBox notRemindCheckBox = getNotRemindCheckBox();
        if (notRemindCheckBox != null) {
            notRemindCheckBox.setChecked(true);
        }
    }

    public final void setConfirmed(boolean z) {
        this.isConfirmed = z;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public final void setGoldLikeAmount(int i) {
        if (i > 0) {
            this.goldLikeAmount = i;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoldLikeSendDialog(Context context) {
        super(context, R.style.__res_0x7f120837);
        Intrinsics.checkNotNullParameter(context, "context");
        this.goldLikeAmount = 10;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(GoldLikeSendDialog goldLikeSendDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(goldLikeSendDialog, false);
        }
        goldLikeSendDialog.com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(GoldLikeSendDialog goldLikeSendDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(goldLikeSendDialog, true);
        }
        goldLikeSendDialog.com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(GoldLikeSendDialog goldLikeSendDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(goldLikeSendDialog, false);
        }
        goldLikeSendDialog.com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d147f);
        initView();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_incentive_social_goldlike_GoldLikeSendDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
}
