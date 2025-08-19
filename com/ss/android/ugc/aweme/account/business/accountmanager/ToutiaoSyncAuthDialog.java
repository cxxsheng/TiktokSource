package com.ss.android.ugc.aweme.account.business.accountmanager;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.InterfaceC802320VSp;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS56S0100000_19;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.settings.BindTTXGContentSettings;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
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
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ToutiaoSyncAuthDialog extends Dialog {
    public Group addDongCheDiTitle;
    public DuxAccountActionButton agreeBtn;
    public CheckBox avatarCheckbox;
    public Group avatarGroup;
    public TextView avatarSyncContent;
    public final InterfaceC802320VSp callback;
    public View closeBtn;
    public CheckBox contentCheckBox;
    public Group contentGroup;
    public TextView contentSyncContent;
    public boolean enableCheckableForAvatarSync;
    public boolean enableCheckableForContentSync;
    public final boolean needUseXiguaToAuth;
    public Group normalTitle;
    public boolean showAvatarSync;
    public boolean showContentSync;

    public void com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog__onStop$___twin___() {
        super.onStop();
    }

    public final void disableCheckableForAvatarSync() {
        this.enableCheckableForAvatarSync = false;
    }

    public final void disableCheckableForContentSync() {
        this.enableCheckableForContentSync = false;
    }

    public final void enableCheckableForAvatarSync() {
        this.enableCheckableForAvatarSync = true;
    }

    public final void enableCheckableForContentSync() {
        this.enableCheckableForContentSync = true;
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    public final void hideAvatarCheck() {
        this.showAvatarSync = false;
    }

    public final void hideContentCheck() {
        this.showContentSync = false;
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final void showAvatarCheck() {
        this.showAvatarSync = true;
    }

    public final void showContentCheck() {
        this.showContentSync = true;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    private final void alienationDouyinView() {
        initTitleGroup();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            Group group = this.addDongCheDiTitle;
            Group group2 = null;
            if (group == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addDongCheDiTitle");
                group = null;
            }
            group.setVisibility(0);
            Group group3 = this.normalTitle;
            if (group3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("normalTitle");
            } else {
                group2 = group3;
            }
            group2.setVisibility(8);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    private final void initTitleGroup() {
        Group group = this.normalTitle;
        Group group2 = null;
        if (group == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalTitle");
            group = null;
        }
        group.setReferencedIds(new int[]{R.id.zr8, R.id.zr9, R.id.zr2, R.id.zr__res_0x7f0aa7f6, R.id.zr__res_0x7f0aa7f7});
        Group group3 = this.addDongCheDiTitle;
        if (group3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addDongCheDiTitle");
        } else {
            group2 = group3;
        }
        group2.setReferencedIds(new int[]{R.id.zr__res_0x7f0aa7f4, R.id.zr_});
    }

    @Override // android.app.Dialog
    public void show() {
        int i;
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Group group = this.contentGroup;
        CheckBox checkBox = null;
        if (group == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentGroup");
            group = null;
        }
        int i2 = 0;
        if (this.showContentSync) {
            i = 0;
        } else {
            i = 8;
        }
        group.setVisibility(i);
        Group group2 = this.avatarGroup;
        if (group2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarGroup");
            group2 = null;
        }
        if (!this.showAvatarSync) {
            i2 = 8;
        }
        group2.setVisibility(i2);
        CheckBox checkBox2 = this.avatarCheckbox;
        if (checkBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarCheckbox");
            checkBox2 = null;
        }
        checkBox2.setChecked(true);
        CheckBox checkBox3 = this.contentCheckBox;
        if (checkBox3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentCheckBox");
            checkBox3 = null;
        }
        checkBox3.setChecked(true);
        CheckBox checkBox4 = this.avatarCheckbox;
        if (checkBox4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarCheckbox");
            checkBox4 = null;
        }
        checkBox4.setEnabled(this.enableCheckableForAvatarSync);
        CheckBox checkBox5 = this.contentCheckBox;
        if (checkBox5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentCheckBox");
        } else {
            checkBox = checkBox5;
        }
        checkBox.setEnabled(this.enableCheckableForContentSync);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ToutiaoSyncAuthDialog toutiaoSyncAuthDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(toutiaoSyncAuthDialog, false);
        }
        toutiaoSyncAuthDialog.com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ToutiaoSyncAuthDialog toutiaoSyncAuthDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(toutiaoSyncAuthDialog, true);
        }
        toutiaoSyncAuthDialog.com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ToutiaoSyncAuthDialog toutiaoSyncAuthDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(toutiaoSyncAuthDialog, false);
        }
        toutiaoSyncAuthDialog.com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ToutiaoSyncAuthDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0359);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            attributes.width = -1;
            window.setAttributes(attributes);
            window.setWindowAnimations(R.style.__res_0x7f120623);
        }
        View viewFindViewById = findViewById(R.id.zr3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.closeBtn = viewFindViewById;
        Group group = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS56S0100000_19(this, 2));
        View viewFindViewById2 = findViewById(R.id.bf__res_0x7f0a0ddb);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.avatarGroup = (Group) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.e5u);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.contentGroup = (Group) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id._03r_res_0x7f0ab027);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.normalTitle = (Group) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id._03q_res_0x7f0ab026);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.addDongCheDiTitle = (Group) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.avatar_sync_check);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.avatarCheckbox = (CheckBox) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.content_sync_check);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.contentCheckBox = (CheckBox) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.content_sync_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.contentSyncContent = (TextView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.avatar_sync_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.avatarSyncContent = (TextView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.zr1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) viewFindViewById10;
        this.agreeBtn = duxAccountActionButton;
        if (duxAccountActionButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("agreeBtn");
            duxAccountActionButton = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxAccountActionButton, new ACListenerS56S0100000_19(this, 3));
        alienationDouyinView();
        TextView textView = this.avatarSyncContent;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarSyncContent");
            textView = null;
        }
        BindTTXGContentSettings.BindTTXGContent bindTTXGContent = BindTTXGContentSettings.LIZ;
        String syncAuthorizationTwo = BindTTXGContentSettings.LIZ().getSyncAuthorizationTwo();
        String str = "";
        if (syncAuthorizationTwo == null && (syncAuthorizationTwo = BindTTXGContentSettings.LIZ.getSyncAuthorizationTwo()) == null) {
            syncAuthorizationTwo = "";
        }
        textView.setText(syncAuthorizationTwo);
        TextView textView2 = this.avatarSyncContent;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarSyncContent");
            textView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 1247));
        TextView textView3 = this.contentSyncContent;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentSyncContent");
            textView3 = null;
        }
        String syncAuthorizationOne = BindTTXGContentSettings.LIZ().getSyncAuthorizationOne();
        if (syncAuthorizationOne != null || (syncAuthorizationOne = BindTTXGContentSettings.LIZ.getSyncAuthorizationOne()) != null) {
            str = syncAuthorizationOne;
        }
        textView3.setText(str);
        TextView textView4 = this.contentSyncContent;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentSyncContent");
            textView4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS40S0100000_2(this, 1248));
        Group group2 = this.contentGroup;
        if (group2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentGroup");
            group2 = null;
        }
        int i2 = 0;
        if (this.showContentSync) {
            i = 0;
        } else {
            i = 8;
        }
        group2.setVisibility(i);
        Group group3 = this.avatarGroup;
        if (group3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarGroup");
        } else {
            group = group3;
        }
        if (!this.showAvatarSync) {
            i2 = 8;
        }
        group.setVisibility(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToutiaoSyncAuthDialog(Context context, boolean z, InterfaceC802320VSp callback) {
        super(context, R.style.__res_0x7f12062d);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.needUseXiguaToAuth = z;
        this.callback = callback;
        this.showAvatarSync = true;
        this.showContentSync = true;
        this.enableCheckableForContentSync = true;
        this.enableCheckableForAvatarSync = true;
    }
}
