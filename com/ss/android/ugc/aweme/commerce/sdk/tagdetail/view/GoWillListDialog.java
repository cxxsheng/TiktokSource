package com.ss.android.ugc.aweme.commerce.sdk.tagdetail.view;

import X.C047S;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C1873807Fl;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import Y.ACListenerS41S0100000_3;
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
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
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
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class GoWillListDialog extends Dialog {
    public static final C1873807Fl Companion = new Object() { // from class: X.07Fl
    };
    public final Handler handler;
    public final Function0<Unit> logEvent;
    public ConstraintLayout mContentContainer;
    public final Context mContext;
    public ImageView mDialogContainerBg;
    public LinearLayout mLinkContainer;
    public final Integer position;
    public final View view;

    public void com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Function0<Unit> getLogEvent() {
        return this.logEvent;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final Integer getPosition() {
        return this.position;
    }

    public final View getView() {
        return this.view;
    }

    private final void bindRouterSchema() {
        LinearLayout linearLayout = this.mLinkContainer;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS41S0100000_3(this, 297));
        }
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
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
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

    private final void setContent() {
        Integer num = this.position;
        if (num != null) {
            if (num.intValue() == 0) {
                ImageView imageView = this.mDialogContainerBg;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f081982);
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C047S.LIZ(214), C047S.LIZ(42));
                layoutParams.topMargin = C047S.LIZ(7);
                ConstraintLayout constraintLayout = this.mContentContainer;
                if (constraintLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, layoutParams);
                }
                bindRouterSchema();
                return;
            }
            if (num.intValue() != 1) {
                return;
            }
            ImageView imageView2 = this.mDialogContainerBg;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f081981);
            }
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C047S.LIZ(214), C047S.LIZ(42));
            layoutParams2.bottomMargin = C047S.LIZ(7);
            ConstraintLayout constraintLayout2 = this.mContentContainer;
            if (constraintLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams2);
            }
            bindRouterSchema();
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(GoWillListDialog goWillListDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(goWillListDialog, false);
        }
        goWillListDialog.com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(GoWillListDialog goWillListDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(goWillListDialog, true);
        }
        goWillListDialog.com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(GoWillListDialog goWillListDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(goWillListDialog, false);
        }
        goWillListDialog.com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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
        setContentView(R.layout.__res_0x7f0d07af);
        this.mDialogContainerBg = (ImageView) findViewById(R.id.zx4);
        this.mContentContainer = (ConstraintLayout) findViewById(R.id.zx5);
        this.mLinkContainer = (LinearLayout) findViewById(R.id.zx6);
        setDialog(getContext());
        setContent();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_tagdetail_view_GoWillListDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    private final void setDialog(Context context) {
        TagDetailCollectionButton tagDetailCollectionButton;
        int iIntValue;
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
            WindowManager.LayoutParams attributes = window.getAttributes();
            window.setGravity(8388661);
            attributes.width = -2;
            attributes.height = -2;
            View view = this.view;
            if ((view instanceof TagDetailCollectionButton) && (tagDetailCollectionButton = (TagDetailCollectionButton) view) != null) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(tagDetailCollectionButton, iArr);
                attributes.x = C047S.LIZ(12);
                Integer orNull = ArraysKt___ArraysKt.getOrNull(iArr, 1);
                if (orNull != null) {
                    iIntValue = orNull.intValue();
                } else {
                    iIntValue = 0;
                }
                attributes.y = iIntValue;
                int position = tagDetailCollectionButton.getPosition();
                if (position != 0) {
                    if (position != 1) {
                        attributes.y = 0;
                    } else {
                        attributes.y -= (C047S.LIZ(49) + C047S.LIZ(3)) + UIUtils.getStatusBarHeight(context);
                    }
                } else {
                    attributes.y += (tagDetailCollectionButton.getHeight() + C047S.LIZ(5)) - UIUtils.getStatusBarHeight(context);
                }
            }
            window.setAttributes(attributes);
            window.setBackgroundDrawableResource(R.color.transparent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoWillListDialog(Context mContext, Integer num, View view, Function0<Unit> function0) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        this.position = num;
        this.view = view;
        this.logEvent = function0;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.07Fk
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
        QmiHandler.setName2(transmitHandler, "GoWillListDialog_<init>_handler");
        this.handler = transmitHandler;
    }
}
