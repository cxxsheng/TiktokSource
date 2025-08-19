package com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui;

import X.C1089870eMI;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C3237017g;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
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

/* loaded from: classes18.dex */
public final class SharePanelFragment extends DialogFragment implements SceneInterface {
    public static final C1089870eMI Companion = new C1089870eMI();
    public boolean isNeedSkipCloseByConfigChange;
    public int orientation = -1;
    public int screenWidthDp;
    public SharePanelDialog sharePanelDialog;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/share/aweme/only/sharepanel/ui/SharePanelFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SharePanelFragment";
    }

    public final SharePanelDialog getSharePanelDialog() {
        return this.sharePanelDialog;
    }

    private final Dialog getDefaultDialog() {
        return new Dialog(requireContext(), getTheme()) { // from class: com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.SharePanelFragment.getDefaultDialog.1
            public void com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1__hide$___twin___() {
                super.hide();
            }

            public void com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1__onStart$___twin___() {
                INVOKESPECIAL_com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
            }

            public void com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1__onStop$___twin___() {
                super.onStop();
            }

            @Override // android.app.Dialog
            public void hide() {
                com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
            }

            @Override // android.app.Dialog
            public void onStart() {
                com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
            }

            @Override // android.app.Dialog
            public void onStop() {
                com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
            }

            @Override // android.app.Dialog
            public void show() {
                INVOKESPECIAL_com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
                dismiss();
            }

            public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
                super.show();
                C1254790ieI.LIZ(dialog);
            }

            public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
                if (EnableUIActionAddFeMsgSetting.enable) {
                    UIActionUtil.INSTANCE.callStartDialog(dialog);
                }
                super.onStart();
            }

            public static void com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AnonymousClass1 anonymousClass1) {
                if (C1261570ipE.LIZIZ()) {
                    C818860VxZ.LIZ.LIZ(anonymousClass1, false);
                }
                anonymousClass1.com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1__hide$___twin___();
            }

            public static void com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AnonymousClass1 anonymousClass1) {
                if (C1261570ipE.LIZIZ()) {
                    C818860VxZ.LIZ.LIZ(anonymousClass1, true);
                }
                anonymousClass1.com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1__onStart$___twin___();
            }

            public static void com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AnonymousClass1 anonymousClass1) {
                if (C1261570ipE.LIZIZ()) {
                    C818860VxZ.LIZ.LIZ(anonymousClass1, false);
                }
                anonymousClass1.com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1__onStop$___twin___();
            }

            public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
                Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
                if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
                    GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
                } else {
                    GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
                }
                INVOKESPECIAL_com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
            }

            public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    INVOKESPECIAL_com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
                } else {
                    ModalEventMonitor.record(3, dialog.getClass().getName());
                    INVOKESPECIAL_com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
                }
            }

            public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
                DialogType dialogType;
                INVOKESPECIAL_com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

            public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
                INVOKESPECIAL_com_ss_android_ugc_aweme_im_share_aweme_only_sharepanel_ui_SharePanelFragment$getDefaultDialog$1_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
        };
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        SharePanelDialog sharePanelDialog = this.sharePanelDialog;
        if (sharePanelDialog != null) {
            sharePanelDialog.onDestroy();
        }
    }

    public final void setIsNeedSkipCloseByConfigChange(boolean z) {
        this.isNeedSkipCloseByConfigChange = z;
    }

    public final void setSharePanelDialog(SharePanelDialog sharePanelDialog) {
        this.sharePanelDialog = sharePanelDialog;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        SharePanelDialog sharePanelDialog = this.sharePanelDialog;
        if (sharePanelDialog == null) {
            return getDefaultDialog();
        }
        return sharePanelDialog;
    }

    private final float getScreenWidthChangedPercent(Configuration configuration) {
        int i = this.screenWidthDp;
        if (i <= 0) {
            return 0.0f;
        }
        return Math.abs((configuration.screenWidthDp - i) / i);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!this.isNeedSkipCloseByConfigChange && needDismissDialogFrag(newConfig)) {
            dismiss();
        }
        this.screenWidthDp = newConfig.screenWidthDp;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.orientation = getResources().getConfiguration().orientation;
        this.screenWidthDp = getResources().getConfiguration().screenWidthDp;
    }

    private final boolean needDismissDialogFrag(Configuration configuration) {
        if (configuration.orientation != this.orientation) {
            CrashlyticsWrapper.log(4, "AbsFragmentInfer", "screen orientation has changed, dismiss dialog fragment.");
            return true;
        }
        float screenWidthChangedPercent = getScreenWidthChangedPercent(configuration);
        if (screenWidthChangedPercent > C3237017g.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("screen width has changed over range ");
            sb.append(screenWidthChangedPercent);
            sb.append(", dismiss dialog fragment.");
            CrashlyticsWrapper.log(4, "AbsFragmentInfer", StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }
}
