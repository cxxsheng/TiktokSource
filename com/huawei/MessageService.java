package com.huawei;

import X.C0HZ3;
import X.C0HZA;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.notification.PushMsgHandler;
import com.huawei.hms.push.HmsMessageService;
import com.huawei.hms.push.RemoteMessage;
import com.hw.HWPushAdapter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MessageService extends HmsMessageService {
    public final String TAG = "HW-MessageService";

    @Override // com.huawei.hms.push.HmsMessageService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_huawei_MessageService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_huawei_MessageService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_huawei_MessageService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // com.huawei.hms.push.HmsMessageService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_huawei_MessageService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onNewToken(String str) {
        super.onNewToken(str);
        ThreadPlus.submitRunnable(new GetTokenAndUploadRunnable(getApplicationContext(), str));
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onMessageReceived(RemoteMessage remoteMessage) throws JSONException {
        C0HZA.LJI("HW-MessageService", "onMessageReceived is called");
        if (remoteMessage == null) {
            C0HZA.LJ("HW-MessageService", "Received message entity is null!");
            return;
        }
        String data = remoteMessage.getData();
        if (!TextUtils.isEmpty(data)) {
            try {
                JSONObject jSONObject = new JSONObject(data);
                JSONObject jSONObject2 = new JSONObject(jSONObject.optString("android_payload"));
                jSONObject2.put("voip_params", jSONObject.optString("voip_params"));
                jSONObject2.put("push_show_type", jSONObject.optInt("push_show_type"));
                ((PushMsgHandler) C0HZ3.LJIJ()).LJ(null, HWPushAdapter.getHwPush(), jSONObject2, false);
            } catch (JSONException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void com_huawei_MessageService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(MessageService messageService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        messageService.com_huawei_MessageService__attachBaseContext$___twin___(context);
    }

    public static int com_huawei_MessageService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(MessageService messageService, Intent intent, int i, int i2) {
        int iCom_huawei_MessageService__onStartCommand$___twin___ = messageService.com_huawei_MessageService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(messageService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(messageService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(messageService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_huawei_MessageService__onStartCommand$___twin___;
    }
}
