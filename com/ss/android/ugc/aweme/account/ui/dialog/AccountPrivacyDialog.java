package com.ss.android.ugc.aweme.account.ui.dialog;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C793650Uy0;
import X.C817760Vvn;
import Y.ACListenerS19S0200000_6;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class AccountPrivacyDialog extends BaseAccountVerticalAlertDialog {
    public HashMap<String, String> commonMocEvent;
    public final Spannable privacySpannable;

    @Override // com.ss.android.ugc.aweme.account.ui.dialog.BaseAccountVerticalAlertDialog
    public int getContentLayout() {
        return R.layout.__res_0x7f0d03e8;
    }

    @Override // com.ss.android.ugc.aweme.account.ui.dialog.BaseAccountVerticalAlertDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_AccountPrivacyDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJ(this.commonMocEvent);
        c793650Uy0.LJFF("params_for_special", "uc_login");
        c793650Uy0.LJFF("sub_channel", AppContextManager.INSTANCE.getSubChannel());
        Map<String, String> map = c793650Uy0.LIZ;
        if (this instanceof AccountPrivacyDialogV2) {
            ((HashMap) map).put("is_safe", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_terms_agree_window_show", map, "com.ss.android.ugc.aweme.account.ui.dialog.AccountPrivacyDialog", "com.ss.android.ugc.aweme.account.ui.dialog.AccountPrivacyDialog", "show", "()V", "0");
    }

    public final void setCommonMocEventMap(HashMap<String, String> map) {
        this.commonMocEvent = map;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_AccountPrivacyDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseAccountVerticalAlertDialog baseAccountVerticalAlertDialog) {
        super.show();
        DialogLancet.injectIfEnable(baseAccountVerticalAlertDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_AccountPrivacyDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseAccountVerticalAlertDialog baseAccountVerticalAlertDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_AccountPrivacyDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseAccountVerticalAlertDialog);
        C1254790ieI.LIZ(baseAccountVerticalAlertDialog);
    }

    public final void negativeCallback(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setNegativeListener(new ACListenerS19S0200000_6(this, listener, 75));
    }

    public final void positiveCallback(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setPositiveListener(new ACListenerS19S0200000_6(this, listener, 76));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_AccountPrivacyDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseAccountVerticalAlertDialog baseAccountVerticalAlertDialog) {
        Intrinsics.checkNotNull(baseAccountVerticalAlertDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseAccountVerticalAlertDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(baseAccountVerticalAlertDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_AccountPrivacyDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseAccountVerticalAlertDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_AccountPrivacyDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseAccountVerticalAlertDialog baseAccountVerticalAlertDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_AccountPrivacyDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseAccountVerticalAlertDialog);
        } else {
            ModalEventMonitor.record(3, baseAccountVerticalAlertDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_AccountPrivacyDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseAccountVerticalAlertDialog);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.ui.dialog.BaseAccountVerticalAlertDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        Spannable spannable = this.privacySpannable;
        if (spannable != null) {
            setPrivacySpannable(spannable);
        }
        View viewFindViewById = findViewById(R.id.n5__res_0x7f0a5e8b);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_AccountPrivacyDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseAccountVerticalAlertDialog baseAccountVerticalAlertDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_AccountPrivacyDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseAccountVerticalAlertDialog);
        if (baseAccountVerticalAlertDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((baseAccountVerticalAlertDialog instanceof BottomSheetDialog) || (baseAccountVerticalAlertDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (baseAccountVerticalAlertDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(baseAccountVerticalAlertDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(baseAccountVerticalAlertDialog);
    }

    public final void setPrivacySpannable(Spannable spannable) {
        Intrinsics.checkNotNullParameter(spannable, "spannable");
        ((TextView) findViewById(R.id.e3a)).setText(spannable);
        ((TextView) findViewById(R.id.e3a)).setMovementMethod(LinkMovementMethod.getInstance());
        ((TextView) findViewById(R.id.e3a)).setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), android.R.color.transparent));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_AccountPrivacyDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseAccountVerticalAlertDialog baseAccountVerticalAlertDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_AccountPrivacyDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseAccountVerticalAlertDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((baseAccountVerticalAlertDialog instanceof Dialog) && baseAccountVerticalAlertDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(baseAccountVerticalAlertDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (baseAccountVerticalAlertDialog instanceof Dialog) && baseAccountVerticalAlertDialog != null) {
                c2252541CzJ.LJIIIIZZ(baseAccountVerticalAlertDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (baseAccountVerticalAlertDialog instanceof Dialog) && baseAccountVerticalAlertDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(baseAccountVerticalAlertDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (baseAccountVerticalAlertDialog instanceof Dialog) && baseAccountVerticalAlertDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(baseAccountVerticalAlertDialog));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountPrivacyDialog(Context context, Spannable spannable) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.privacySpannable = spannable;
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1108bf);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        setTitle(strLJFF);
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f1108bd);
        Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
        setPositiveText(strLJFF2);
        String strLJFF3 = C817760Vvn.LJFF(R.string.__res_0x7f1108bc);
        Intrinsics.checkNotNullExpressionValue(strLJFF3, "getString(...)");
        setNegativeText(strLJFF3);
    }
}
