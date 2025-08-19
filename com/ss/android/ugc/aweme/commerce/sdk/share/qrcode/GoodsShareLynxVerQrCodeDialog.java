package com.ss.android.ugc.aweme.commerce.sdk.share.qrcode;

import X.C1090390eN8;
import X.C1093790eSc;
import X.C1254720ieB;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.DialogInterfaceOnDismissListenerC826280WMt;
import X.InterfaceC1094340eTV;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS710S0100000_24;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.pad_api.business.ug.IPadBusinessUGService;
import com.ss.android.ugc.aweme.pad_impl.business.ug.PadBusinessUGServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.utils.ShareQrCodeUtils;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy;
import com.ss.ugc.aweme.large_font_mode_api.scale.ViewZoomApiKt;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class GoodsShareLynxVerQrCodeDialog extends Dialog implements InterfaceC1094340eTV {
    public static final C1093790eSc Companion = new Object() { // from class: X.0eSc
    };
    public final C1090390eN8 cb;
    public final ShareQrcodeConfig config;
    public final Activity inContext;
    public ViewGroup rootView;
    public final SharePackage sharePackage;
    public final int viewHeighgt;

    private final int getRootViewId() {
        return R.layout.__res_0x7f0d07a9;
    }

    public void com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final C1090390eN8 getCb() {
        return this.cb;
    }

    public final ShareQrcodeConfig getConfig() {
        return this.config;
    }

    public final Activity getInContext() {
        return this.inContext;
    }

    public ViewGroup getRootView() {
        return this.rootView;
    }

    public final SharePackage getSharePackage() {
        return this.sharePackage;
    }

    public final int getViewHeighgt() {
        return this.viewHeighgt;
    }

    @Override // android.app.Dialog
    public void show() {
        C1090390eN8 c1090390eN8 = this.cb;
        if (c1090390eN8 != null) {
            c1090390eN8.LIZJ();
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface, X.InterfaceC1094340eTV
    public void dismiss() {
        this.config.getQrShowInfo().setDismiss(true);
        C1090390eN8 c1090390eN8 = this.cb;
        if (c1090390eN8 != null) {
            c1090390eN8.LIZLLL();
        }
        super.dismiss();
    }

    public final void init() {
        setWindowParams();
        setCanceledOnTouchOutside(this.config.getQrShowInfo().getCanceledOnTouchOutside());
    }

    public final void showChannelList() {
        ViewGroup rootView = getRootView();
        if (rootView != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.x4a);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().translationY(0.0f).setDuration(200L).start();
        }
    }

    public final void showQrAnimation() {
        ViewGroup rootView = getRootView();
        if (rootView != null) {
            getChildView(rootView).animate().translationY(getTranslateY(rootView, r1)).setDuration(200L).start();
        }
    }

    public final void setWindowParams() {
        int screenHeight = UIUtils.getScreenHeight(getContext());
        int statusBarHeight = UIUtils.getStatusBarHeight(getContext());
        IPadBusinessUGService iPadBusinessUGServiceLIZLLL = PadBusinessUGServiceImpl.LIZLLL();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLIZJ = iPadBusinessUGServiceLIZLLL.LIZJ(screenHeight - statusBarHeight, statusBarHeight, context);
        if (iLIZJ <= 0) {
            iLIZJ = -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dialogHeight ");
        sb.append(iLIZJ);
        CrashlyticsWrapper.log("CommonVerQrCodeDialog", StringBuilderCache.release(sb));
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setGravity(80);
            window.setBackgroundDrawableResource(android.R.color.transparent);
            window.getAttributes().gravity = 80;
        }
    }

    public final void initDialoglist() {
        ViewGroup rootView = getRootView();
        if (rootView != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.x4a);
            if (this.sharePackage.getExtras().getBoolean("is_market_panel", false)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                return;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            HorizontalScrollView horizontalScrollView = (HorizontalScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.share_container);
            Activity activity = this.inContext;
            ShareQrCodeUtils shareQrCodeUtils = ShareQrCodeUtils.LIZ;
            ShareQrcodeConfig shareQrcodeConfig = this.config;
            C1090390eN8 c1090390eN8 = this.cb;
            shareQrCodeUtils.getClass();
            horizontalScrollView.addView(ShareQrCodeUtils.LIZIZ(activity, shareQrcodeConfig, c1090390eN8));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.x1_), new View.OnClickListener() { // from class: X.04g8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1200904g8.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1200904g8 viewOnClickListenerC1200904g8, View view) {
                    String simpleName;
                    viewOnClickListenerC1200904g8.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1200904g8.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sha.qr.GoodsShareLynxVerQrCodeDialog$initDialoglist$1$1", "com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog$initDialoglist$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.04g9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1201004g9.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1201004g9 viewOnClickListenerC1201004g9, View view) {
                    String simpleName;
                    viewOnClickListenerC1201004g9.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1201004g9.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sha.qr.GoodsShareLynxVerQrCodeDialog$initDialoglist$1$2", "com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog$initDialoglist$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationY(UIUtils.dip2Px(activity, 184));
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.b5b);
            if (imageView != null) {
                if (TiktokSkinHelper.isNightMode()) {
                    imageView.setImageResource(R.drawable.__res_0x7f081263);
                } else {
                    imageView.setImageResource(R.drawable.__res_0x7f081262);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 1647));
            }
        }
    }

    @Override // X.InterfaceC1094340eTV
    public void anim(boolean z) {
        showChannelList();
    }

    public void setRootView(ViewGroup viewGroup) {
        this.rootView = viewGroup;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(GoodsShareLynxVerQrCodeDialog goodsShareLynxVerQrCodeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(goodsShareLynxVerQrCodeDialog, false);
        }
        goodsShareLynxVerQrCodeDialog.com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(GoodsShareLynxVerQrCodeDialog goodsShareLynxVerQrCodeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(goodsShareLynxVerQrCodeDialog, true);
        }
        goodsShareLynxVerQrCodeDialog.com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(GoodsShareLynxVerQrCodeDialog goodsShareLynxVerQrCodeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(goodsShareLynxVerQrCodeDialog, false);
        }
        goodsShareLynxVerQrCodeDialog.com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog__onStop$___twin___();
    }

    private final ViewGroup getChildView(ViewGroup viewGroup) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.x1_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC1094340eTV
    public void setDismissListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this, new ADListenerS710S0100000_24(listener, 5));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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
    public void setCanceledOnTouchOutside(boolean z) {
        ViewGroup rootView;
        if (z && (rootView = getRootView()) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.x5w);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1648));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.x1_), new View.OnClickListener() { // from class: X.04gA
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1201104gA.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1201104gA viewOnClickListenerC1201104gA, View view) {
                    String simpleName;
                    viewOnClickListenerC1201104gA.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1201104gA.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sha.qr.GoodsShareLynxVerQrCodeDialog$setCanceledOnTouchOutside$1$2", "com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog$setCanceledOnTouchOutside$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.x4a);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: X.04gB
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1201204gB.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1201204gB viewOnClickListenerC1201204gB, View view) {
                        String simpleName;
                        viewOnClickListenerC1201204gB.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1201204gB.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sha.qr.GoodsShareLynxVerQrCodeDialog$setCanceledOnTouchOutside$1$3$1", "com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog$setCanceledOnTouchOutside$1$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
        ViewGroup viewGroup;
        super.onCreate(bundle);
        View viewInflate = LayoutInflater.from(getContext()).inflate(getRootViewId(), new FrameLayout(getContext()));
        ViewGroup viewGroup2 = null;
        if ((viewInflate instanceof ViewGroup) && (viewGroup = (ViewGroup) viewInflate) != null) {
            ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.x1_)).addView(this.config.getDymModel().LIZ());
            viewGroup2 = viewGroup;
        }
        setRootView(viewGroup2);
        ViewGroup rootView = getRootView();
        if (rootView == null) {
            rootView = new FrameLayout(this.inContext);
        }
        setContentView(rootView);
        ViewGroup rootView2 = getRootView();
        if (rootView2 != null) {
            ViewZoomApiKt.LIZIZ(rootView2, NoZoomStrategy.NO_VIEW_ZOOM);
        }
        init();
        initDialoglist();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_commerce_sdk_share_qrcode_GoodsShareLynxVerQrCodeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(Dialog dialog, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && C1254720ieB.LIZIZ) {
            onDismissListener = new DialogInterfaceOnDismissListenerC826280WMt(onDismissListener);
        }
        super.setOnDismissListener(onDismissListener);
    }

    private final int getTranslateY(ViewGroup viewGroup, ViewGroup viewGroup2) {
        return -((int) UIUtils.dip2Px(viewGroup.getContext(), 183));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodsShareLynxVerQrCodeDialog(Activity inContext, ShareQrcodeConfig config, int i, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        super(inContext, config.getQrShowInfo().a);
        Intrinsics.checkNotNullParameter(inContext, "inContext");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.inContext = inContext;
        this.config = config;
        this.viewHeighgt = i;
        this.cb = c1090390eN8;
        this.sharePackage = sharePackage;
    }
}
