package com.bytedance.sdk.openadsdk;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.dislike.TTDislikeListView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class TTDislikeDialogAbstract extends Dialog {
    public TTDislikeController fo;
    public View yv;

    public void com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract__onStop$___twin___() {
        super.onStop();
    }

    public abstract int getLayoutId();

    public abstract ViewGroup.LayoutParams getLayoutParams();

    public abstract int[] getTTDislikeListViewIds();

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void startPersonalizePromptActivity() {
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    public void yv() {
        if (this.fo == null || this.yv == null) {
            return;
        }
        int[] tTDislikeListViewIds = getTTDislikeListViewIds();
        if (tTDislikeListViewIds != null && tTDislikeListViewIds.length > 0) {
            for (int i : tTDislikeListViewIds) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.yv, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TTDislikeListView) {
                        ((TTDislikeListView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setDislikeInfo(this.fo);
                    } else {
                        throw new IllegalArgumentException("getTTDislikeListViewIds找到的view类型异常，请检查");
                    }
                } else {
                    throw new IllegalArgumentException("getTTDislikeListViewIds提供的id找不到view，请检查");
                }
            }
            return;
        }
        throw new IllegalArgumentException("dislike选项列表为空，请设置TTDislikeListView");
    }

    public TTDislikeDialogAbstract(Context context) {
        super(context);
    }

    public static void INVOKESPECIAL_com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public void setDislikeModel(TTDislikeController tTDislikeController) {
        this.fo = tTDislikeController;
        yv();
    }

    public static void INVOKESPECIAL_com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(tTDislikeDialogAbstract, false);
        }
        tTDislikeDialogAbstract.com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract__hide$___twin___();
    }

    public static void com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(tTDislikeDialogAbstract, true);
        }
        tTDislikeDialogAbstract.com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract__onStart$___twin___();
    }

    public static void com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(tTDislikeDialogAbstract, false);
        }
        tTDislikeDialogAbstract.com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            View viewInflate = LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) null);
            this.yv = viewInflate;
            if (viewInflate == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            View view = this.yv;
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            }
            setContentView(view, layoutParams);
            yv();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.TTDislikeDialogAbstract", "oc", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_sdk_openadsdk_TTDislikeDialogAbstract_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    public TTDislikeDialogAbstract(Context context, int i) {
        super(context, i);
    }
}
