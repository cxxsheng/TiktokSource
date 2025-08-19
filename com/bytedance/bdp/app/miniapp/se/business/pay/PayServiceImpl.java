package com.bytedance.bdp.app.miniapp.se.business.pay;

import X.C0JTK;
import X.C0JTQ;
import X.C0JTS;
import X.C0JTU;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.contextservice.pay.PayService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsReportPayRequester;
import com.bytedance.bdp.serviceapi.hostimpl.pay.BdpPayService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.notification.MiniAppNotificationManager;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.util.ProcessIpcUtil;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class PayServiceImpl extends PayService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.pay.PayService
    public C0JTQ createPayNotification() {
        return new C0JTQ(MiniAppNotificationManager.createPayNotification());
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.pay.PayService
    public void reportPayInformation() {
        final BdpAppContext appContext = getAppContext();
        new AbsReportPayRequester(appContext) { // from class: X.0IfP
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(appContext);
                Intrinsics.checkNotNullParameter(appContext, "appContext");
            }
        }.requestReportPay().start(null);
    }

    public PayServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.pay.PayService
    public void aliPay(String str, final SimpleOperateListener simpleOperateListener) throws JSONException {
        JSONObject jSONObject;
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            simpleOperateListener.onCompleted(BaseOperateResult.createInternalError("activity is null"));
            return;
        }
        JSONObject jSONObject2 = null;
        if (BdpManager.getInst().getService(BdpPayService.class) == null) {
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
                DebugUtil.outputError("PayServiceImpl", "data is null");
            }
        } catch (JSONException e2) {
            e = e2;
            jSONObject2 = jSONObject;
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.bu.pay1.pay21", "ali1pay", "org/json/JSONException", ProfileManager.VERSION);
            DebugUtil.outputError("PayServiceImpl", "act", e);
            jSONObject = jSONObject2;
            if (jSONObject != null) {
                str = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
            Intent intent = new Intent(currentActivity, (Class<?>) OnePixelPayActivity.class);
            intent.putExtra("is_ali_pay", true);
            intent.putExtra("ali_pay_params", str);
            intent.putExtra(Constants.APP_ID, getAppContext().getAppInfo().getAppId());
            ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: X.0JOK
                @Override // com.tt.miniapphost.process.callback.IpcCallback
                public final void onIpcCallback(Bundle bundle) {
                    if (bundle != null) {
                        String string = bundle.getString("result_type");
                        if ("result_type_success".equals(string)) {
                            simpleOperateListener.onCompleted(BaseOperateResult.createOK());
                            InnerEventHelper.mpTechnologyMsg(this.LIZIZ.getAppContext(), ResUtils.getString(R.string.__res_0x7f115934));
                            return;
                        }
                        if ("result_type_cancel".equals(string)) {
                            simpleOperateListener.onCompleted(BaseOperateResult.createSpecifyCommonError(ResultType.ERROR_USER_CANCEL, null));
                            InnerEventHelper.mpTechnologyMsg(this.LIZIZ.getAppContext(), ResUtils.getString(R.string.__res_0x7f115932));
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
                            InnerEventHelper.mpTechnologyMsg(appContext, StringBuilderCache.release(sb));
                        }
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
        }
        str = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intent intent2 = new Intent(currentActivity, (Class<?>) OnePixelPayActivity.class);
        intent2.putExtra("is_ali_pay", true);
        intent2.putExtra("ali_pay_params", str);
        intent2.putExtra(Constants.APP_ID, getAppContext().getAppInfo().getAppId());
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent2, new IpcCallback() { // from class: X.0JOK
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) {
                if (bundle != null) {
                    String string = bundle.getString("result_type");
                    if ("result_type_success".equals(string)) {
                        simpleOperateListener.onCompleted(BaseOperateResult.createOK());
                        InnerEventHelper.mpTechnologyMsg(this.LIZIZ.getAppContext(), ResUtils.getString(R.string.__res_0x7f115934));
                        return;
                    }
                    if ("result_type_cancel".equals(string)) {
                        simpleOperateListener.onCompleted(BaseOperateResult.createSpecifyCommonError(ResultType.ERROR_USER_CANCEL, null));
                        InnerEventHelper.mpTechnologyMsg(this.LIZIZ.getAppContext(), ResUtils.getString(R.string.__res_0x7f115932));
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
                        InnerEventHelper.mpTechnologyMsg(appContext, StringBuilderCache.release(sb));
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent2);
    }

    @Override // com.bytedance.bdp.app.miniapp.se.contextservice.pay.PayService
    public void payOnSchema(PayService.Channel channel, final String str, String str2, FrameLayout.LayoutParams layoutParams, C0JTU c0jtu) {
        final Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            c0jtu.onPayFail("activity is null");
            return;
        }
        final C0JTS c0jts = new C0JTS(this, c0jtu, currentActivity);
        BdpAppContext appContext = getAppContext();
        if (channel == PayService.Channel.INTENT) {
            if (c0jts.LIZIZ(str)) {
                BdpPool.runOnMain(new Runnable() { // from class: X.0JTP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0JTR.LIZJ(currentActivity, str, c0jts);
                    }
                });
                return;
            }
            c0jts.onPayFail("can't intent");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can't intent. url:");
            sb.append(str);
            BdpLogger.e("PayManager", StringBuilderCache.release(sb));
            return;
        }
        if (channel == PayService.Channel.WEBVIEW) {
            BdpPool.runOnMain(new C0JTK(currentActivity, layoutParams, c0jts, appContext, str, str2));
            return;
        }
        c0jts.onPayFail("invalid channel");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("channel is invalid. channel:");
        sb2.append(channel.name());
        BdpLogger.e("PayManager", StringBuilderCache.release(sb2));
    }
}
