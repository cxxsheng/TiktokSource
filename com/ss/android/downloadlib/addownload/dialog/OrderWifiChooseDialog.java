package com.ss.android.downloadlib.addownload.dialog;

import X.C0XNL;
import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.OrderDownloader;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import org.json.JSONException;

/* loaded from: classes23.dex */
public class OrderWifiChooseDialog extends Dialog {
    public final Activity activity;
    public ImageView ivClose;
    public ImageView ivOrderResult;
    public LinearLayout llWifiChoose;
    public final String orderId;
    public Switch switchOrderWifi;
    public TextView tvOrderResult;
    public TextView tvOrderWifi;

    public void com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        AppDownloadUtils.safeFinish(this.activity);
    }

    private void initView() {
        this.ivOrderResult = (ImageView) findViewById(R.id.m_2_res_0x7f0a597b);
        this.ivClose = (ImageView) findViewById(R.id.mve);
        this.tvOrderResult = (TextView) findViewById(R.id._2t8_res_0x7f0abb39);
        this.tvOrderWifi = (TextView) findViewById(R.id._2t__res_0x7f0abb3c);
        this.switchOrderWifi = (Switch) findViewById(R.id.zqp);
        this.llWifiChoose = (LinearLayout) findViewById(R.id.pu__res_0x7f0a6968);
        this.ivOrderResult.setImageResource(R.drawable.__res_0x7f085f6d);
        this.tvOrderResult.setText("恭喜！预约成功");
        this.tvOrderWifi.setText("游戏上线后在Wi-Fi环境自动下载");
        this.switchOrderWifi.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(this.switchOrderWifi, new CompoundButton.OnCheckedChangeListener() { // from class: com.ss.android.downloadlib.addownload.dialog.OrderWifiChooseDialog.1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) throws JSONException {
                OrderDownloader.getInstance().submitWifiChoose(OrderWifiChooseDialog.this.orderId, z ? 1 : 0);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.llWifiChoose, new View.OnClickListener() { // from class: com.ss.android.downloadlib.addownload.dialog.OrderWifiChooseDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog$2__onClick$___twin___(View view) {
                OrderWifiChooseDialog.this.dismiss();
            }

            public static void com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                    com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                }
            }

            public static void com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                anonymousClass2.com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.di.OrderWifiChooseDialog$2", "com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.ivClose, new View.OnClickListener() { // from class: com.ss.android.downloadlib.addownload.dialog.OrderWifiChooseDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog$3__onClick$___twin___(View view) {
                OrderWifiChooseDialog.this.dismiss();
            }

            public static void com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass3.getClass().getName());
                    com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                }
            }

            public static void com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                String simpleName;
                anonymousClass3.com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog$3__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass3.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.di.OrderWifiChooseDialog$3", "com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public static void INVOKESPECIAL_com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(OrderWifiChooseDialog orderWifiChooseDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(orderWifiChooseDialog, false);
        }
        orderWifiChooseDialog.com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog__hide$___twin___();
    }

    public static void com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(OrderWifiChooseDialog orderWifiChooseDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(orderWifiChooseDialog, true);
        }
        orderWifiChooseDialog.com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog__onStart$___twin___();
    }

    public static void com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(OrderWifiChooseDialog orderWifiChooseDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(orderWifiChooseDialog, false);
        }
        orderWifiChooseDialog.com_ss_android_downloadlib_addownload_dialog_OrderWifiChooseDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.__res_0x7f0d378d);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.drawable.__res_0x7f085f68);
        }
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        initView();
    }

    public OrderWifiChooseDialog(Activity activity, String str) {
        super(activity);
        this.activity = activity;
        this.orderId = str;
    }

    public static void showDialog(Activity activity, String str) {
        if (activity.isFinishing()) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new OrderWifiChooseDialog(activity, str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.di.OrderWifiChooseDialog", "sdi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
