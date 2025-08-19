package com.ss.android.ugc.aweme.im.sdk.view;

import X.C1254790ieI;
import X.C15AS;
import X.C1865307Ce;
import X.C20433614qh;
import X.C20451014tV;
import X.C20451114tW;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C298060BfV;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS50S0100000_13;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.util.Pair;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.api.exp.IMDBReconstructSetting;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.ttm.player.MediaPlayer;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class IMDBErrorViewDialog extends BaseBottomShareDialog {
    public static final C298060BfV Companion = new C298060BfV();
    public static boolean enable = true;
    public static boolean isFirstCheck = true;
    public final Activity activity;
    public ImageView cancelView;
    public TextView confirmBtn;
    public TextView ignoreBtn;
    public boolean isContinueRepair;

    @JvmStatic
    public static final void logAction(int i, Map<String, ? extends Object> map) {
        Companion.getClass();
        C298060BfV.LIZ(i, map);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d16a7;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final boolean isContinueRepair() {
        return this.isContinueRepair;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_view_IMDBErrorViewDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        enable = false;
    }

    public final boolean isNetAvailable() {
        try {
            C15AS network = PlatformAbility.LIZIZ.getNetwork();
            Activity activity = this.activity;
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
            return network.LJIIJJI(activity);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.v.imd18", "isnet1ava", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        super.initView();
        this.cancelView = (ImageView) findViewById(R.id.fpr);
        this.ignoreBtn = (TextView) findViewById(R.id.fpl);
        this.confirmBtn = (TextView) findViewById(R.id.fpm);
        ImageView imageView = this.cancelView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS43S0100000_6(this, 512));
        }
        TextView textView = this.ignoreBtn;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS43S0100000_6(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        }
        TextView textView2 = this.confirmBtn;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS50S0100000_13(this, 195));
        }
    }

    public final void setContinueRepair(boolean z) {
        this.isContinueRepair = z;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_view_IMDBErrorViewDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        super.show();
        DialogLancet.injectIfEnable(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_view_IMDBErrorViewDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_view_IMDBErrorViewDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseBottomShareDialog);
        C1254790ieI.LIZ(baseBottomShareDialog);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCancelable(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMDBErrorViewDialog(Activity activity) {
        super(activity, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        initView();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_view_IMDBErrorViewDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        Intrinsics.checkNotNull(baseBottomShareDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseBottomShareDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(baseBottomShareDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_view_IMDBErrorViewDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_view_IMDBErrorViewDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseBottomShareDialog baseBottomShareDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_view_IMDBErrorViewDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseBottomShareDialog);
        } else {
            ModalEventMonitor.record(3, baseBottomShareDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_view_IMDBErrorViewDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseBottomShareDialog);
        }
    }

    @JvmStatic
    public static final void refreshCount(boolean z) {
        Companion.getClass();
        C20451014tV c20451014tVLIZ = C20451114tW.LIZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        c20451014tVLIZ.getClass();
        C20433614qh.LJI().LJJL(jCurrentTimeMillis);
    }

    public final void showWithArgs(boolean z) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
        this.isContinueRepair = z;
        Companion.getClass();
        C20451014tV c20451014tVLIZ = C20451114tW.LIZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        c20451014tVLIZ.getClass();
        C20433614qh.LJI().LJJL(jCurrentTimeMillis);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_view_IMDBErrorViewDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_view_IMDBErrorViewDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseBottomShareDialog);
        if (baseBottomShareDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((baseBottomShareDialog instanceof BottomSheetDialog) || (baseBottomShareDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (baseBottomShareDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(baseBottomShareDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_view_IMDBErrorViewDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_view_IMDBErrorViewDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseBottomShareDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((baseBottomShareDialog instanceof Dialog) && baseBottomShareDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(baseBottomShareDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (baseBottomShareDialog instanceof Dialog) && baseBottomShareDialog != null) {
                c2252541CzJ.LJIIIIZZ(baseBottomShareDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (baseBottomShareDialog instanceof Dialog) && baseBottomShareDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(baseBottomShareDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (baseBottomShareDialog instanceof Dialog) && baseBottomShareDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(baseBottomShareDialog));
        }
    }

    @JvmStatic
    public static final boolean canShow(boolean z) {
        Companion.getClass();
        C20451114tW.LIZ().getClass();
        Pair<Long, Long> pairLJJLIIIJ = C20433614qh.LJI().LJJLIIIJ();
        Long l = (Long) pairLJJLIIIJ.first;
        Long l2 = (Long) pairLJJLIIIJ.second;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNull(l2);
        long jLongValue = jCurrentTimeMillis - l2.longValue();
        if (!z) {
            if (l.longValue() + 1 < IMDBReconstructSetting.getDialogMaxShowTimes() && jLongValue > IMDBReconstructSetting.getDialogInterval()) {
                return true;
            }
            return false;
        }
        long jLongValue2 = l.longValue() + 1;
        IMDBReconstructSetting iMDBReconstructSetting = IMDBReconstructSetting.INSTANCE;
        if (jLongValue2 < iMDBReconstructSetting.getContinueRepairDialogMaxShowTimes() && jLongValue > iMDBReconstructSetting.getContinueRepairDialogInterval()) {
            return true;
        }
        return false;
    }
}
