package com.bytedance.android.livesdk.share;

import X.C04T1;
import X.C06PW;
import X.C07F3;
import X.C1254790ieI;
import X.C1621630sBy;
import X.C1633706Lc;
import X.C1640106No;
import X.C1644006Pb;
import X.C1713006gX;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C442650HHg;
import X.InterfaceC639450Ovs;
import Y.ACListenerS41S0100000_3;
import Y.ADListenerS697S0100000_3;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.common.BaseLiveDialog;
import com.bytedance.android.livesdk.message.model.FansGroupGuideMessage;
import com.bytedance.android.livesdk.pluggableinterface.IShareGuideService;
import com.bytedance.android.livesdk.record.admin.AdminRecordManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.share.AutoRecordNoticeDialog;
import com.bytedance.android.livesdk.share.ShareGuideWidget;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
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
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class ShareGuideWidget extends LiveWidget implements Observer<KVData>, OnMessageListener {
    public static final C1640106No Companion = new Object() { // from class: X.06No
    };
    public AutoRecordPreviewDialog autoPreviewDialog;
    public TextView btn;
    public TextView contentTextView;
    public ShareGuideDialog dialog;
    public int dialogType;
    public View dialogView;
    public FrameLayout frameLayout;
    public final WeakHandler handler;
    public boolean isCurrentRoom = true;
    public boolean isGoAutoRecordPreview;
    public IMessageManager messageManager;
    public Room room;
    public TextView titleTextView;
    public String videoUrl;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public static final class ShareGuideDialog extends BaseLiveDialog {
        public final View contentView;
        public boolean isAttached;

        @Override // android.app.Dialog, android.view.Window.Callback
        public void onAttachedToWindow() {
            super.onAttachedToWindow();
            this.isAttached = true;
        }

        @Override // android.app.Dialog, android.view.Window.Callback
        public void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            this.isAttached = false;
        }

        @Override // com.bytedance.android.livesdk.common.BaseLiveDialog, android.app.Dialog, android.content.DialogInterface
        public void dismiss() {
            if (!this.isAttached) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS834S0100000_3(this, 372));
        }

        @Override // com.bytedance.android.livesdk.common.BaseLiveDialog, android.app.Dialog
        public void onStart() {
            Window window;
            INVOKESPECIAL_com_bytedance_android_livesdk_share_ShareGuideWidget$ShareGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
            if (getWindow() != null && (window = getWindow()) != null) {
                window.setLayout(-1, -1);
            }
        }

        @Override // com.bytedance.android.livesdk.common.BaseLiveDialog, android.app.Dialog
        public void show() {
            if (getContext() instanceof Activity) {
                Context context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                if (((Activity) context).isFinishing()) {
                    return;
                }
            }
            if (isShowing()) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS834S0100000_3(this, 373));
        }

        public static void INVOKESPECIAL_com_bytedance_android_livesdk_share_ShareGuideWidget$ShareGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseLiveDialog baseLiveDialog) {
            super.show();
            DialogLancet.injectIfEnable(baseLiveDialog);
        }

        public static void INVOKESPECIAL_com_bytedance_android_livesdk_share_ShareGuideWidget$ShareGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseLiveDialog baseLiveDialog) {
            INVOKESPECIAL_com_bytedance_android_livesdk_share_ShareGuideWidget$ShareGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseLiveDialog);
            C1254790ieI.LIZ(baseLiveDialog);
        }

        public static void INVOKESPECIAL_com_bytedance_android_livesdk_share_ShareGuideWidget$ShareGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BaseLiveDialog baseLiveDialog) {
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callStartDialog(baseLiveDialog);
            }
            super.onStart();
        }

        public static void INVOKESPECIAL_com_bytedance_android_livesdk_share_ShareGuideWidget$ShareGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseLiveDialog baseLiveDialog) {
            Intrinsics.checkNotNull(baseLiveDialog, "null cannot be cast to non-null type android.app.Dialog");
            if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
                GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseLiveDialog);
            } else {
                GlobalGrayManager.INSTANCE.tryApplyToDialog(baseLiveDialog);
            }
            INVOKESPECIAL_com_bytedance_android_livesdk_share_ShareGuideWidget$ShareGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseLiveDialog);
        }

        public static void INVOKESPECIAL_com_bytedance_android_livesdk_share_ShareGuideWidget$ShareGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseLiveDialog baseLiveDialog) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                INVOKESPECIAL_com_bytedance_android_livesdk_share_ShareGuideWidget$ShareGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseLiveDialog);
            } else {
                ModalEventMonitor.record(3, baseLiveDialog.getClass().getName());
                INVOKESPECIAL_com_bytedance_android_livesdk_share_ShareGuideWidget$ShareGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseLiveDialog);
            }
        }

        public static void INVOKESPECIAL_com_bytedance_android_livesdk_share_ShareGuideWidget$ShareGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseLiveDialog baseLiveDialog) {
            DialogType dialogType;
            INVOKESPECIAL_com_bytedance_android_livesdk_share_ShareGuideWidget$ShareGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseLiveDialog);
            if (baseLiveDialog instanceof AlertDialog) {
                dialogType = DialogType.INTERNAL_ALERT;
            } else if ((baseLiveDialog instanceof BottomSheetDialog) || (baseLiveDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
                dialogType = DialogType.BOTTOM_SHEET;
            } else if (baseLiveDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
                dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
            } else {
                dialogType = null;
            }
            com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(baseLiveDialog, dialogType);
            TeenDialogMonitor.INSTANCE.monitorDialogShow(baseLiveDialog);
        }

        @Override // android.app.Dialog
        public void onCreate(Bundle bundle) {
            ViewGroup viewGroup;
            super.onCreate(bundle);
            if (this.contentView.getParent() != null) {
                ViewParent parent = this.contentView.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.contentView);
                }
            }
            setContentView(this.contentView);
            setCanceledOnTouchOutside(true);
        }

        public static void INVOKESPECIAL_com_bytedance_android_livesdk_share_ShareGuideWidget$ShareGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseLiveDialog baseLiveDialog) {
            INVOKESPECIAL_com_bytedance_android_livesdk_share_ShareGuideWidget$ShareGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseLiveDialog);
            if (GlobalDialogMonitorOpt.LIZ()) {
                if ((baseLiveDialog instanceof Dialog) && baseLiveDialog != null) {
                    C2252541CzJ.LIZIZ.LIZJ(baseLiveDialog);
                }
            } else {
                C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
                if (c2252541CzJ.LIZIZ() && (baseLiveDialog instanceof Dialog) && baseLiveDialog != null) {
                    c2252541CzJ.LJIIIIZZ(baseLiveDialog);
                }
            }
            if (DialogTraceMonitorExp.LIZ() && (baseLiveDialog instanceof Dialog) && baseLiveDialog != null) {
                C2252541CzJ.LIZIZ.LJIIJJI(baseLiveDialog);
            }
            C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
            if (c2252511CzG.enable() && (baseLiveDialog instanceof Dialog) && baseLiveDialog != null) {
                c2252511CzG.LIZIZ(new C1865307Ce(baseLiveDialog));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShareGuideDialog(Context context, boolean z, View contentView) {
            super(context, z);
            Intrinsics.checkNotNullParameter(contentView, "contentView");
            this.contentView = contentView;
        }
    }

    public final void removeObserver() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver("data_live_auto_record_finish", this);
        }
    }

    public final void showAutoRecordNotice() {
        WeakHandler weakHandler = this.handler;
        if (weakHandler != null) {
            weakHandler.postDelayed(new Runnable() { // from class: X.06Nq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C04T1 c04t1LIZIZ;
                    IShareGuideService iShareGuideService;
                    Dialog autoRecordNoticeDialog;
                    if (this.a.canDialogShow()) {
                        ShareGuideWidget shareGuideWidget = this.a;
                        if (shareGuideWidget.isCurrentRoom) {
                            C1640406Nr c1640406Nr = AutoRecordNoticeDialog.Companion;
                            DataCenter dataCenter = shareGuideWidget.dataCenter;
                            c1640406Nr.getClass();
                            if (AdminRecordManager.LJFF(dataCenter) && LivePluginProperties.LIVE_CAN_SHOW_AUTO_RECORD_NOTICE.LIZ().booleanValue() && !LivePluginProperties.LIVE_CAN_AUTO_RECORD.LIZ().booleanValue() && (c04t1LIZIZ = C1713006gX.LIZLLL().LIZIZ()) != null && (iShareGuideService = (IShareGuideService) c04t1LIZIZ.LIZ(IShareGuideService.class)) != null && (autoRecordNoticeDialog = iShareGuideService.getAutoRecordNoticeDialog(this.a.context)) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(autoRecordNoticeDialog);
                            }
                        }
                    }
                }
            }, 20000L);
        }
    }

    public ShareGuideWidget() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new WeakHandler.IHandler() { // from class: X.06Np
            @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
            public final void handleMsg(Message message) {
            }
        });
        QmiHandler.setName2(weakHandler, "ShareGuideWidget_<init>_handler");
        this.handler = weakHandler;
    }

    public final boolean canDialogShow() {
        Context context = this.context;
        if (context instanceof Activity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            if (!((Activity) context).isFinishing()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        Room room;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("data_live_auto_record_finish", this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            room = (Room) dataCenter2.get("data_room", (String) null);
        } else {
            room = null;
        }
        this.room = room;
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        this.messageManager = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.FANS_GROUP_GUIDE_MESSAGE.getIntType(), this);
        }
        showAutoRecordNotice();
        this.isCurrentRoom = true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS834S0100000_3(this, 374));
        IMessageManager iMessageManager = this.messageManager;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(MessageType.FANS_GROUP_GUIDE_MESSAGE.getIntType(), this);
        }
        this.isCurrentRoom = false;
        WeakHandler weakHandler = this.handler;
        if (weakHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(weakHandler, null);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public void onMessage(IMessage iMessage) {
        if (iMessage instanceof FansGroupGuideMessage) {
            this.isGoAutoRecordPreview = false;
            FansGroupGuideMessage fansGroupGuideMessage = (FansGroupGuideMessage) iMessage;
            showGuide(fansGroupGuideMessage.guideType, fansGroupGuideMessage.title, fansGroupGuideMessage.content, fansGroupGuideMessage.duration);
        }
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey()) && kVData.getData() != null) {
            String key = kVData.getKey();
            if (key.hashCode() == 1042787919 && key.equals("data_live_auto_record_finish")) {
                this.videoUrl = (String) kVData.getData();
                createDialog(this.frameLayout);
            }
        }
    }

    private final void createDialog(FrameLayout frameLayout) {
        boolean z;
        String idStr;
        String string;
        IShareGuideService iShareGuideService;
        User owner;
        IShareGuideService iShareGuideService2;
        Window window;
        if (frameLayout == null || this.dialog != null) {
            return;
        }
        ShareGuideDialog shareGuideDialog = new ShareGuideDialog(this.context, true, frameLayout);
        this.dialog = shareGuideDialog;
        if (LiveFlavorUtils.isDouyin && (window = shareGuideDialog.getWindow()) != null) {
            window.setDimAmount(0.0f);
        }
        C04T1 c04t1LIZIZ = C1713006gX.LIZLLL().LIZIZ();
        if (c04t1LIZIZ != null && (iShareGuideService2 = (IShareGuideService) c04t1LIZIZ.LIZ(IShareGuideService.class)) != null && iShareGuideService2.canShowGuide()) {
            z = true;
        } else {
            z = false;
        }
        if (!shareGuideDialog.isShowing() && canDialogShow() && z) {
            HashMap map = new HashMap();
            Room room = this.room;
            String str = "";
            if (room == null || (owner = room.getOwner()) == null || (idStr = owner.getIdStr()) == null) {
                idStr = "";
            }
            map.put("anchor_id", idStr);
            Room room2 = this.room;
            if (room2 == null || (string = Long.valueOf(room2.getId()).toString()) == null) {
                string = "";
            }
            map.put("room_id", string);
            int i = this.dialogType;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        str = "interesting_content";
                    }
                } else {
                    str = "record_screen";
                }
            } else {
                str = "join_group_guide";
            }
            map.put(PushMessageHelper.MESSAGE_TYPE, str);
            C2359291HGy.LIZLLL().sendLog("livesdk_fan_group_bottom_pop_message_show", map, new C274780Aj3(), Room.class);
            ShareGuideDialog shareGuideDialog2 = this.dialog;
            if (shareGuideDialog2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(shareGuideDialog2);
            }
            C07F3.LIZLLL().LIZ();
            C04T1 c04t1LIZIZ2 = C1713006gX.LIZLLL().LIZIZ();
            if (c04t1LIZIZ2 != null && (iShareGuideService = (IShareGuideService) c04t1LIZIZ2.LIZ(IShareGuideService.class)) != null) {
                iShareGuideService.markShow(true);
            }
            TimonTransmit.android_view_View_postDelayed(frameLayout, new Runnable() { // from class: X.06NF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ShareGuideWidget.ShareGuideDialog shareGuideDialog3 = this.a.dialog;
                    if (shareGuideDialog3 != null) {
                        shareGuideDialog3.dismiss();
                    }
                }
            }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
        ShareGuideDialog shareGuideDialog3 = this.dialog;
        if (shareGuideDialog3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(shareGuideDialog3, new ADListenerS697S0100000_3(this, 18));
        }
    }

    public final void goToRecord(boolean z, long j) {
        final InterfaceC639450Ovs recordLiveStream;
        if (z) {
            Context contextLIZ = this.context;
            if (contextLIZ == null) {
                contextLIZ = C442650HHg.LIZ();
            }
            if (!AdminRecordManager.LIZJ(contextLIZ)) {
                return;
            }
        }
        IPushStreamService iPushStreamService = (IPushStreamService) ServiceManager.getService(IPushStreamService.class);
        if (iPushStreamService != null && (recordLiveStream = iPushStreamService.getRecordLiveStream(this.context)) != null) {
            RxBus.LIZJ().LIZ(new C1644006Pb(recordLiveStream, new C06PW() { // from class: X.06PV
                @Override // X.C06PW, com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
                public final void onStartRecorder() {
                    InterfaceC639450Ovs interfaceC639450Ovs = recordLiveStream;
                    if (!HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs)) {
                        Object[] objArr = {"live share"};
                        if (!HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs, objArr)) {
                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                            extraInfo.setHashTokenValue(1417366263);
                            extraInfo.psm = 0;
                            if (heliosApiHook.preInvoke(9200012, "com/bytedance/android/live/pushstream/ILiveStream", "startAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                                return;
                            }
                        }
                    }
                    interfaceC639450Ovs.LJJJJL("live share");
                }

                @Override // X.C06PW, com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
                public final void onRecorderStoped(String str) {
                    InterfaceC639450Ovs interfaceC639450Ovs = recordLiveStream;
                    if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs)) {
                        Object[] objArr = {"live share"};
                        if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs, objArr)) {
                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                            extraInfo.setHashTokenValue(745832478);
                            extraInfo.psm = 0;
                            if (heliosApiHook.preInvoke(9200013, "com/bytedance/android/live/pushstream/ILiveStream", "stopAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                                return;
                            }
                        }
                    }
                    interfaceC639450Ovs.LJJJJLI("live share");
                }

                @Override // X.C06PW, com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
                public final void onRecorderError(int i, Exception exc) {
                    InterfaceC639450Ovs interfaceC639450Ovs = recordLiveStream;
                    if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs)) {
                        Object[] objArr = {"live share"};
                        if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs, objArr)) {
                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                            extraInfo.setHashTokenValue(157045060);
                            extraInfo.psm = 0;
                            if (heliosApiHook.preInvoke(9200013, "com/bytedance/android/live/pushstream/ILiveStream", "stopAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                                return;
                            }
                        }
                    }
                    interfaceC639450Ovs.LJJJJLI("live share");
                }
            }, z, j, true, null));
            AdminRecordManager.LIZ.getClass();
            AdminRecordManager.LJI();
        }
    }

    public final void logClickEvent(String str, String str2) {
        String idStr;
        String string;
        User owner;
        HashMap map = new HashMap();
        Room room = this.room;
        String str3 = "";
        if (room == null || (owner = room.getOwner()) == null || (idStr = owner.getIdStr()) == null) {
            idStr = "";
        }
        map.put("anchor_id", idStr);
        Room room2 = this.room;
        if (room2 != null && (string = Long.valueOf(room2.getId()).toString()) != null) {
            str3 = string;
        }
        map.put("room_id", str3);
        map.put(PushMessageHelper.MESSAGE_TYPE, str);
        map.put("button_type", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_fan_group_bottom_pop_message_click", map, new C274780Aj3(), Room.class);
    }

    public final void showGuide(int i, String str, String str2, long j) {
        TextView textView;
        TextView textView2;
        float fMeasureText;
        TextView textView3;
        TextView textView4;
        TextPaint paint;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ShareGuideDialog shareGuideDialog = this.dialog;
        if ((shareGuideDialog != null && shareGuideDialog.isShowing()) || !isViewValid()) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(this.context);
        this.frameLayout = frameLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS41S0100000_3(this, 216));
        View viewInflate = View.inflate(this.context, R.layout.__res_0x7f0d3ab1, frameLayout);
        this.dialogView = viewInflate;
        if (viewInflate != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cp8)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.04f1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1194004f1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1194004f1 viewOnClickListenerC1194004f1, View view) {
                    String simpleName;
                    viewOnClickListenerC1194004f1.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1194004f1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.li.sha.ShareGuideWidget$showGuide$2", "com_bytedance_android_livesdk_share_ShareGuideWidget$showGuide$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View view = this.dialogView;
        TextView textView5 = null;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        } else {
            textView = null;
        }
        this.titleTextView = textView;
        View view2 = this.dialogView;
        if (view2 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.tv_content);
        } else {
            textView2 = null;
        }
        this.contentTextView = textView2;
        if (textView2 != null && (paint = textView2.getPaint()) != null) {
            fMeasureText = paint.measureText(C1621630sBy.LJJIII(R.string.__res_0x7f119a08));
        } else {
            fMeasureText = 1080.0f;
        }
        int i2 = (int) fMeasureText;
        TextView textView6 = this.contentTextView;
        if (textView6 != null) {
            textView6.setMaxWidth(i2);
        }
        View view3 = this.dialogView;
        if (view3 != null) {
            textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.b_0);
        }
        this.btn = textView5;
        if (str != null && (textView4 = this.titleTextView) != null) {
            textView4.setText(str);
        }
        if (str2 != null && (textView3 = this.contentTextView) != null) {
            textView3.setText(str2);
        }
        this.dialogType = i;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    TextView textView7 = this.btn;
                    if (textView7 != null) {
                        textView7.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119a06));
                    }
                    TextView textView8 = this.btn;
                    if (textView8 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView8, new ACListenerS41S0100000_3(this, 219));
                    }
                }
            } else {
                TextView textView9 = this.btn;
                if (textView9 != null) {
                    textView9.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119a05));
                }
                TextView textView10 = this.btn;
                if (textView10 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView10, new ACListenerS41S0100000_3(this, 218));
                }
            }
        } else {
            TextView textView11 = this.btn;
            if (textView11 != null) {
                textView11.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119a04));
            }
            TextView textView12 = this.btn;
            if (textView12 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView12, new ACListenerS41S0100000_3(this, 217));
            }
        }
        if (this.dialog != null) {
            return;
        }
        if (i != 3) {
            createDialog(this.frameLayout);
        } else {
            goToRecord(true, j);
        }
    }
}
