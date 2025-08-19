package com.ss.android.ugc.aweme.poi.share.qrcode.lynx;

import X.C1090390eN8;
import X.C1093820eSf;
import X.C1254720ieB;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C1I11;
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
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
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
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.business.ug.PadBusinessUGServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy;
import com.ss.ugc.aweme.large_font_mode_api.scale.ViewZoomApiKt;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PoiLynxQrCodeDialog extends Dialog implements InterfaceC1094340eTV {
    public static final C1093820eSf Companion = new Object() { // from class: X.0eSf
    };
    public final C1090390eN8 cb;
    public final ShareQrcodeConfig config;
    public final Activity inContext;
    public Observer<C1I11> mConfigurationObserver;
    public ViewGroup rootView;
    public ShareTemplateView shareTemplateView;
    public final int viewHeighgt;

    private final int getRootViewId() {
        return R.layout.__res_0x7f0d33cb;
    }

    public void com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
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

    public final int getViewHeighgt() {
        return this.viewHeighgt;
    }

    public final void init() {
        setWindowParams();
        setCanceledOnTouchOutside(this.config.getQrShowInfo().getCanceledOnTouchOutside());
    }

    @Override // android.app.Dialog
    public void show() {
        C1090390eN8 c1090390eN8 = this.cb;
        if (c1090390eN8 != null) {
            c1090390eN8.LIZJ();
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        IPadCommonServiceDelegate.INSTANCE.LJIIIIZZ(new ALambdaS855S0100000_24(this, 670));
    }

    @Override // android.app.Dialog, android.content.DialogInterface, X.InterfaceC1094340eTV
    public void dismiss() {
        this.config.getQrShowInfo().setDismiss(true);
        C1090390eN8 c1090390eN8 = this.cb;
        if (c1090390eN8 != null) {
            c1090390eN8.LIZLLL();
        }
        super.dismiss();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<C1I11> observer = this.mConfigurationObserver;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJJ(observer);
        this.mConfigurationObserver = null;
    }

    public final void showChannelList() {
        ViewGroup rootView = getRootView();
        if (rootView != null) {
            getChildView(rootView).animate().translationY(getTranslateY(rootView, r1)).setDuration(200L).start();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.x4a);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().translationY(0.0f).setDuration(200L).start();
        }
    }

    public final void initDialoglist() {
        ViewGroup rootView = getRootView();
        if (rootView != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.x4a);
            HorizontalScrollView horizontalScrollView = (HorizontalScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.share_container);
            Activity activity = this.inContext;
            horizontalScrollView.addView(ShareUtilImpl.LJJJLIIL().LJII(activity, this.config, this.cb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.x1_), new View.OnClickListener() { // from class: X.04he
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1210304he.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1210304he viewOnClickListenerC1210304he, View view) {
                    String simpleName;
                    viewOnClickListenerC1210304he.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1210304he.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sha.qr.ly.PoiLynxQrCodeDialog$initDialoglist$1$1", "com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog$initDialoglist$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.04hf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1210404hf.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1210404hf viewOnClickListenerC1210404hf, View view) {
                    String simpleName;
                    viewOnClickListenerC1210404hf.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1210404hf.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sha.qr.ly.PoiLynxQrCodeDialog$initDialoglist$1$2", "com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog$initDialoglist$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationY(UIUtils.dip2Px(activity, 184));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.b5b);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 3403));
            }
            ShareTemplateView shareTemplateView = this.shareTemplateView;
            if (shareTemplateView != null) {
                shareTemplateView.setCloseCallBack(new ALambdaS855S0100000_24(this, 669));
            }
        }
    }

    public final void setWindowParams() {
        int iMax = Math.max(ScreenUtils.getScreenHeight(getContext()), ScreenUtils.getScreenWidth(getContext()));
        int statusBarHeight = UIUtils.getStatusBarHeight(getContext());
        IPadBusinessUGService iPadBusinessUGServiceLIZLLL = PadBusinessUGServiceImpl.LIZLLL();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLIZJ = iPadBusinessUGServiceLIZLLL.LIZJ(iMax - statusBarHeight, statusBarHeight, context);
        if (iLIZJ <= 0) {
            iLIZJ = -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dialogHeight ");
        sb.append(iLIZJ);
        CrashlyticsWrapper.log("CommonVerQrCodeDialog", StringBuilderCache.release(sb));
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, iLIZJ);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.getAttributes().gravity = 80;
        }
    }

    @Override // X.InterfaceC1094340eTV
    public void anim(boolean z) {
        showChannelList();
    }

    public void setRootView(ViewGroup viewGroup) {
        this.rootView = viewGroup;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(PoiLynxQrCodeDialog poiLynxQrCodeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(poiLynxQrCodeDialog, false);
        }
        poiLynxQrCodeDialog.com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(PoiLynxQrCodeDialog poiLynxQrCodeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(poiLynxQrCodeDialog, true);
        }
        poiLynxQrCodeDialog.com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(PoiLynxQrCodeDialog poiLynxQrCodeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(poiLynxQrCodeDialog, false);
        }
        poiLynxQrCodeDialog.com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog__onStop$___twin___();
    }

    private final ViewGroup getChildView(ViewGroup viewGroup) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.x1_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC1094340eTV
    public void setDismissListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this, new ADListenerS710S0100000_24(listener, 7));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3404));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.x1_), new View.OnClickListener() { // from class: X.04hg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1210504hg.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1210504hg viewOnClickListenerC1210504hg, View view) {
                    String simpleName;
                    viewOnClickListenerC1210504hg.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1210504hg.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sha.qr.ly.PoiLynxQrCodeDialog$setCanceledOnTouchOutside$1$2", "com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog$setCanceledOnTouchOutside$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.x4a);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: X.04hh
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1210604hh.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1210604hh viewOnClickListenerC1210604hh, View view) {
                        String simpleName;
                        viewOnClickListenerC1210604hh.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1210604hh.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sha.qr.ly.PoiLynxQrCodeDialog$setCanceledOnTouchOutside$1$3$1", "com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog$setCanceledOnTouchOutside$1$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_share_qrcode_lynx_PoiLynxQrCodeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(Dialog dialog, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && C1254720ieB.LIZIZ) {
            onDismissListener = new DialogInterfaceOnDismissListenerC826280WMt(onDismissListener);
        }
        super.setOnDismissListener(onDismissListener);
    }

    private final int getTranslateY(ViewGroup viewGroup, ViewGroup viewGroup2) {
        return ((viewGroup.getMeasuredHeight() - viewGroup2.getMeasuredHeight()) / 2) - ((int) UIUtils.dip2Px(viewGroup.getContext(), 183));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiLynxQrCodeDialog(Activity inContext, ShareQrcodeConfig config, int i, C1090390eN8 c1090390eN8) {
        super(inContext, config.getQrShowInfo().a);
        Intrinsics.checkNotNullParameter(inContext, "inContext");
        Intrinsics.checkNotNullParameter(config, "config");
        this.inContext = inContext;
        this.config = config;
        this.viewHeighgt = i;
        this.cb = c1090390eN8;
    }
}
