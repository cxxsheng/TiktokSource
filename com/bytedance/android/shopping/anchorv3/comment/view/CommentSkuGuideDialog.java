package com.bytedance.android.shopping.anchorv3.comment.view;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C357840Dtj;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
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
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class CommentSkuGuideDialog extends Dialog {
    public FrameLayout dialogContainer;
    public final Handler handler;
    public final Context mContext;
    public final View view;

    public void com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final View getView() {
        return this.view;
    }

    @Override // android.app.Dialog
    public void show() {
        Activity activity;
        Context context = this.mContext;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity != null && activity.isFinishing()) {
            return;
        }
        INVOKESPECIAL_com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        this.handler.sendEmptyMessageDelayed(1, 5000L);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        Activity activity;
        Activity activity2;
        Context context = this.mContext;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity != null && activity.isFinishing()) {
            return;
        }
        Context context2 = this.mContext;
        if ((context2 instanceof Activity) && (activity2 = (Activity) context2) != null && activity2.isDestroyed()) {
            return;
        }
        super.cancel();
        QmiHandler.removeMessages2(this.handler, 1);
    }

    private final void setDialog() {
        int iIntValue;
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 48;
            attributes.width = -2;
            attributes.height = -2;
            View view = this.view;
            if (view != null) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                Integer orNull = ArraysKt___ArraysKt.getOrNull(iArr, 1);
                if (orNull != null) {
                    iIntValue = orNull.intValue();
                } else {
                    iIntValue = 0;
                }
                attributes.y = iIntValue;
                attributes.y = iIntValue + ((view.getHeight() + C357840Dtj.LIZIZ(7)) - UIUtils.getStatusBarHeight(getContext()));
            }
            window.setAttributes(attributes);
            window.setBackgroundDrawableResource(R.color.transparent);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CommentSkuGuideDialog commentSkuGuideDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commentSkuGuideDialog, false);
        }
        commentSkuGuideDialog.com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog__hide$___twin___();
    }

    public static void com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CommentSkuGuideDialog commentSkuGuideDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commentSkuGuideDialog, true);
        }
        commentSkuGuideDialog.com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CommentSkuGuideDialog commentSkuGuideDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commentSkuGuideDialog, false);
        }
        commentSkuGuideDialog.com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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
        setContentView(R.layout.__res_0x7f0d0d0b);
        this.dialogContainer = (FrameLayout) findViewById(R.id.ecy);
        setDialog();
        FrameLayout frameLayout = this.dialogContainer;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 846));
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_shopping_anchorv3_comment_view_CommentSkuGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentSkuGuideDialog(Context mContext, View view) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        this.view = view;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.05dR
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message it) {
                try {
                    StackCarrier.replay(it);
                    Intrinsics.checkNotNullParameter(it, "it");
                    boolean z = true;
                    if (it.what == 1) {
                        this.a.cancel();
                    } else {
                        z = false;
                    }
                    return z;
                } finally {
                    StackCarrier.restore();
                }
            }
        });
        QmiHandler.setName2(transmitHandler, "CommentSkuGuideDialog_<init>_handler");
        this.handler = transmitHandler;
    }
}
