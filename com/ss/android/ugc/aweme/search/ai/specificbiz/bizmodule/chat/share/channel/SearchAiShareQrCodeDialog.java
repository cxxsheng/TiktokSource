package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel;

import X.C0YHO;
import X.C0YHP;
import X.C1090390eN8;
import X.C1093870eSk;
import X.C1254720ieB;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.C938603ev;
import X.DialogInterfaceOnDismissListenerC826280WMt;
import X.InterfaceC1094340eTV;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS710S0100000_24;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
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
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SearchAiShareQrCodeDialog extends Dialog implements InterfaceC1094340eTV, C0YHP {
    public static final C1093870eSk Companion = new Object() { // from class: X.0eSk
    };
    public final C1090390eN8 cb;
    public final ShareQrcodeConfig config;
    public final Activity inContext;
    public FrameLayout layout;
    public ViewGroup rootView;

    private final int getRootViewId() {
        return R.layout.__res_0x7f0d2f19;
    }

    public void com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // X.C0YHP, android.content.ComponentCallbacks
    public /* bridge */ /* synthetic */ void onLowMemory() {
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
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

    public final FrameLayout getLayout() {
        return this.layout;
    }

    public ViewGroup getRootView() {
        return this.rootView;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        C1090390eN8 c1090390eN8 = this.cb;
        if (c1090390eN8 != null) {
            c1090390eN8.LIZ();
        }
        super.cancel();
    }

    @Override // android.app.Dialog
    public void show() {
        C1090390eN8 c1090390eN8 = this.cb;
        if (c1090390eN8 != null) {
            c1090390eN8.LIZJ();
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    private final void setWindowParams() {
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setGravity(80);
            window.setBackgroundDrawableResource(android.R.color.transparent);
            window.getAttributes().gravity = 80;
        }
    }

    public final void init() {
        setWindowParams();
        setCanceledOnTouchOutside(this.config.getQrShowInfo().getCanceledOnTouchOutside());
        C0YHO.d.LIZ(this);
    }

    private final void showChannelList() {
        ViewGroup rootView = getRootView();
        if (rootView != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.x4a);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().translationY(0.0f).setDuration(200L).start();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface, X.InterfaceC1094340eTV
    public void dismiss() {
        this.config.getQrShowInfo().setDismiss(true);
        C1090390eN8 c1090390eN8 = this.cb;
        if (c1090390eN8 != null) {
            c1090390eN8.LIZLLL();
        }
        C0YHO.d.LIZJ(this);
        SearchAiWebShareQrCodeParams.Companion.getClass();
        SearchAiWebShareQrCodeParams.mayRedoScreenShot = 0;
        super.dismiss();
    }

    private final void initDialoglist() {
        ViewGroup rootView = getRootView();
        if (rootView != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.x4a);
            HorizontalScrollView horizontalScrollView = (HorizontalScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.share_container);
            Activity activity = this.inContext;
            horizontalScrollView.addView(ShareUtilImpl.LJJJLIIL().LJII(activity, this.config, this.cb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.04jg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1222904jg.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1222904jg viewOnClickListenerC1222904jg, View view) {
                    String simpleName;
                    viewOnClickListenerC1222904jg.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1222904jg.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.sha.cha1.SearchAiShareQrCodeDialog$initDialoglist$1$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog$initDialoglist$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationY(UIUtils.dip2Px(activity, 184));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.b5b);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 3666));
            }
        }
    }

    @Override // X.InterfaceC1094340eTV
    public void anim(boolean z) {
        showChannelList();
    }

    public final void setLayout(FrameLayout frameLayout) {
        this.layout = frameLayout;
    }

    public void setRootView(ViewGroup viewGroup) {
        this.rootView = viewGroup;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(SearchAiShareQrCodeDialog searchAiShareQrCodeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(searchAiShareQrCodeDialog, false);
        }
        searchAiShareQrCodeDialog.com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(SearchAiShareQrCodeDialog searchAiShareQrCodeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(searchAiShareQrCodeDialog, true);
        }
        searchAiShareQrCodeDialog.com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(SearchAiShareQrCodeDialog searchAiShareQrCodeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(searchAiShareQrCodeDialog, false);
        }
        searchAiShareQrCodeDialog.com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog__onStop$___twin___();
    }

    @Override // X.InterfaceC1094340eTV
    public void setDismissListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        INVOKESPECIAL_com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this, new ADListenerS710S0100000_24(listener, 9));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    @Override // X.C0YHP, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        updateShareContentDisplayWidth((FrameLayout) findViewById(R.id.x1_), newConfig);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public final int getWidth(Configuration configuration) {
        Integer numValueOf;
        if (configuration != null && (numValueOf = Integer.valueOf((int) C938603ev.LIZ(configuration.screenWidthDp))) != null) {
            int iIntValue = numValueOf.intValue();
            numValueOf.intValue();
            if (numValueOf.intValue() > 0) {
                numValueOf.intValue();
                return numValueOf.intValue();
            }
            return iIntValue;
        }
        return UIUtils.getScreenWidth(getContext());
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        ViewGroup rootView;
        if (z && (rootView = getRootView()) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.x5w);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3667));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.x1_), new View.OnClickListener() { // from class: X.04jh
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1223004jh.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1223004jh viewOnClickListenerC1223004jh, View view) {
                    String simpleName;
                    viewOnClickListenerC1223004jh.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1223004jh.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.sha.cha1.SearchAiShareQrCodeDialog$setCanceledOnTouchOutside$1$2", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog$setCanceledOnTouchOutside$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.x4a);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: X.04ji
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1223104ji.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1223104ji viewOnClickListenerC1223104ji, View view) {
                        String simpleName;
                        viewOnClickListenerC1223104ji.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1223104ji.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.sha.cha1.SearchAiShareQrCodeDialog$setCanceledOnTouchOutside$1$3", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog$setCanceledOnTouchOutside$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
        if (viewInflate instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewInflate;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.x1_);
            updateShareContentDisplayWidth(frameLayout, null);
            frameLayout.addView(this.config.getDymModel().LIZ());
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
        this.layout = (FrameLayout) findViewById(R.id.x1_);
        init();
        initDialoglist();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_channel_SearchAiShareQrCodeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(Dialog dialog, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && C1254720ieB.LIZIZ) {
            onDismissListener = new DialogInterfaceOnDismissListenerC826280WMt(onDismissListener);
        }
        super.setOnDismissListener(onDismissListener);
    }

    private final void updateShareContentDisplayWidth(FrameLayout frameLayout, Configuration configuration) {
        if (frameLayout != null) {
            int width = getWidth(configuration);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            layoutParams.width = (int) (width * 0.6f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiShareQrCodeDialog(Activity inContext, ShareQrcodeConfig config, C1090390eN8 c1090390eN8) {
        super(inContext, config.getQrShowInfo().a);
        Intrinsics.checkNotNullParameter(inContext, "inContext");
        Intrinsics.checkNotNullParameter(config, "config");
        this.inContext = inContext;
        this.config = config;
        this.cb = c1090390eN8;
    }
}
