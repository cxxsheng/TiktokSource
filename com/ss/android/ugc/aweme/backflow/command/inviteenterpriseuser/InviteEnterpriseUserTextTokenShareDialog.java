package com.ss.android.ugc.aweme.backflow.command.inviteenterpriseuser;

import X.C08G0;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1362860lSb;
import X.C1865307Ce;
import X.C20681215pX;
import X.C20681315pY;
import X.C20681515pa;
import X.C20681715pc;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.C819590Vyk;
import X.InterfaceC20669315nc;
import X.InterfaceC20681015pV;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS722S0100000_42;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.AvatarWithBorderView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.action.BaseCopyAction;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class InviteEnterpriseUserTextTokenShareDialog extends Dialog implements InterfaceC20681015pV {
    public static final C20681515pa Companion = new Object() { // from class: X.15pa
    };
    public final Activity mActivity;
    public AvatarWithBorderView mAvatarImageView;
    public String mChannelKey;
    public final Lazy mDelegate$delegate;
    public final String mEnterFrom;
    public boolean mIsViewValid;
    public final Lazy mPresenter$delegate;
    public View mRootView;
    public TextView mTextTokenTextView;
    public final C20681715pc mTokenShareParam;

    public void com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    public boolean isAutoMode() {
        return false;
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // X.InterfaceC20681015pV
    public void setPresenter(InterfaceC20669315nc interfaceC20669315nc) {
    }

    @Override // X.InterfaceC20681015pV
    public boolean isViewValid() {
        return this.mIsViewValid;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mIsViewValid = false;
    }

    private final C20681315pY getMDelegate() {
        return (C20681315pY) this.mDelegate$delegate.getValue();
    }

    public final C20681215pX getMPresenter() {
        return (C20681215pX) this.mPresenter$delegate.getValue();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        C20681315pY mDelegate = getMDelegate();
        View rootView = this.mRootView;
        if (rootView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            rootView = null;
        }
        mDelegate.getClass();
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        TimonTransmit.android_view_View_post(rootView, new C08G0(rootView, false));
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "InviteEnterpriseUserTextTokenShareDialog_dismiss");
        transmitHandler.postDelayed(new Runnable() { // from class: X.15pZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*android.app.Dialog*/.dismiss();
            }
        }, 100L);
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C20681315pY mDelegate = getMDelegate();
        View rootView = this.mRootView;
        if (rootView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            rootView = null;
        }
        mDelegate.getClass();
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        TimonTransmit.android_view_View_post(rootView, new C08G0(rootView, true));
    }

    @Override // X.InterfaceC20681015pV
    public void setGeneratingState() {
        TextView textView = this.mTextTokenTextView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextTokenTextView");
            textView = null;
        }
        textView.setAlpha(0.34f);
        textView.setPadding(0, 0, 0, 0);
        C20681315pY mDelegate = getMDelegate();
        mDelegate.LIZLLL.setClickable(false);
        mDelegate.LJII.setText(R.string.__res_0x7f114f50);
        mDelegate.LJII.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(mDelegate.LIZ.getResources(), R.color.TextReverse3));
        mDelegate.LJIIIIZZ.setVisibility(8);
        mDelegate.LJ.setEnabled(false);
        mDelegate.LJ.setAlpha(0.5f);
        mDelegate.LJFF.setEnabled(false);
        mDelegate.LJFF.setAlpha(0.5f);
    }

    @Override // X.InterfaceC20681015pV
    public void setGeneratedOKState() {
        TextView textView = this.mTextTokenTextView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextTokenTextView");
            textView = null;
        }
        textView.setAlpha(1.0f);
        textView.setPadding(0, 0, 0, 0);
        C20681315pY mDelegate = getMDelegate();
        mDelegate.LIZLLL.setClickable(false);
        mDelegate.LJIIIIZZ.setVisibility(0);
        mDelegate.LJIIIIZZ.setImageResource(R.drawable.__res_0x7f0828b6);
        mDelegate.LJII.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(mDelegate.LIZ.getResources(), R.color.TextReverse3));
        mDelegate.LJII.setText(R.string.__res_0x7f114f4d);
        mDelegate.LJ.setEnabled(true);
        mDelegate.LJ.setAlpha(1.0f);
        mDelegate.LJFF.setEnabled(true);
        mDelegate.LJFF.setAlpha(1.0f);
        QrCodeSaveEvent qrCodeSaveEvent = new QrCodeSaveEvent();
        qrCodeSaveEvent.LJIJJ = this.mEnterFrom;
        qrCodeSaveEvent.LJIJJLI = this.mChannelKey;
        qrCodeSaveEvent.LJIL = "code";
        qrCodeSaveEvent.post();
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", this.mEnterFrom);
        eventMapBuilder.appendParam("platform", this.mChannelKey);
        eventMapBuilder.appendParam("qr_code_type", "code");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("qr_code_generate", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.backflow.command.inviteenterpriseuser.InviteEnterpriseUserTextTokenShareDialog", "com.ss.android.ugc.aweme.backflow.command.inviteenterpriseuser.InviteEnterpriseUserTextTokenShareDialog", "setGeneratedOKState", "()V", "0");
    }

    public final void initView() {
        if (getWindow() != null) {
            setCanceledOnTouchOutside(true);
        }
        View viewFindViewById = findViewById(R.id.dialog_root);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.mRootView = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.mAvatarImageView = (AvatarWithBorderView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id._0el_res_0x7f0aac1d);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.mTextTokenTextView = textView;
        AvatarWithBorderView avatarWithBorderView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextTokenTextView");
            textView = null;
        }
        try {
            textView.setTypeface(Typeface.createFromAsset(textView.getContext().getAssets(), "DINCond-BoldAlternate.otf"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.inv1.inv12", "inv", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C20681315pY mDelegate = getMDelegate();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mDelegate.LIZLLL, new ACListenerS40S0100000_2(mDelegate, 1463));
        CommandSendItem commandSendItem = mDelegate.LJ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commandSendItem, new ACListenerS40S0100000_2(mDelegate, 1464));
        commandSendItem.setIcon(R.drawable.__res_0x7f0828b8);
        commandSendItem.setText(R.string.__res_0x7f1181bb);
        CommandSendItem commandSendItem2 = mDelegate.LJFF;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commandSendItem2, new ACListenerS40S0100000_2(mDelegate, 1465));
        commandSendItem2.setIcon(R.drawable.__res_0x7f0828b7);
        mDelegate.LJFF.setText(R.string.__res_0x7f1181ba);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mDelegate.LJI, new ACListenerS40S0100000_2(mDelegate, 1466));
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.15pW
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.getMPresenter().LIZ.LIZLLL();
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS722S0100000_42(this, 2));
        AvatarWithBorderView avatarWithBorderView2 = this.mAvatarImageView;
        if (avatarWithBorderView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarImageView");
        } else {
            avatarWithBorderView = avatarWithBorderView2;
        }
        FrescoHelper.LJIIJJI(AccountProxyService.userService().getCurUser().getAvatarThumb(), avatarWithBorderView);
        if (TextUtils.equals(this.mTokenShareParam.LIZ, "qq")) {
            findViewById(R.id.f3p).setVisibility(0);
            findViewById(R.id.f41).setVisibility(8);
        } else {
            findViewById(R.id.f3p).setVisibility(8);
            findViewById(R.id.f41).setVisibility(0);
        }
        String str = this.mTokenShareParam.LJFF;
        if (str != null && str.length() != 0) {
            ((TextView) findViewById(R.id.title)).setText(this.mTokenShareParam.LJFF);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(InviteEnterpriseUserTextTokenShareDialog inviteEnterpriseUserTextTokenShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(inviteEnterpriseUserTextTokenShareDialog, false);
        }
        inviteEnterpriseUserTextTokenShareDialog.com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(InviteEnterpriseUserTextTokenShareDialog inviteEnterpriseUserTextTokenShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(inviteEnterpriseUserTextTokenShareDialog, true);
        }
        inviteEnterpriseUserTextTokenShareDialog.com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(InviteEnterpriseUserTextTokenShareDialog inviteEnterpriseUserTextTokenShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(inviteEnterpriseUserTextTokenShareDialog, false);
        }
        inviteEnterpriseUserTextTokenShareDialog.com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0b95);
        initView();
        this.mIsViewValid = true;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    @Override // X.InterfaceC20681015pV
    public void showDummyTextToken(String dummyTextToken) {
        Intrinsics.checkNotNullParameter(dummyTextToken, "dummyTextToken");
        TextView textView = this.mTextTokenTextView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextTokenTextView");
            textView = null;
        }
        textView.setText(dummyTextToken);
    }

    @Override // X.InterfaceC20681015pV
    public void showTextToken(String textToken) {
        Intrinsics.checkNotNullParameter(textToken, "textToken");
        TextView textView = this.mTextTokenTextView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextTokenTextView");
            textView = null;
        }
        textView.setText(textToken);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_inviteenterpriseuser_InviteEnterpriseUserTextTokenShareDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    @Override // X.InterfaceC20681015pV
    public void setGenerateFailState(Throwable th) {
        TextView textView = this.mTextTokenTextView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextTokenTextView");
            textView = null;
        }
        textView.setAlpha(1.0f);
        textView.setPadding(0, (int) UIUtils.dip2Px(textView.getContext(), 4.0f), 0, 0);
        C20681315pY mDelegate = getMDelegate();
        mDelegate.LIZLLL.setClickable(true);
        C1362860lSb.LIZJ(mDelegate.LIZLLL);
        mDelegate.LJIIIIZZ.setImageResource(R.drawable.__res_0x7f0828b5);
        mDelegate.LJIIIIZZ.setVisibility(0);
        mDelegate.LJII.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(mDelegate.LIZ.getResources(), R.color.__res_0x7f060156));
        mDelegate.LJII.setText(R.string.__res_0x7f114f4c);
        if (th != null) {
            C819590Vyk.LJ(getContext(), th);
        }
    }

    public final void onClick(View view) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        int id = view.getId();
        if (id != R.id.f41 && id != R.id.f3p) {
            if (id == R.id.ui1) {
                if (!(!TextUtils.isEmpty(getMPresenter().LIZ.LIZLLL))) {
                    getMPresenter().LIZ.LIZLLL();
                    return;
                }
                return;
            } else {
                if (id != R.id.close) {
                    return;
                }
                dismiss();
                return;
            }
        }
        if (view.getId() == R.id.f41) {
            str = "weixin";
        } else {
            str = "qq";
        }
        this.mChannelKey = str;
        if (!TextUtils.isEmpty(getMPresenter().LIZ.LIZLLL)) {
            BaseCopyAction baseCopyAction = new BaseCopyAction(16, "", false);
            String strLIZ = getMPresenter().LIZ.LIZ();
            Intrinsics.checkNotNullExpressionValue(strLIZ, "getShareTextWithToken(...)");
            baseCopyAction.LIZ(this.mActivity, strLIZ);
            ShareHelper.goShareChannelMainPage(ShareManager.inst().getShareItem(this.mChannelKey), this.mActivity);
            dismiss();
        } else {
            getMPresenter().LIZ.LIZLLL();
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", this.mEnterFrom);
        eventMapBuilder.appendParam("platform", this.mChannelKey);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_profile_friends", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.backflow.command.inviteenterpriseuser.InviteEnterpriseUserTextTokenShareDialog", "com.ss.android.ugc.aweme.backflow.command.inviteenterpriseuser.InviteEnterpriseUserTextTokenShareDialog", "onClick", "(Landroid/view/View;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InviteEnterpriseUserTextTokenShareDialog(Context context, String mEnterFrom, C20681715pc mTokenShareParam) {
        super(context, R.style.__res_0x7f120946);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mEnterFrom, "mEnterFrom");
        Intrinsics.checkNotNullParameter(mTokenShareParam, "mTokenShareParam");
        this.mEnterFrom = mEnterFrom;
        this.mTokenShareParam = mTokenShareParam;
        this.mActivity = (Activity) context;
        this.mChannelKey = "";
        this.mPresenter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 122));
        this.mDelegate$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS567S0200000_42(context, this, 15));
    }
}
