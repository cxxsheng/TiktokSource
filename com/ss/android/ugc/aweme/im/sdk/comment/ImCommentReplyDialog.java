package com.ss.android.ugc.aweme.im.sdk.comment;

import X.C0BC3;
import X.C0MPG;
import X.C1039430d2w;
import X.C1220130hkO;
import X.C1254790ieI;
import X.C15OV;
import X.C1720800ulv;
import X.C1843530xxs;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C579200Mgt;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS50S0100000_13;
import android.app.Dialog;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.im.sdk.chat.ToastLengthFilter;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class ImCommentReplyDialog extends AppCompatDialog {
    public AvatarImageView avatarView;
    public DmtTextView commentView;
    public EditText editTextLeaveMsg;
    public final C0MPG imComment;
    public final C0BC3 mCancelAction;
    public final C0BC3 mConfirmAction;
    public View mRootView;
    public DmtTextView sendBtn;
    public Button shareCancel;
    public Button shareConfirm;
    public DmtTextView userNameView;
    public ImageView verifyView;

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        hideKeyboard();
        super.cancel();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        hideKeyboard();
        super.dismiss();
    }

    private void hideKeyboard() {
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(this.editTextLeaveMsg.getWindowToken(), 0);
    }

    @Override // android.app.Dialog
    public void show() {
        EditText editText;
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_comment_ImCommentReplyDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        getWindow().setLayout(-1, -2);
        if (C1039430d2w.LIZ && (editText = this.editTextLeaveMsg) != null) {
            editText.requestFocus();
        }
        C1220130hkO.LJ(0, this.editTextLeaveMsg);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_comment_ImCommentReplyDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_comment_ImCommentReplyDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_comment_ImCommentReplyDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    public ImCommentReplyDialog(C15OV c15ov) {
        super(c15ov.LIZ);
        this.imComment = c15ov.LIZIZ;
        this.mCancelAction = c15ov.LIZJ;
        this.mConfirmAction = c15ov.LIZLLL;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_comment_ImCommentReplyDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_comment_ImCommentReplyDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_comment_ImCommentReplyDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_comment_ImCommentReplyDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_comment_ImCommentReplyDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_comment_ImCommentReplyDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_comment_ImCommentReplyDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_comment_ImCommentReplyDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_comment_ImCommentReplyDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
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
        requestWindowFeature(1);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1791, (ViewGroup) null);
        this.mRootView = viewInflate;
        setContentView(viewInflate);
        setCancelable(false);
        this.commentView = (DmtTextView) findViewById(R.id.d9u);
        this.avatarView = (AvatarImageView) findViewById(R.id.bed);
        this.verifyView = (ImageView) findViewById(R.id._3_8_res_0x7f0ac488);
        this.userNameView = (DmtTextView) findViewById(R.id.user_name);
        this.editTextLeaveMsg = (EditText) findViewById(R.id.hgd);
        this.shareCancel = (Button) findViewById(R.id.x1x);
        this.shareConfirm = (Button) findViewById(R.id.x15);
        this.sendBtn = (DmtTextView) findViewById(R.id.xtm);
        IMUser iMUser = this.imComment.LJII;
        this.commentView.setText(getContext().getResources().getString(R.string.__res_0x7f113e60, this.imComment.LJI));
        ImFrescoHelper.LIZ(this.avatarView, iMUser.getAvatarThumb(), "ImCommentReplyDialog");
        this.userNameView.setText(C579200Mgt.LJII("contact.name.comment_reply", iMUser, null));
        C1843530xxs.LIZ(this.verifyView, iMUser);
        C1720800ulv.LIZIZ(this.shareCancel);
        C1720800ulv.LIZIZ(this.shareConfirm);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.shareCancel, new ACListenerS43S0100000_6(this, 505));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.shareConfirm, new ACListenerS50S0100000_13(this, 182));
        this.editTextLeaveMsg.setFilters(new InputFilter[]{new ToastLengthFilter(Constants.LIZIZ)});
        this.editTextLeaveMsg.setOnKeyListener(new View.OnKeyListener() { // from class: X.15OW
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return i == 66;
            }
        });
    }

    public /* synthetic */ ImCommentReplyDialog(C15OV c15ov, ACListenerS43S0100000_6 aCListenerS43S0100000_6) {
        this(c15ov);
    }
}
