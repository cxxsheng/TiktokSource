package com.ss.android.ugc.aweme.share.qrcode.qrcodeparams;

import X.C0XNL;
import X.C1090390eN8;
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
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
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
import com.ss.android.ugc.aweme.share.DecorateQrChannel;
import com.ss.android.ugc.aweme.share.ShareQrCodeManager;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ChannelQrCodeDialog extends Dialog implements InterfaceC1094340eTV {
    public final C1090390eN8 cb;
    public final ShareQrcodeConfig config;
    public final Activity inContext;
    public ViewGroup rootView;

    @Override // X.InterfaceC1094340eTV
    public void anim(boolean z) {
    }

    public void com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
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

    @Override // android.app.Dialog
    public void show() {
        C1090390eN8 c1090390eN8 = this.cb;
        if (c1090390eN8 != null) {
            c1090390eN8.LIZJ();
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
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
        this.config.getQrShowInfo();
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, iLIZJ);
            window.setGravity(80);
            window.setBackgroundDrawableResource(R.color.transparent);
            window.getAttributes().gravity = 80;
        }
    }

    private final void initDialoglist() {
        ViewGroup rootView = getRootView();
        if (rootView != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, com.ss.android.ugc.aweme.R.id.x4a);
            final Activity activity = this.inContext;
            LinearLayout linearLayout = new LinearLayout(activity);
            final DecorateQrChannel decorateQrChannel = this.config.getQrShowInfo().c.get(0);
            linearLayout.setOrientation(0);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, com.ss.android.ugc.aweme.R.id.c_x_res_0x7f0a19ab);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 3860));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.04i1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1212604i1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1212604i1 viewOnClickListenerC1212604i1, View view) {
                    String simpleName;
                    viewOnClickListenerC1212604i1.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1212604i1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.qr.qrc1.ChannelQrCodeDialog$initDialoglist$1$2", "com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog$initDialoglist$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationY(UIUtils.dip2Px(activity, 184));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, com.ss.android.ugc.aweme.R.id.x56);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.ChannelQrCodeDialog$initDialoglist$1$3$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ChannelQrCodeDialog$initDialoglist$1$3$1.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ChannelQrCodeDialog$initDialoglist$1$3$1 channelQrCodeDialog$initDialoglist$1$3$1, View view) {
                        String simpleName = null;
                        if (!channelQrCodeDialog$initDialoglist$1$3$1.a.getConfig().getQrShowInfo().j) {
                            Toast toast = DuxToast.lastShownToast.get();
                            if (toast != null) {
                                toast.cancel();
                            }
                            DuxToast.showToast(activity, "图片正加载中，请耐心等待", (Drawable) null);
                        } else if (!decorateQrChannel.isInstalled(activity)) {
                            Toast toast2 = DuxToast.lastShownToast.get();
                            if (toast2 != null) {
                                toast2.cancel();
                            }
                            DuxToast.showToast(activity, ShareManager.inst().getShareItem(decorateQrChannel.key()).LIZ(activity), (Drawable) null);
                        } else {
                            C1090390eN8 cb = channelQrCodeDialog$initDialoglist$1$3$1.a.getCb();
                            if (cb != null) {
                                cb.LIZIZ(decorateQrChannel.key());
                            }
                            ShareQrCodeManager.LJFF(new ALambdaS497S0200000_24(decorateQrChannel, channelQrCodeDialog$initDialoglist$1$3$1.a, 162), channelQrCodeDialog$initDialoglist$1$3$1.a.getConfig());
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(channelQrCodeDialog$initDialoglist$1$3$1.toString());
                                sb.append(',');
                                if (view != null) {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.qr.qrc1.ChannelQrCodeDialog$initDialoglist$1$3$1", "com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog$initDialoglist$1$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, com.ss.android.ugc.aweme.R.id.x6d);
            if (textView != null) {
                Activity activity2 = this.inContext;
                Object[] objArr = new Object[1];
                String strLabel = decorateQrChannel.label();
                if (strLabel == null) {
                    strLabel = "";
                }
                objArr[0] = strLabel;
                textView.setText(activity2.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f118018, objArr));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, com.ss.android.ugc.aweme.R.id.cjk);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS40S0100000_2(this, 3861));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, com.ss.android.ugc.aweme.R.id.b5b);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS40S0100000_2(this, 3862));
            }
        }
    }

    public void setRootView(ViewGroup viewGroup) {
        this.rootView = viewGroup;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ChannelQrCodeDialog channelQrCodeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(channelQrCodeDialog, false);
        }
        channelQrCodeDialog.com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ChannelQrCodeDialog channelQrCodeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(channelQrCodeDialog, true);
        }
        channelQrCodeDialog.com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ChannelQrCodeDialog channelQrCodeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(channelQrCodeDialog, false);
        }
        channelQrCodeDialog.com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog__onStop$___twin___();
    }

    @Override // X.InterfaceC1094340eTV
    public void setDismissListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this, new ADListenerS710S0100000_24(listener, 14));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, com.ss.android.ugc.aweme.R.id.x5w);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3863));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, com.ss.android.ugc.aweme.R.id.x1__res_0x7f0a9ceb), 0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, new View.OnClickListener() { // from class: X.04i2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1212704i2.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1212704i2 viewOnClickListenerC1212704i2, View view) {
                        String simpleName;
                        viewOnClickListenerC1212704i2.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1212704i2.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.qr.qrc1.ChannelQrCodeDialog$setCanceledOnTouchOutside$1$2$1", "com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog$setCanceledOnTouchOutside$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, com.ss.android.ugc.aweme.R.id.x4a);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: X.04i3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1212804i3.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1212804i3 viewOnClickListenerC1212804i3, View view) {
                        String simpleName;
                        viewOnClickListenerC1212804i3.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1212804i3.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.qr.qrc1.ChannelQrCodeDialog$setCanceledOnTouchOutside$1$3$1", "com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog$setCanceledOnTouchOutside$1$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
        ViewGroup viewGroup2;
        super.onCreate(bundle);
        View viewInflate = LayoutInflater.from(getContext()).inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d33cb, new FrameLayout(getContext()));
        ViewGroup viewGroup3 = null;
        if ((viewInflate instanceof ViewGroup) && (viewGroup = (ViewGroup) viewInflate) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.x1__res_0x7f0a9ceb), 0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) && (viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                viewGroup2.addView(this.config.getDymModel().LIZ());
            }
            viewGroup3 = viewGroup;
        }
        setRootView(viewGroup3);
        ViewGroup rootView = getRootView();
        if (rootView == null) {
            rootView = new FrameLayout(this.inContext);
        }
        setContentView(rootView);
        init();
        initDialoglist();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_qrcodeparams_ChannelQrCodeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(Dialog dialog, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && C1254720ieB.LIZIZ) {
            onDismissListener = new DialogInterfaceOnDismissListenerC826280WMt(onDismissListener);
        }
        super.setOnDismissListener(onDismissListener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelQrCodeDialog(Activity inContext, ShareQrcodeConfig config, C1090390eN8 c1090390eN8) {
        super(inContext, config.getQrShowInfo().a);
        Intrinsics.checkNotNullParameter(inContext, "inContext");
        Intrinsics.checkNotNullParameter(config, "config");
        this.inContext = inContext;
        this.config = config;
        this.cb = c1090390eN8;
    }
}
