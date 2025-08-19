package com.ss.android.ugc.aweme.challenge.ui.dialog;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C1923307Ym;
import X.C2252511CzG;
import X.C2252541CzJ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.CommerceShoppingCartDetail;
import com.ss.android.ugc.aweme.discover.model.ShoppingCartSchema;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class NationalTaskDialog extends AppCompatDialog {
    public static final C1923307Ym Companion = new C1923307Ym();
    public DmtTextView btnView;
    public final CommerceShoppingCartDetail commerceShoppingCartDetail;
    public final int goodsType;
    public final String taskId;
    public final int taskType;

    public final int getGoodsType() {
        return this.goodsType;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final boolean shouldShowDialog() {
        Boolean hasShoppingCartAuthority = this.commerceShoppingCartDetail.getHasShoppingCartAuthority();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(hasShoppingCartAuthority, bool) || Intrinsics.areEqual(this.commerceShoppingCartDetail.isLimited(), bool)) {
            return true;
        }
        return false;
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_challenge_ui_dialog_NationalTaskDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("task_id", this.taskId);
        eventMapBuilderNewBuilder.appendParam("enter_from", "challenge");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("SHOW_TASK_ACTIVITY_TOAST", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.challenge.ui.dialog.NationalTaskDialog", "com.ss.android.ugc.aweme.challenge.ui.dialog.NationalTaskDialog", "show", "()V", "0");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_challenge_ui_dialog_NationalTaskDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_challenge_ui_dialog_NationalTaskDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_challenge_ui_dialog_NationalTaskDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    public final void setButtonListener(View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        DmtTextView dmtTextView = this.btnView;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, onClickListener);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_challenge_ui_dialog_NationalTaskDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_challenge_ui_dialog_NationalTaskDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_challenge_ui_dialog_NationalTaskDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_challenge_ui_dialog_NationalTaskDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_challenge_ui_dialog_NationalTaskDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_challenge_ui_dialog_NationalTaskDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_challenge_ui_dialog_NationalTaskDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
        if (appCompatDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((appCompatDialog instanceof BottomSheetDialog) || (appCompatDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (appCompatDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(appCompatDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(appCompatDialog);
    }

    public final String getSchema(int i) {
        List<ShoppingCartSchema> shoppingCartSchemas = this.commerceShoppingCartDetail.getShoppingCartSchemas();
        if (shoppingCartSchemas != null) {
            Iterator<ShoppingCartSchema> it = shoppingCartSchemas.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ShoppingCartSchema next = it.next();
                Integer type = next.getType();
                if (type != null && type.intValue() == i) {
                    String value = next.getValue();
                    if (value != null) {
                        return value;
                    }
                }
            }
        }
        return "";
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_challenge_ui_dialog_NationalTaskDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_challenge_ui_dialog_NationalTaskDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(appCompatDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                c2252541CzJ.LJIIIIZZ(appCompatDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(appCompatDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(appCompatDialog));
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0653);
        Boolean hasShoppingCartAuthority = this.commerceShoppingCartDetail.getHasShoppingCartAuthority();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(hasShoppingCartAuthority, bool)) {
            if (this.taskType == 2) {
                ((TextView) findViewById(R.id._1k2_res_0x7f0ab37b)).setText(getContext().getText(R.string.__res_0x7f1110a8));
            } else {
                ((TextView) findViewById(R.id._1k2_res_0x7f0ab37b)).setText(getContext().getText(R.string.__res_0x7f1110c5));
            }
            findViewById(R.id.cdx).setVisibility(0);
            findViewById(R.id.cdo).setVisibility(8);
            ((TextView) findViewById(R.id.cdy)).setText(getContext().getText(R.string.__res_0x7f1110ec));
            ((TextView) findViewById(R.id.cdz)).setText(getContext().getText(R.string.__res_0x7f1110f0));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cdy), new ACListenerS40S0100000_2(this, 1531));
            this.btnView = (DmtTextView) findViewById(R.id.cdz);
            return;
        }
        if (!Intrinsics.areEqual(this.commerceShoppingCartDetail.isLimited(), bool)) {
            return;
        }
        findViewById(R.id.cdx).setVisibility(8);
        findViewById(R.id.cdo).setVisibility(0);
        ((TextView) findViewById(R.id._1k2_res_0x7f0ab37b)).setText(getContext().getText(R.string.__res_0x7f1110ed));
        ((TextView) findViewById(R.id.cdq)).setText(getContext().getText(R.string.__res_0x7f1110ef));
        ((TextView) findViewById(R.id.cds)).setText(getContext().getText(R.string.__res_0x7f1110f1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cdq), new ACListenerS40S0100000_2(this, 1532));
        this.btnView = (DmtTextView) findViewById(R.id.cds);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NationalTaskDialog(Context context, CommerceShoppingCartDetail commerceShoppingCartDetail, int i, String str, int i2) {
        super(context, R.style.__res_0x7f120946);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(commerceShoppingCartDetail, "commerceShoppingCartDetail");
        this.commerceShoppingCartDetail = commerceShoppingCartDetail;
        this.taskType = i;
        this.taskId = str;
        this.goodsType = i2;
    }
}
