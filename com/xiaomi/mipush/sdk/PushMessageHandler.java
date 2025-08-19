package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.IBinder;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.xiaomi.mipush.sdk.MessageHandleService;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.xiaomi.push.ds;
import com.xiaomi.push.ec;
import com.xiaomi.push.gi;
import com.xiaomi.push.ho;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class PushMessageHandler extends BaseService {
    public static List<MiPushClient.ICallbackResult> a = new ArrayList();
    public static List<MiPushClient.MiPushClientCallback> b = new ArrayList();

    /* renamed from: a, reason: collision with other field name */
    public static ThreadPoolExecutor f140a = new TransmitThreadPoolExecutor(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue());

    public interface a extends Serializable {
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_xiaomi_mipush_sdk_PushMessageHandler_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_xiaomi_mipush_sdk_PushMessageHandler__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_xiaomi_mipush_sdk_PushMessageHandler__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_xiaomi_mipush_sdk_PushMessageHandler_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public static void a(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) PushMessageHandler.class));
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m1120a("PushMessageHandler", e.getMessage());
        }
    }

    public static void a(Context context, Intent intent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addjob PushMessageHandler ");
        sb.append(intent);
        com.xiaomi.channel.commonutils.logger.b.m1124b("PushMessageHandler", StringBuilderCache.release(sb));
        if (intent != null) {
            c(context, intent);
            a(context);
        }
    }

    public static void a(Context context, Intent intent, ResolveInfo resolveInfo, boolean z) {
        try {
            MessageHandleService.a aVar = new MessageHandleService.a(intent, (PushMessageReceiver) com.xiaomi.push.q.a(context, resolveInfo.activityInfo.name).newInstance());
            if (z) {
                MessageHandleService.a(context.getApplicationContext(), aVar);
            } else {
                MessageHandleService.addJob(context.getApplicationContext(), aVar);
            }
            MessageHandleService.a(context, new Intent(context.getApplicationContext(), (Class<?>) MessageHandleService.class));
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.a(th);
        }
    }

    public static void a(long j, String str, String str2) {
        synchronized (b) {
            Iterator<MiPushClient.MiPushClientCallback> it = b.iterator();
            while (it.hasNext()) {
                it.next().onInitializeResult(j, str, str2);
            }
        }
    }

    public static void a(Context context, String str, String str2, long j, String str3, List<String> list) {
        synchronized (b) {
            for (MiPushClient.MiPushClientCallback miPushClientCallback : b) {
                if (a(str, miPushClientCallback.getCategory())) {
                    miPushClientCallback.onCommandResult(str2, j, str3, list);
                }
            }
        }
    }

    public static boolean a(String str, String str2) {
        return (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) || TextUtils.equals(str, str2);
    }

    /* renamed from: b, reason: collision with other method in class */
    public static boolean m1145b() {
        return b.isEmpty();
    }

    public static void a() {
        synchronized (b) {
            b.clear();
        }
    }

    public static void b() {
        synchronized (a) {
            a.clear();
        }
    }

    @Override // com.xiaomi.mipush.sdk.BaseService
    /* renamed from: a, reason: collision with other method in class */
    public boolean mo1146a() {
        ThreadPoolExecutor threadPoolExecutor = f140a;
        if (threadPoolExecutor != null && threadPoolExecutor.getQueue() != null && f140a.getQueue().size() > 0) {
            return true;
        }
        return false;
    }

    public static void a(MiPushClient.ICallbackResult iCallbackResult) {
        synchronized (a) {
            if (!a.contains(iCallbackResult)) {
                a.add(iCallbackResult);
            }
        }
    }

    public static void a(MiPushClient.MiPushClientCallback miPushClientCallback) {
        synchronized (b) {
            if (!b.contains(miPushClientCallback)) {
                b.add(miPushClientCallback);
            }
        }
    }

    public static void b(Context context) {
        try {
            Intent intent = new Intent();
            intent.setPackage(context.getPackageName());
            intent.setAction("action_clicked_activity_finish");
            context.sendBroadcast(intent, c.a(context));
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("callback sync error");
            sb.append(e);
            com.xiaomi.channel.commonutils.logger.b.m1120a("PushMessageHandler", StringBuilderCache.release(sb));
        }
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public void onStart(Intent intent, int i) {
        super.onStart(intent, i);
        c(getApplicationContext(), intent);
    }

    public static void com_xiaomi_mipush_sdk_PushMessageHandler_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(PushMessageHandler pushMessageHandler, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        pushMessageHandler.com_xiaomi_mipush_sdk_PushMessageHandler__attachBaseContext$___twin___(context);
    }

    public static void c(final Context context, final Intent intent) {
        String str;
        if (intent != null && !f140a.isShutdown()) {
            f140a.execute(new Runnable() { // from class: com.xiaomi.mipush.sdk.PushMessageHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    PushMessageHandler.b(context, intent);
                }
            });
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("-->scheduleJob() fail, case");
        if (intent == null) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        sb.append(str);
        com.xiaomi.channel.commonutils.logger.b.d("PushMessageHandler", StringBuilderCache.release(sb));
    }

    public static void a(Context context, MiPushCommandMessage miPushCommandMessage) {
        synchronized (a) {
            for (MiPushClient.ICallbackResult iCallbackResult : a) {
                if (iCallbackResult instanceof MiPushClient.UPSRegisterCallBack) {
                    MiPushClient.TokenResult tokenResult = new MiPushClient.TokenResult();
                    if (miPushCommandMessage != null && miPushCommandMessage.getCommandArguments() != null && miPushCommandMessage.getCommandArguments().size() > 0) {
                        tokenResult.setResultCode(miPushCommandMessage.getResultCode());
                        tokenResult.setToken(miPushCommandMessage.getCommandArguments().get(0));
                    }
                    iCallbackResult.onResult(tokenResult);
                }
            }
        }
    }

    public static void a(Context context, MiPushMessage miPushMessage) {
        synchronized (b) {
            for (MiPushClient.MiPushClientCallback miPushClientCallback : b) {
                if (a(miPushMessage.getCategory(), miPushClientCallback.getCategory())) {
                    miPushClientCallback.onReceiveMessage(miPushMessage.getContent(), miPushMessage.getAlias(), miPushMessage.getTopic(), miPushMessage.isNotified());
                    miPushClientCallback.onReceiveMessage(miPushMessage);
                }
            }
        }
    }

    public static void b(Context context, Intent intent) {
        boolean booleanExtra;
        try {
            booleanExtra = intent.getBooleanExtra("is_clicked_activity_call", false);
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.m1120a("PushMessageHandler", "intent unparcel error:" + th);
            booleanExtra = false;
        }
        try {
            com.xiaomi.channel.commonutils.logger.b.m1121a("PushMessageHandler", "-->onHandleIntent(): action=", intent.getAction());
        } catch (Throwable th2) {
            try {
                com.xiaomi.channel.commonutils.logger.b.a("PushMessageHandler", th2);
                ds.a(context).a(context.getPackageName(), intent, "10");
                if (!booleanExtra) {
                    return;
                }
            } finally {
                if (booleanExtra) {
                    b(context);
                }
            }
        }
        if ("com.xiaomi.mipush.SEND_TINYDATA".equals(intent.getAction())) {
            gi giVar = new gi();
            ho.a(giVar, intent.getByteArrayExtra("mipush_payload"));
            com.xiaomi.channel.commonutils.logger.b.m1124b("PushMessageHandler", "PushMessageHandler.onHandleIntent " + giVar.d());
            MiTinyDataClient.upload(context, giVar);
        } else if (1 == PushMessageHelper.getPushMode(context)) {
            if (m1145b()) {
                com.xiaomi.channel.commonutils.logger.b.c("PushMessageHandler", "receive a message before application calling initialize");
                if (booleanExtra) {
                    b(context);
                    return;
                }
                return;
            }
            a aVarA = t.a(context).a(intent);
            if (aVarA != null) {
                a(context, aVarA);
            }
        } else if (!"com.xiaomi.mipush.sdk.SYNC_LOG".equals(intent.getAction())) {
            Intent intent2 = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
            intent2.setPackage(context.getPackageName());
            intent2.putExtras(intent);
            try {
                List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent2, 32);
                if (listQueryBroadcastReceivers != null) {
                    for (ResolveInfo resolveInfo : listQueryBroadcastReceivers) {
                        ActivityInfo activityInfo = resolveInfo.activityInfo;
                        if (activityInfo != null && activityInfo.packageName.equals(context.getPackageName()) && PushMessageReceiver.class.isAssignableFrom(com.xiaomi.push.q.a(context, resolveInfo.activityInfo.name))) {
                            a(context, intent2, resolveInfo, booleanExtra);
                            break;
                        }
                    }
                    com.xiaomi.channel.commonutils.logger.b.c("PushMessageHandler", "cannot find the receiver to handler this message, check your manifest");
                    ds.a(context).a(context.getPackageName(), intent, "11");
                } else {
                    com.xiaomi.channel.commonutils.logger.b.c("PushMessageHandler", "cannot find the receiver to handler this message, check your manifest");
                    ds.a(context).a(context.getPackageName(), intent, "11");
                }
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.a("PushMessageHandler", e);
                ds.a(context).a(context.getPackageName(), intent, GeckoXAdapter.DEFAULT_BUCKET_ID);
            }
        }
    }

    public static void a(Context context, a aVar) {
        if (aVar instanceof MiPushMessage) {
            a(context, (MiPushMessage) aVar);
            return;
        }
        if (!(aVar instanceof MiPushCommandMessage)) {
            return;
        }
        MiPushCommandMessage miPushCommandMessage = (MiPushCommandMessage) aVar;
        String command = miPushCommandMessage.getCommand();
        String str = null;
        if (ec.COMMAND_REGISTER.f457a.equals(command)) {
            List<String> commandArguments = miPushCommandMessage.getCommandArguments();
            if (commandArguments != null && !commandArguments.isEmpty()) {
                str = commandArguments.get(0);
            }
            a(miPushCommandMessage.getResultCode(), miPushCommandMessage.getReason(), str);
            return;
        }
        if (!ec.COMMAND_SET_ALIAS.f457a.equals(command) && !ec.COMMAND_UNSET_ALIAS.f457a.equals(command) && !ec.COMMAND_SET_ACCEPT_TIME.f457a.equals(command)) {
            if (ec.COMMAND_SUBSCRIBE_TOPIC.f457a.equals(command)) {
                List<String> commandArguments2 = miPushCommandMessage.getCommandArguments();
                if (commandArguments2 != null && !commandArguments2.isEmpty()) {
                    str = commandArguments2.get(0);
                }
                a(context, miPushCommandMessage.getCategory(), miPushCommandMessage.getResultCode(), miPushCommandMessage.getReason(), str);
                return;
            }
            if (!ec.COMMAND_UNSUBSCRIBE_TOPIC.f457a.equals(command)) {
                return;
            }
            List<String> commandArguments3 = miPushCommandMessage.getCommandArguments();
            if (commandArguments3 != null && !commandArguments3.isEmpty()) {
                str = commandArguments3.get(0);
            }
            b(context, miPushCommandMessage.getCategory(), miPushCommandMessage.getResultCode(), miPushCommandMessage.getReason(), str);
            return;
        }
        a(context, miPushCommandMessage.getCategory(), command, miPushCommandMessage.getResultCode(), miPushCommandMessage.getReason(), miPushCommandMessage.getCommandArguments());
    }

    public static int com_xiaomi_mipush_sdk_PushMessageHandler_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(PushMessageHandler pushMessageHandler, Intent intent, int i, int i2) {
        int iCom_xiaomi_mipush_sdk_PushMessageHandler__onStartCommand$___twin___ = pushMessageHandler.com_xiaomi_mipush_sdk_PushMessageHandler__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(pushMessageHandler.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(pushMessageHandler.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(pushMessageHandler.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_xiaomi_mipush_sdk_PushMessageHandler__onStartCommand$___twin___;
    }

    public static void b(Context context, String str, long j, String str2, String str3) {
        synchronized (b) {
            for (MiPushClient.MiPushClientCallback miPushClientCallback : b) {
                if (a(str, miPushClientCallback.getCategory())) {
                    miPushClientCallback.onUnsubscribeResult(j, str2, str3);
                }
            }
        }
    }

    public static void a(Context context, String str, long j, String str2, String str3) {
        synchronized (b) {
            for (MiPushClient.MiPushClientCallback miPushClientCallback : b) {
                if (a(str, miPushClientCallback.getCategory())) {
                    miPushClientCallback.onSubscribeResult(j, str2, str3);
                }
            }
        }
    }
}
