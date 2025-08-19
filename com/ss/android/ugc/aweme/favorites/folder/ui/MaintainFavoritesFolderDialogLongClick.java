package com.ss.android.ugc.aweme.favorites.folder.ui;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C19252910Ds;
import X.C19262010Hf;
import X.C2252511CzG;
import X.C2252541CzJ;
import Y.AConsumerS125S0100000_38;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.Editable;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.favorites.exp.FavoritesOptBySocialExp;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesApiWrapper;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesMaintainAction;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class MaintainFavoritesFolderDialogLongClick extends MaintainFavoritesFolderDialog {
    public static final C19262010Hf Companion = new Object() { // from class: X.10Hf
    };
    public final IAwemeService awemeService;
    public Function2<? super Dialog, ? super Integer, Unit> callback;
    public PopupWindow popupToast;

    @Override // com.ss.android.ugc.aweme.favorites.folder.ui.MaintainFavoritesFolderDialog
    public Function2<Dialog, Integer, Unit> getCallback() {
        return this.callback;
    }

    @Override // com.ss.android.ugc.aweme.favorites.folder.ui.MaintainFavoritesFolderDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        PopupWindow popupWindow = this.popupToast;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
    }

    @Override // com.ss.android.ugc.aweme.favorites.folder.ui.MaintainFavoritesFolderDialog, com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        TextView tvEnter;
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialogLongClick_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (!C19252910Ds.LIZ().LJIJJ && (tvEnter = getTvEnter()) != null) {
            TimonTransmit.android_view_View_postDelayed(tvEnter, new Runnable() { // from class: X.10Hd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.showToast();
                }
            }, 200L);
        }
    }

    public final void showToast() {
        PopupWindow popupWindow = new PopupWindow(getLayoutInflater().inflate(R.layout.__res_0x7f0d3332, (ViewGroup) null), (int) UIUtils.dip2Px(getContext(), 168.0f), (int) UIUtils.dip2Px(getContext(), 52.0f));
        this.popupToast = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        PopupWindow popupWindow2 = this.popupToast;
        if (popupWindow2 != null) {
            popupWindow2.setAnimationStyle(R.style.__res_0x7f120594);
        }
        float screenHeight = ((ScreenUtils.getScreenHeight() - KeyboardUtils.getKeyBoardHeightInPx()) - UIUtils.dip2Px(getContext(), 172.0f)) - UIUtils.dip2Px(getContext(), 40.0f);
        PopupWindow popupWindow3 = this.popupToast;
        if (popupWindow3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow3, getTvEnter(), 48, 0, (int) screenHeight);
        }
        TextView tvEnter = getTvEnter();
        if (tvEnter != null) {
            TimonTransmit.android_view_View_postDelayed(tvEnter, new Runnable() { // from class: X.10Hb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PopupWindow popupWindow4;
                    PopupWindow popupWindow5 = this.a.popupToast;
                    if (popupWindow5 != null && popupWindow5.isShowing() && (popupWindow4 = this.a.popupToast) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow4);
                    }
                }
            }, 2000L);
        }
    }

    @Override // com.ss.android.ugc.aweme.favorites.folder.ui.MaintainFavoritesFolderDialog
    public void maintainFavoritesFolder() {
        String string;
        int awemeType;
        DmtSettingSwitch permissionBtn;
        boolean z;
        Editable text;
        EditText etName = getEtName();
        Boolean boolValueOf = null;
        if (etName != null && (text = etName.getText()) != null) {
            string = text.toString();
        } else {
            string = null;
        }
        if (FavoritesOptBySocialExp.LIZ() && (permissionBtn = getPermissionBtn()) != null && permissionBtn.getVisibility() == 0) {
            DmtSettingSwitch permissionBtn2 = getPermissionBtn();
            if (permissionBtn2 != null && !permissionBtn2.isChecked()) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        List<? extends Aweme> list = C19252910Ds.LIZ().LJ;
        if (list != null && !list.isEmpty()) {
            Aweme aweme = C19252910Ds.LIZ().LJ.get(0);
            FavoritesMaintainAction maintainAction = getMaintainAction();
            String str = "";
            if (string == null) {
                string = "";
            }
            if (aweme.getAwemeType() == 17) {
                awemeType = aweme.getAwemeType();
            } else {
                awemeType = 2;
            }
            String aid = aweme.getAid();
            if (aid != null) {
                str = aid;
            }
            setMaintainDisposable(FavoritesApiWrapper.LJ(maintainAction, string, str, boolValueOf, null, awemeType, true).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS511S0200000_38(this, aweme, 34), 50), new AConsumerS125S0100000_38((Function1) new ALambdaS904S0100000_20(this, 120), 50)));
            getCallback().invoke(this, 1);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialogLongClick_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(MaintainFavoritesFolderDialog maintainFavoritesFolderDialog) {
        super.show();
        DialogLancet.injectIfEnable(maintainFavoritesFolderDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialogLongClick_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(MaintainFavoritesFolderDialog maintainFavoritesFolderDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialogLongClick_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(maintainFavoritesFolderDialog);
        C1254790ieI.LIZ(maintainFavoritesFolderDialog);
    }

    @Override // com.ss.android.ugc.aweme.favorites.folder.ui.MaintainFavoritesFolderDialog
    public void setCallback(Function2<? super Dialog, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.callback = function2;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialogLongClick_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(MaintainFavoritesFolderDialog maintainFavoritesFolderDialog) {
        Intrinsics.checkNotNull(maintainFavoritesFolderDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(maintainFavoritesFolderDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(maintainFavoritesFolderDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialogLongClick_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(maintainFavoritesFolderDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialogLongClick_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(MaintainFavoritesFolderDialog maintainFavoritesFolderDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialogLongClick_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(maintainFavoritesFolderDialog);
        } else {
            ModalEventMonitor.record(3, maintainFavoritesFolderDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialogLongClick_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(maintainFavoritesFolderDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialogLongClick_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(MaintainFavoritesFolderDialog maintainFavoritesFolderDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialogLongClick_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(maintainFavoritesFolderDialog);
        if (maintainFavoritesFolderDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((maintainFavoritesFolderDialog instanceof BottomSheetDialog) || (maintainFavoritesFolderDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (maintainFavoritesFolderDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(maintainFavoritesFolderDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(maintainFavoritesFolderDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialogLongClick_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(MaintainFavoritesFolderDialog maintainFavoritesFolderDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_favorites_folder_ui_MaintainFavoritesFolderDialogLongClick_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(maintainFavoritesFolderDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((maintainFavoritesFolderDialog instanceof Dialog) && maintainFavoritesFolderDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(maintainFavoritesFolderDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (maintainFavoritesFolderDialog instanceof Dialog) && maintainFavoritesFolderDialog != null) {
                c2252541CzJ.LJIIIIZZ(maintainFavoritesFolderDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (maintainFavoritesFolderDialog instanceof Dialog) && maintainFavoritesFolderDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(maintainFavoritesFolderDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (maintainFavoritesFolderDialog instanceof Dialog) && maintainFavoritesFolderDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(maintainFavoritesFolderDialog));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaintainFavoritesFolderDialogLongClick(Context context, Function2<? super Dialog, ? super Integer, Unit> callback) {
        super(context, callback);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        this.awemeService = AwemeService.LJIJI();
    }
}
