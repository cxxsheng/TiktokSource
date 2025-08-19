package com.minigame.merge.miniapp.business.pay;

import X.C0J9U;
import X.C0JTV;
import X.C12IL;
import X.C12JX;
import X.C12KK;
import X.C12N4;
import X.C19777812Jp;
import X.C19819012Zl;
import android.app.Activity;
import android.app.Application;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.pay.BdpGamePayService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.pay.model.WxMpPayParamEntity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.pay.contextservice.PayService;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.AppbrandHostConstants;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.util.ProcessIpcUtil;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class PayServiceImpl extends PayService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.minigame.merge.appbase.pay.contextservice.PayService
    public void reportPayInformation() {
        final BdpAppContext appContext = getAppContext();
        new AbsReportPayRequester(appContext) { // from class: X.0IfQ
            @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester
            public final String getOrderOnParam() {
                return String.valueOf(System.currentTimeMillis() / 1000);
            }

            @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester
            public final String getSecUidParam() {
                return ((HostInfoService) ((AbsReportPayRequester) this).appContext.getService(HostInfoService.class)).getHostAppUserInfo().getSecUserId();
            }

            @Override // com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsReportPayRequester
            public final String getUidParam() {
                return ((HostInfoService) ((AbsReportPayRequester) this).appContext.getService(HostInfoService.class)).getHostAppUserInfo().getUserId();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(appContext);
                Intrinsics.checkNotNullParameter(appContext, "appContext");
            }
        }.requestReportPay().start(null);
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.12JX] */
    @Override // com.bytedance.minigame.merge.appbase.pay.contextservice.PayService
    public C12JX createPayNotification() {
        final C12IL c12il;
        NotificationManager notificationManager;
        NotificationCompat.Builder builder;
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        if (!ProcessUtils.isMainProcess(hostApplication) && (notificationManager = (NotificationManager) hostApplication.getSystemService("notification")) != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                try {
                    builder = new NotificationCompat.Builder(hostApplication, "miniAppPay");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.mi.me.m.no.min44", "cpaynot2", "java/lang/Throwable", ProfileManager.VERSION);
                    AppBrandLogger.eWithThrowable("MiniAppNotificationManager", "createPayNotification", th);
                    builder = new NotificationCompat.Builder(hostApplication);
                }
            } else {
                builder = new NotificationCompat.Builder(hostApplication);
            }
            builder.setContentTitle(hostApplication.getString(R.string.__res_0x7f115a4c));
            builder.setContentText(hostApplication.getString(R.string.__res_0x7f115a9b));
            NotificationCompat.Builder builder2 = builder;
            builder2.setSmallIcon(R.drawable.minigame_microapp_i_pay_notification_icon);
            builder2.setDefaults(-1);
            builder2.setAutoCancel(false);
            Notification notificationBuild = builder.build();
            notificationBuild.flags = notificationBuild.flags | 2 | 32 | 64;
            int iIncrementAndGet = C19777812Jp.LIZ.incrementAndGet();
            notificationManager.notify(iIncrementAndGet, notificationBuild);
            Application hostApplication2 = HostAppInfoUtil.getHostApplication();
            ProcessMonitor processMonitorWithProcessName = ProcessManager.getProcessMonitorWithProcessName(ProcessUtils.getCurProcessName(hostApplication2));
            if (processMonitorWithProcessName != null) {
                Intent intent = new Intent(hostApplication2, processMonitorWithProcessName.service);
                intent.putExtra(MiPushCommandMessage.KEY_COMMAND, "startForeground");
                intent.putExtra("foregroundNotificationId", iIncrementAndGet);
                intent.putExtra("foregroundNotification", notificationBuild);
                try {
                    if (Build.VERSION.SDK_INT < 31) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(hostApplication2, intent);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(hostApplication2, intent);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.no.min44", "stmiappserfor3", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.e("MiniAppNotificationManager", "startMiniAppServiceForeground", e);
                }
            }
            c12il = new C12IL(iIncrementAndGet);
        } else {
            c12il = null;
        }
        return new PayService.IPayNotificationHolder(c12il) { // from class: X.12JX
            public final C12IL LIZ;

            @Override // com.bytedance.minigame.merge.appbase.pay.contextservice.PayService.IPayNotificationHolder
            public final void cancel() {
                C12IL c12il2 = this.LIZ;
                if (c12il2 != null) {
                    NotificationManager notificationManager2 = (NotificationManager) HostAppInfoUtil.getHostApplication().getSystemService("notification");
                    if (notificationManager2 != null) {
                        notificationManager2.cancel(c12il2.LIZ);
                    }
                    Application hostApplication3 = HostAppInfoUtil.getHostApplication();
                    ProcessMonitor processMonitorWithProcessName2 = ProcessManager.getProcessMonitorWithProcessName(ProcessUtils.getCurProcessName(hostApplication3));
                    if (processMonitorWithProcessName2 != null) {
                        Intent intent2 = new Intent(hostApplication3, processMonitorWithProcessName2.service);
                        intent2.putExtra(MiPushCommandMessage.KEY_COMMAND, "stopForeground");
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(hostApplication3, intent2);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.mi.me.m.no.min44", "stomiappserfor3", "java/lang/Exception", ProfileManager.VERSION);
                            AppBrandLogger.e("MiniAppNotificationManager", "stopMiniAppServiceForeground", e2);
                        }
                    }
                }
            }

            {
                this.LIZ = c12il;
            }
        };
    }

    public PayServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    @Override // com.bytedance.minigame.merge.appbase.pay.contextservice.PayService
    public void aliPay(String str, final SimpleOperateListener simpleOperateListener) throws JSONException {
        JSONObject jSONObject;
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            simpleOperateListener.onCompleted(BaseOperateResult.createInternalError("activity is null"));
            return;
        }
        JSONObject jSONObject2 = null;
        if (BdpManager.getInst().getService(BdpGamePayService.class) == null) {
            simpleOperateListener.onCompleted(BaseOperateResult.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, null));
            return;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            e = e;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                if (!jSONObjectOptJSONObject.has("tt_pay_business")) {
                    jSONObjectOptJSONObject.put("tt_pay_business", "littleapp");
                }
            } else {
                C0JTV.LIZLLL("PayServiceImpl", "data is null");
            }
        } catch (JSONException e2) {
            e = e2;
            jSONObject2 = jSONObject;
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.pay1.pay21", "ali1pay", "org/json/JSONException", ProfileManager.VERSION);
            C0JTV.LIZLLL("PayServiceImpl", "act", e);
            jSONObject = jSONObject2;
            if (jSONObject != null) {
                str = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
            Intent intent = new Intent(currentActivity, (Class<?>) OnePixelPayActivity.class);
            intent.putExtra("is_wx_mini_pay", false);
            intent.putExtra(Constants.APP_ID, getAppContext().getAppInfo().getAppId());
            intent.putExtra("ali_pay_params", str);
            ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: X.0JOL
                @Override // com.tt.miniapphost.process.callback.IpcCallback
                public final void onIpcCallback(Bundle bundle) {
                    if (bundle != null) {
                        String string = bundle.getString("result_type");
                        if ("result_type_success".equals(string)) {
                            simpleOperateListener.onCompleted(BaseOperateResult.createOK());
                            C482310Ip0.LJJJJIZL(this.LIZIZ.getAppContext(), ResUtils.getString(R.string.__res_0x7f115934));
                            return;
                        }
                        if ("result_type_cancel".equals(string)) {
                            simpleOperateListener.onCompleted(BaseOperateResult.createSpecifyCommonError(ResultType.ERROR_USER_CANCEL, null));
                            C482310Ip0.LJJJJIZL(this.LIZIZ.getAppContext(), ResUtils.getString(R.string.__res_0x7f115932));
                        } else {
                            if (!"result_type_failed".equals(string)) {
                                return;
                            }
                            String string2 = bundle.getString("error_msg", "");
                            simpleOperateListener.onCompleted(BaseOperateResult.createInternalError(string2));
                            BdpAppContext appContext = this.LIZIZ.getAppContext();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(ResUtils.getString(R.string.__res_0x7f115933));
                            sb.append(string2);
                            C482310Ip0.LJJJJIZL(appContext, StringBuilderCache.release(sb));
                        }
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
        }
        str = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intent intent2 = new Intent(currentActivity, (Class<?>) OnePixelPayActivity.class);
        intent2.putExtra("is_wx_mini_pay", false);
        intent2.putExtra(Constants.APP_ID, getAppContext().getAppInfo().getAppId());
        intent2.putExtra("ali_pay_params", str);
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent2, new IpcCallback() { // from class: X.0JOL
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) {
                if (bundle != null) {
                    String string = bundle.getString("result_type");
                    if ("result_type_success".equals(string)) {
                        simpleOperateListener.onCompleted(BaseOperateResult.createOK());
                        C482310Ip0.LJJJJIZL(this.LIZIZ.getAppContext(), ResUtils.getString(R.string.__res_0x7f115934));
                        return;
                    }
                    if ("result_type_cancel".equals(string)) {
                        simpleOperateListener.onCompleted(BaseOperateResult.createSpecifyCommonError(ResultType.ERROR_USER_CANCEL, null));
                        C482310Ip0.LJJJJIZL(this.LIZIZ.getAppContext(), ResUtils.getString(R.string.__res_0x7f115932));
                    } else {
                        if (!"result_type_failed".equals(string)) {
                            return;
                        }
                        String string2 = bundle.getString("error_msg", "");
                        simpleOperateListener.onCompleted(BaseOperateResult.createInternalError(string2));
                        BdpAppContext appContext = this.LIZIZ.getAppContext();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(ResUtils.getString(R.string.__res_0x7f115933));
                        sb.append(string2);
                        C482310Ip0.LJJJJIZL(appContext, StringBuilderCache.release(sb));
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent2);
    }

    @Override // com.bytedance.minigame.merge.appbase.pay.contextservice.PayService
    public void wxPay(WxMpPayParamEntity wxMpPayParamEntity, final SimpleOperateListener simpleOperateListener) {
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            simpleOperateListener.onCompleted(BaseOperateResult.createInternalError("activity is null"));
            return;
        }
        if (BdpManager.getInst().getService(BdpGamePayService.class) == null) {
            simpleOperateListener.onCompleted(BaseOperateResult.createSpecifyCommonError(ResultType.ERROR_FEATURE_NOT_SUPPORTED, null));
            return;
        }
        if (!C19819012Zl.LJ(currentActivity, "com.tencent.mm")) {
            simpleOperateListener.onCompleted(BaseOperateResult.createInternalError("wechat is not installed"));
            return;
        }
        Intent intent = new Intent(currentActivity, (Class<?>) OnePixelPayActivity.class);
        intent.putExtra("is_wx_mini_pay", true);
        intent.putExtra("user_name", wxMpPayParamEntity.getUserName());
        intent.putExtra(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, wxMpPayParamEntity.getPath());
        intent.putExtra("mini_program_type", wxMpPayParamEntity.getMiniProgramType());
        intent.putExtra("origin_args", wxMpPayParamEntity.getOriginArgs());
        intent.putExtra(Constants.APP_ID, getAppContext().getAppInfo().getAppId());
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: X.0JOM
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) {
                if (bundle != null) {
                    String string = bundle.getString("result_type");
                    if ("result_type_success".equals(string)) {
                        simpleOperateListener.onCompleted(BaseOperateResult.createOK());
                    } else if ("result_type_cancel".equals(string)) {
                        simpleOperateListener.onCompleted(BaseOperateResult.createSpecifyCommonError(ResultType.ERROR_USER_CANCEL, null));
                    } else {
                        if (!"result_type_failed".equals(string)) {
                            return;
                        }
                        simpleOperateListener.onCompleted(BaseOperateResult.createInternalError(bundle.getString("error_msg", "")));
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
    }

    @Override // com.bytedance.minigame.merge.appbase.pay.contextservice.PayService
    public void payOnH5(String str, String str2, PayService.H5PayViewLocation h5PayViewLocation, PayService.H5PayListener h5PayListener) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = h5PayViewLocation.getX();
        layoutParams.topMargin = h5PayViewLocation.getY();
        layoutParams.width = h5PayViewLocation.getWidth();
        layoutParams.height = h5PayViewLocation.getHeight();
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            h5PayListener.onPayFail("activity is null");
        } else {
            C0J9U.LIZLLL(new C12N4(currentActivity, layoutParams, getAppContext(), new C12KK(this, h5PayListener), str2, str), true);
        }
    }
}
