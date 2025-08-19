package com.ss.android.ugc.aweme.setting.ui;

import X.C0W37;
import X.C0W38;
import X.C0W39;
import X.C0W3A;
import X.C0W3C;
import X.C118W;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C1D09;
import X.C1DE0;
import X.C2227308hI;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2256591DDy;
import X.C233400oT;
import X.C3275018s;
import X.InterfaceC2256481DDn;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.ab.PrivacySettingExplainTextSettings;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PrivateAccountSettingDialog extends BottomSheetDialog implements InterfaceC2256481DDn {
    public static final C0W3C Companion = new Object() { // from class: X.0W3C
    };
    public final Activity activity;
    public Function1<? super Integer, Unit> mCallback;
    public String mCancelText;
    public String mConfirmText;
    public String mDescText;
    public String mTitleText;
    public User mUser;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final Function1<Integer, Unit> getMCallback() {
        return this.mCallback;
    }

    public final String getMCancelText() {
        return this.mCancelText;
    }

    public final String getMConfirmText() {
        return this.mConfirmText;
    }

    public final String getMDescText() {
        return this.mDescText;
    }

    public final String getMTitleText() {
        return this.mTitleText;
    }

    public final User getMUser() {
        User user = this.mUser;
        if (user != null) {
            return user;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mUser");
        return null;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        setContentView(R.layout.__res_0x7f0d32ac);
        INVOKESPECIAL_com_ss_android_ugc_aweme_setting_ui_PrivateAccountSettingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    private final void initData() {
        User curUser = AccountProxyService.userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        setMUser(curUser);
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(0, false, new C1DE0(4.0f, 2.0f, 4.0f, 16.0f), null, false, false, false, false, false, false, 4091);
    }

    private final void initListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.uos), new ACListenerS40S0100000_2(this, 3803));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.uox), new ACListenerS40S0100000_2(this, 3804));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.uot), new ACListenerS40S0100000_2(this, 3805));
    }

    private final void initView() {
        String string;
        String secretFirstStepSettingText;
        String string2;
        String string3;
        String secretToPublicSettingText;
        String string4;
        if (getMUser().getUid() != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(getMUser().getAvatarLarger()));
            lightenImageRequestBuilderLoad.into((ISmartImageView) findViewById(R.id.uop));
            lightenImageRequestBuilderLoad.display();
        }
        if (Intrinsics.areEqual(C3275018s.LIZIZ.isPrivacySettingNewStyle(), Boolean.TRUE)) {
            if (getMUser().isSecret()) {
                ((ImageView) findViewById(R.id.uoq)).setVisibility(8);
                SettingsManager settingsManager = SettingsManager.getInstance();
                C0W38 c0w38 = C0W3A.LIZ;
                C0W38 c0w382 = (C0W38) settingsManager.getValueSafely("private_account_switch_dialog_text_config", C0W38.class, c0w38);
                if (c0w382 != null) {
                    c0w38 = c0w382;
                }
                C0W39 c0w39LIZ = c0w38.LIZ();
                if (c0w39LIZ == null) {
                    c0w39LIZ = new C0W39("关闭私密账号？", "关闭后任何人都能查看你的作品，关注你无须申请。请注意：待处理的关注申请会直接通过。", "再想想", "确认关闭");
                }
                TextView textView = (TextView) findViewById(R.id.uov);
                if (C233400oT.LIZ()) {
                    string3 = c0w39LIZ.LIZLLL();
                } else {
                    string3 = getContext().getString(R.string.__res_0x7f117bbb);
                }
                textView.setText(string3);
                TextView textView2 = (TextView) findViewById(R.id.uou);
                if (C233400oT.LIZ()) {
                    secretToPublicSettingText = c0w39LIZ.LIZJ();
                } else if (!PrivacyPermissionService.LIZIZ.LJJ() && C1D09.LIZIZ.LIZ().LJI() && C118W.LIZIZ.LJFF()) {
                    BrandService brandService = BrandService.INSTANCE;
                    PrivacySettingExplainTextSettings.LIZ.getClass();
                    secretToPublicSettingText = brandService.getString(PrivacySettingExplainTextSettings.LIZ().getSecretToPublicSettingTextStory2());
                } else {
                    PrivacySettingExplainTextSettings.LIZ.getClass();
                    secretToPublicSettingText = PrivacySettingExplainTextSettings.LIZ().getSecretToPublicSettingText();
                }
                textView2.setText(secretToPublicSettingText);
                if (C233400oT.LIZ()) {
                    ((TextView) findViewById(R.id.uos)).setText(c0w39LIZ.LIZ());
                }
                TextView textView3 = (TextView) findViewById(R.id.uot);
                if (C233400oT.LIZ()) {
                    string4 = c0w39LIZ.LIZIZ();
                } else {
                    string4 = getContext().getString(R.string.__res_0x7f117e85);
                }
                textView3.setText(string4);
            } else {
                C0W37 c0w37LIZ = C0W3A.LIZ();
                ((ImageView) findViewById(R.id.uoq)).setVisibility(0);
                TextView textView4 = (TextView) findViewById(R.id.uov);
                if (C233400oT.LIZ()) {
                    string = c0w37LIZ.LJFF();
                } else {
                    string = getContext().getString(R.string.__res_0x7f117bb9);
                }
                textView4.setText(string);
                TextView textView5 = (TextView) findViewById(R.id.uou);
                if (C233400oT.LIZ()) {
                    secretFirstStepSettingText = c0w37LIZ.LJ();
                } else if (!PrivacyPermissionService.LIZIZ.LJJ() && C1D09.LIZIZ.LIZ().LJI() && C118W.LIZIZ.LJFF()) {
                    BrandService brandService2 = BrandService.INSTANCE;
                    PrivacySettingExplainTextSettings.LIZ.getClass();
                    secretFirstStepSettingText = brandService2.getString(PrivacySettingExplainTextSettings.LIZ().getSecretFirstStepSettingTextStory2());
                } else {
                    PrivacySettingExplainTextSettings.LIZ.getClass();
                    secretFirstStepSettingText = PrivacySettingExplainTextSettings.LIZ().getSecretFirstStepSettingText();
                }
                textView5.setText(secretFirstStepSettingText);
                if (C233400oT.LIZ()) {
                    ((TextView) findViewById(R.id.uos)).setText(c0w37LIZ.LIZIZ());
                }
                TextView textView6 = (TextView) findViewById(R.id.uot);
                if (C233400oT.LIZ()) {
                    string2 = c0w37LIZ.LIZLLL();
                } else {
                    string2 = getContext().getString(R.string.__res_0x7f117bca);
                }
                textView6.setText(string2);
            }
        } else if (getMUser().isSecret()) {
            ((ImageView) findViewById(R.id.uoq)).setVisibility(8);
            ((TextView) findViewById(R.id.uov)).setText(getContext().getString(R.string.__res_0x7f117e84));
            ((TextView) findViewById(R.id.uou)).setText(getContext().getString(R.string.__res_0x7f117e83));
            ((TextView) findViewById(R.id.uot)).setText(getContext().getString(R.string.__res_0x7f117e85));
        } else {
            ((ImageView) findViewById(R.id.uoq)).setVisibility(0);
            ((TextView) findViewById(R.id.uov)).setText(getContext().getString(R.string.__res_0x7f117e88));
            ((TextView) findViewById(R.id.uou)).setText(getContext().getString(R.string.__res_0x7f117e87));
            ((TextView) findViewById(R.id.uot)).setText(getContext().getString(R.string.__res_0x7f117e86));
        }
        String str = this.mTitleText;
        if (str != null) {
            ((TextView) findViewById(R.id.uov)).setText(str);
        }
        String str2 = this.mDescText;
        if (str2 != null) {
            ((TextView) findViewById(R.id.uou)).setText(str2);
        }
        String str3 = this.mCancelText;
        if (str3 != null) {
            ((TextView) findViewById(R.id.uos)).setText(str3);
        }
        String str4 = this.mConfirmText;
        if (str4 != null) {
            ((TextView) findViewById(R.id.uot)).setText(str4);
        }
    }

    public final void setMCallback(Function1<? super Integer, Unit> function1) {
        this.mCallback = function1;
    }

    public final void setMCancelText(String str) {
        this.mCancelText = str;
    }

    public final void setMConfirmText(String str) {
        this.mConfirmText = str;
    }

    public final void setMDescText(String str) {
        this.mDescText = str;
    }

    public final void setMTitleText(String str) {
        this.mTitleText = str;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_setting_ui_PrivateAccountSettingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_setting_ui_PrivateAccountSettingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_setting_ui_PrivateAccountSettingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public final void setMUser(User user) {
        Intrinsics.checkNotNullParameter(user, "<set-?>");
        this.mUser = user;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        initListener();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(0);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_setting_ui_PrivateAccountSettingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_setting_ui_PrivateAccountSettingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_setting_ui_PrivateAccountSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_setting_ui_PrivateAccountSettingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_setting_ui_PrivateAccountSettingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_setting_ui_PrivateAccountSettingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_setting_ui_PrivateAccountSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
        if (bottomSheetDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((bottomSheetDialog instanceof BottomSheetDialog) || (bottomSheetDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (bottomSheetDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(bottomSheetDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_setting_ui_PrivateAccountSettingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_setting_ui_PrivateAccountSettingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(bottomSheetDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                c2252541CzJ.LJIIIIZZ(bottomSheetDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(bottomSheetDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(bottomSheetDialog));
        }
    }

    public PrivateAccountSettingDialog(Activity activity, String str, String str2, String str3, String str4, Function1<? super Integer, Unit> function1) {
        super(activity, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f120ab5, true));
        this.activity = activity;
        this.mTitleText = str;
        this.mDescText = str2;
        this.mConfirmText = str3;
        this.mCancelText = str4;
        this.mCallback = function1;
    }
}
