package com.huawei.hms.push;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.utils.BaseUtils;
import com.huawei.hms.push.e;
import com.huawei.hms.push.utils.PushBiUtil;
import com.huawei.hms.support.log.HMSLog;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class HmsMessageService extends Service {
    public final Messenger a = new Messenger(new e(new b()));

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_huawei_hms_push_HmsMessageService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_huawei_hms_push_HmsMessageService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public void onDeletedMessages() {
    }

    public void onMessageDelivered(String str, Exception exc) {
    }

    public void onMessageReceived(RemoteMessage remoteMessage) {
    }

    public void onMessageSent(String str) {
    }

    public void onNewToken(String str) {
    }

    public void onNewToken(String str, Bundle bundle) {
    }

    public void onSendError(String str, Exception exc) {
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return com_huawei_hms_push_HmsMessageService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public void onTokenError(Exception exc) {
    }

    public void onTokenError(Exception exc, Bundle bundle) {
    }

    @Override // android.app.Service
    public void onDestroy() {
        HMSLog.i("HmsMessageService", "start to destroy");
        super.onDestroy();
    }

    public class b implements e.a {
        public b() {
        }

        @Override // com.huawei.hms.push.e.a
        public void a(Message message) {
            if (message == null) {
                HMSLog.e("HmsMessageService", "receive message is null");
                return;
            }
            HMSLog.i("HmsMessageService", "handle message start...");
            Bundle data = Message.obtain(message).getData();
            if (data != null) {
                Intent intent = new Intent();
                intent.putExtras(data);
                intent.putExtra("inputType", data.getInt("inputType", -1));
                HmsMessageService.this.handleIntentMessage(intent);
            }
        }
    }

    public void doMsgReceived(Intent intent) {
        onMessageReceived(new RemoteMessage(a(intent)));
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        HMSLog.i("HmsMessageService", "start to bind");
        return this.a.getBinder();
    }

    private Bundle a(Intent intent) {
        Bundle bundle = new Bundle();
        bundle.putString("message_id", intent.getStringExtra("message_id"));
        bundle.putByteArray("message_body", intent.getByteArrayExtra("message_body"));
        bundle.putString("device_token", intent.getStringExtra("device_token"));
        if (intent.getIntExtra("inputType", -1) == 1) {
            bundle.putInt("inputType", 1);
        }
        return bundle;
    }

    private void b(Intent intent) {
        HMSLog.i("HmsMessageService", "parse batch response.");
        String stringExtra = intent.getStringExtra("batchMsgbody");
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(stringExtra);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                String strOptString = jSONObject.optString("transactionId");
                String strOptString2 = jSONObject.optString("msgId");
                int iOptInt = jSONObject.optInt("ret", ErrorEnum.ERROR_UNKNOWN.getInternalCode());
                if (ErrorEnum.SUCCESS.getInternalCode() == iOptInt) {
                    b(strOptString, strOptString2);
                } else {
                    b(strOptString, strOptString2, iOptInt);
                }
            }
        } catch (JSONException unused) {
            HMSLog.w("HmsMessageService", "parse batch response failed.");
        }
    }

    public void handleIntentMessage(Intent intent) {
        if (intent == null) {
            HMSLog.e("HmsMessageService", "receive message is null");
            return;
        }
        try {
            String stringExtra = intent.getStringExtra("message_id");
            String stringExtra2 = intent.getStringExtra(PushMessageHelper.MESSAGE_TYPE);
            String stringExtra3 = intent.getStringExtra("transaction_id");
            if ("new_token".equals(stringExtra2)) {
                HMSLog.i("HmsMessageService", "onNewToken");
                a(intent, stringExtra3);
                return;
            }
            if ("received_message".equals(stringExtra2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMessageReceived, message id:");
                sb.append(stringExtra);
                HMSLog.i("HmsMessageService", StringBuilderCache.release(sb));
                a("push.receiveMessage", stringExtra, ErrorEnum.SUCCESS.getInternalCode());
                doMsgReceived(intent);
                return;
            }
            if ("sent_message".equals(stringExtra2)) {
                b(stringExtra3, stringExtra);
                return;
            }
            if ("send_error".equals(stringExtra2)) {
                b(stringExtra3, stringExtra, intent.getIntExtra("error", ErrorEnum.ERROR_UNKNOWN.getInternalCode()));
                return;
            }
            if ("delivery".equals(stringExtra2)) {
                int intExtra = intent.getIntExtra("error", ErrorEnum.ERROR_APP_SERVER_NOT_ONLINE.getInternalCode());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onMessageDelivery, message id:");
                sb2.append(stringExtra);
                sb2.append(", status:");
                sb2.append(intExtra);
                sb2.append(", transactionId: ");
                sb2.append(stringExtra3);
                HMSLog.i("HmsMessageService", StringBuilderCache.release(sb2));
                a("push.deliveryMessage", stringExtra3, intExtra);
                onMessageDelivered(stringExtra, new SendException(intExtra));
                return;
            }
            if ("server_deleted_message".equals(stringExtra2)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("delete message, message id:");
                sb3.append(stringExtra);
                HMSLog.i("HmsMessageService", StringBuilderCache.release(sb3));
                onDeletedMessages();
                return;
            }
            if ("batchSent".equals(stringExtra2)) {
                b(intent);
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Receive unknown message: ");
            sb4.append(stringExtra2);
            HMSLog.e("HmsMessageService", StringBuilderCache.release(sb4));
        } catch (RuntimeException e) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("handle intent RuntimeException: ");
            sb5.append(e.getMessage());
            HMSLog.e("HmsMessageService", StringBuilderCache.release(sb5));
        } catch (Exception e2) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("handle intent exception: ");
            sb6.append(e2.getMessage());
            HMSLog.e("HmsMessageService", StringBuilderCache.release(sb6));
        }
    }

    public static void com_huawei_hms_push_HmsMessageService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(HmsMessageService hmsMessageService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        hmsMessageService.com_huawei_hms_push_HmsMessageService__attachBaseContext$___twin___(context);
    }

    private void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Context applicationContext = getApplicationContext();
        if (!str.equals(BaseUtils.getLocalToken(applicationContext, str2))) {
            HMSLog.i("HmsMessageService", "receive a new token, refresh the local token");
            BaseUtils.saveToken(applicationContext, str2, str);
        }
        if (TextUtils.isEmpty(str2)) {
            BaseUtils.reportAaidToken(applicationContext, str);
        }
    }

    private void b(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMessageSent, message id:");
        sb.append(str2);
        sb.append(", transactionId: ");
        sb.append(str);
        HMSLog.i("HmsMessageService", StringBuilderCache.release(sb));
        a("push.sendMessageRet", str, ErrorEnum.SUCCESS.getInternalCode());
        onMessageSent(str2);
    }

    private void a(Intent intent, String str) {
        ErrorEnum errorEnum = ErrorEnum.SUCCESS;
        int intExtra = intent.getIntExtra("error", errorEnum.getInternalCode());
        a("push.onNewToken", str, intExtra);
        String stringExtra = intent.getStringExtra("subjectId");
        String stringExtra2 = intent.getStringExtra("message_proxy_type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doOnNewToken:transactionId = ");
        sb.append(str);
        sb.append(" , internalCode = ");
        sb.append(intExtra);
        sb.append(",subjectId:");
        sb.append(stringExtra);
        sb.append(",proxyType:");
        sb.append(stringExtra2);
        HMSLog.i("HmsMessageService", StringBuilderCache.release(sb));
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(stringExtra)) {
            bundle.putString("subject_id", stringExtra);
        }
        if (!TextUtils.isEmpty(stringExtra2)) {
            bundle.putString("proxy_type", stringExtra2);
        }
        if (intExtra == errorEnum.getInternalCode()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Apply token OnNewToken, subId: ");
            sb2.append(stringExtra);
            HMSLog.i("HmsMessageService", StringBuilderCache.release(sb2));
            a(intent, bundle, stringExtra);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Apply token failed, subId: ");
        sb3.append(stringExtra);
        HMSLog.i("HmsMessageService", StringBuilderCache.release(sb3));
        a(intent, bundle, stringExtra, intExtra);
    }

    private void a(String str, String str2, int i) {
        if (TextUtils.isEmpty(str2)) {
            str2 = "null";
        }
        PushBiUtil.reportExit(getApplicationContext(), str, str2, i);
    }

    public int com_huawei_hms_push_HmsMessageService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start to command , startId = ");
        sb.append(i2);
        HMSLog.i("HmsMessageService", StringBuilderCache.release(sb));
        handleIntentMessage(intent);
        return 2;
    }

    private void b(String str, String str2, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSendError, message id:");
        sb.append(str2);
        sb.append(" error:");
        sb.append(i);
        sb.append(", transactionId: ");
        sb.append(str);
        HMSLog.i("HmsMessageService", StringBuilderCache.release(sb));
        a("push.sendMessageRet", str, i);
        onSendError(str2, new SendException(i));
    }

    private synchronized void a(Intent intent, Bundle bundle, String str) {
        String stringExtra = intent.getStringExtra("device_token");
        a(stringExtra, str);
        Context applicationContext = getApplicationContext();
        boolean z = !TextUtils.isEmpty(BaseUtils.getCacheData(applicationContext, applicationContext.getPackageName(), false));
        if (bundle.isEmpty() && z) {
            HMSLog.i("HmsMessageService", "onNewToken to host app.");
            onNewToken(stringExtra);
            BaseUtils.deleteCacheData(applicationContext, applicationContext.getPackageName());
        }
        if (TextUtils.isEmpty(str)) {
            String[] subjectIds = BaseUtils.getSubjectIds(applicationContext);
            if (subjectIds == null || subjectIds.length == 0) {
                HMSLog.i("HmsMessageService", "onNewToken to host app with bundle.");
                bundle.putString("belongId", intent.getStringExtra("belongId"));
                onNewToken(stringExtra, bundle);
                return;
            }
            for (int i = 0; i < subjectIds.length; i++) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("subject_id", subjectIds[i]);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onNewToken to sub app, subjectId:");
                sb.append(subjectIds[i]);
                HMSLog.i("HmsMessageService", StringBuilderCache.release(sb));
                onNewToken(stringExtra, bundle2);
                a(stringExtra, subjectIds[i]);
            }
            BaseUtils.clearSubjectIds(applicationContext);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onNewToken to sub app, subjectId:");
            sb2.append(str);
            HMSLog.i("HmsMessageService", StringBuilderCache.release(sb2));
            onNewToken(stringExtra, bundle);
        }
    }

    public static int com_huawei_hms_push_HmsMessageService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(HmsMessageService hmsMessageService, Intent intent, int i, int i2) {
        int iCom_huawei_hms_push_HmsMessageService__onStartCommand$___twin___ = hmsMessageService.com_huawei_hms_push_HmsMessageService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(hmsMessageService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(hmsMessageService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(hmsMessageService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_huawei_hms_push_HmsMessageService__onStartCommand$___twin___;
    }

    private synchronized void a(Intent intent, Bundle bundle, String str, int i) {
        Context applicationContext = getApplicationContext();
        boolean z = !TextUtils.isEmpty(BaseUtils.getCacheData(applicationContext, applicationContext.getPackageName(), false));
        if (bundle.isEmpty() && z) {
            HMSLog.i("HmsMessageService", "onTokenError to host app.");
            onTokenError(new BaseException(i));
            BaseUtils.deleteCacheData(applicationContext, applicationContext.getPackageName());
        }
        if (TextUtils.isEmpty(str)) {
            String[] subjectIds = BaseUtils.getSubjectIds(applicationContext);
            if (subjectIds == null || subjectIds.length == 0) {
                HMSLog.i("HmsMessageService", "onTokenError to host app with bundle.");
                onTokenError(new BaseException(i), bundle);
                return;
            }
            for (int i2 = 0; i2 < subjectIds.length; i2++) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("subject_id", subjectIds[i2]);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onTokenError to sub app, subjectId:");
                sb.append(subjectIds[i2]);
                HMSLog.i("HmsMessageService", StringBuilderCache.release(sb));
                onTokenError(new BaseException(i), bundle2);
            }
            BaseUtils.clearSubjectIds(applicationContext);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onTokenError to sub app, subjectId:");
            sb2.append(str);
            HMSLog.i("HmsMessageService", StringBuilderCache.release(sb2));
            onTokenError(new BaseException(i), bundle);
        }
    }
}
