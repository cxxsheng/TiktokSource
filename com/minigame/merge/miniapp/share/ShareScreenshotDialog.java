package com.minigame.merge.miniapp.share;

import X.C0IZ9;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C482310Ip0;
import X.C491340J8n;
import X.C492840JEh;
import Y.ACListenerS48S0100000_11;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.network.DigestUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.ui.statusbar.StatusBarManager;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.minigame.merge.miniapp.dialog.NoLeakDialog;
import com.ss.android.ugc.aweme.R;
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
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class ShareScreenshotDialog extends NoLeakDialog {
    public static final C491340J8n Companion = new Object() { // from class: X.0J8n
    };
    public final BdpAppContext appContext;
    public final Function1<String, Unit> shareClickListener;
    public String shareId;
    public final Bitmap snapshot;

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_minigame_merge_miniapp_share_ShareScreenshotDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        BdpAppContext bdpAppContext = this.appContext;
        int i = C482310Ip0.LIZIZ;
        C0IZ9.LIZ("mp_screenshot_transfer_module_show", bdpAppContext, null, null).LIZ();
    }

    private final void initView() {
        RoundedImageView roundedImageView = (RoundedImageView) findViewById(R.id.x51);
        roundedImageView.setCornerRadius(C492840JEh.LIZ(getContext(), 8.0f));
        roundedImageView.setImageBitmap(this.snapshot);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.x50), new ACListenerS48S0100000_11(this, 19));
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_share_ShareScreenshotDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(NoLeakDialog noLeakDialog) {
        super.show();
        DialogLancet.injectIfEnable(noLeakDialog);
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_share_ShareScreenshotDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(NoLeakDialog noLeakDialog) {
        INVOKESPECIAL_com_minigame_merge_miniapp_share_ShareScreenshotDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(noLeakDialog);
        C1254790ieI.LIZ(noLeakDialog);
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_share_ShareScreenshotDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(NoLeakDialog noLeakDialog) {
        Intrinsics.checkNotNull(noLeakDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(noLeakDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(noLeakDialog);
        }
        INVOKESPECIAL_com_minigame_merge_miniapp_share_ShareScreenshotDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(noLeakDialog);
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_share_ShareScreenshotDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(NoLeakDialog noLeakDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_minigame_merge_miniapp_share_ShareScreenshotDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(noLeakDialog);
        } else {
            ModalEventMonitor.record(3, noLeakDialog.getClass().getName());
            INVOKESPECIAL_com_minigame_merge_miniapp_share_ShareScreenshotDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(noLeakDialog);
        }
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_share_ShareScreenshotDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(NoLeakDialog noLeakDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_minigame_merge_miniapp_share_ShareScreenshotDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(noLeakDialog);
        if (noLeakDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((noLeakDialog instanceof BottomSheetDialog) || (noLeakDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (noLeakDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(noLeakDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(noLeakDialog);
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_share_ShareScreenshotDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(NoLeakDialog noLeakDialog) {
        INVOKESPECIAL_com_minigame_merge_miniapp_share_ShareScreenshotDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(noLeakDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((noLeakDialog instanceof Dialog) && noLeakDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(noLeakDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (noLeakDialog instanceof Dialog) && noLeakDialog != null) {
                c2252541CzJ.LJIIIIZZ(noLeakDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (noLeakDialog instanceof Dialog) && noLeakDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(noLeakDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (noLeakDialog instanceof Dialog) && noLeakDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(noLeakDialog));
        }
    }

    private final String generateScreenshotShareId(BdpAppContext bdpAppContext) {
        IAppInfo appInfo;
        String appId;
        BdpHostInfo hostInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
        String str = "";
        String deviceId = hostInfo.getDeviceId("");
        String appId2 = hostInfo.getAppId();
        if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null && (appId = appInfo.getAppId()) != null) {
            str = appId;
        }
        String strValueOf = String.valueOf(System.nanoTime());
        DigestUtil digestUtil = DigestUtil.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(deviceId);
        sb.append(appId2);
        sb.append(str);
        sb.append(strValueOf);
        byte[] bytes = StringBuilderCache.release(sb).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strMd5Hex = digestUtil.md5Hex(bytes);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("genScreenshotShareId, shareId = ");
        sb2.append(strMd5Hex);
        BdpLogger.i("ShareScreenshotDialog", StringBuilderCache.release(sb2));
        return strMd5Hex;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        boolean z;
        Window window;
        final View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        WindowManager.LayoutParams attributes;
        float f;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d24a4);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setWindowAnimations(R.style.__res_0x7f12095e);
        }
        if (getContext().getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        Window window3 = getWindow();
        if (window3 != null && (attributes = window3.getAttributes()) != null) {
            attributes.width = -2;
            attributes.height = -2;
            attributes.gravity = 8388659;
            attributes.x = C492840JEh.LIZ(getContext(), 12.0f);
            Context context = getContext();
            if (z) {
                f = 88.0f;
            } else {
                f = 253.0f;
            }
            attributes.y = C492840JEh.LIZ(context, f);
        }
        if (z && (window = getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Runnable() { // from class: X.0J8m
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new int[2]);
                    View view = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                    view.setX((view.getX() + StatusBarManager.getStatusBarHeight(this.getContext())) - r3[0]);
                }
            });
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setBackgroundDrawable(new ColorDrawable(0));
        }
        setCanceledOnTouchOutside(true);
        this.shareId = generateScreenshotShareId(this.appContext);
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ShareScreenshotDialog(BdpAppContext appContext, Context context, Bitmap snapshot, Function1<? super String, Unit> shareClickListener) {
        super(context);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(shareClickListener, "shareClickListener");
        this.appContext = appContext;
        this.snapshot = snapshot;
        this.shareClickListener = shareClickListener;
    }
}
