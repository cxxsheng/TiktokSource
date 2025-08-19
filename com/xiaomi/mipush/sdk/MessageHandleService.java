package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.xiaomi.mipush.sdk.PushMessageHandler;
import com.xiaomi.push.ad;
import com.xiaomi.push.ds;
import com.xiaomi.push.ec;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class MessageHandleService extends BaseService {
    public static ConcurrentLinkedQueue<a> a = new ConcurrentLinkedQueue<>();

    /* renamed from: a, reason: collision with other field name */
    public static ExecutorService f126a = new TransmitThreadPoolExecutor(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue());

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_xiaomi_mipush_sdk_MessageHandleService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_xiaomi_mipush_sdk_MessageHandleService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_xiaomi_mipush_sdk_MessageHandleService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_xiaomi_mipush_sdk_MessageHandleService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public static class a {
        public Intent a;

        /* renamed from: a, reason: collision with other field name */
        public PushMessageReceiver f128a;

        public Intent a() {
            return this.a;
        }

        /* renamed from: a, reason: collision with other method in class */
        public PushMessageReceiver m1140a() {
            return this.f128a;
        }

        public a(Intent intent, PushMessageReceiver pushMessageReceiver) {
            this.f128a = pushMessageReceiver;
            this.a = intent;
        }
    }

    @Override // com.xiaomi.mipush.sdk.BaseService
    /* renamed from: a */
    public boolean mo1146a() {
        ConcurrentLinkedQueue<a> concurrentLinkedQueue = a;
        if (concurrentLinkedQueue != null && concurrentLinkedQueue.size() > 0) {
            return true;
        }
        return false;
    }

    public static void b(final Context context) {
        if (!f126a.isShutdown()) {
            f126a.execute(new Runnable() { // from class: com.xiaomi.mipush.sdk.MessageHandleService.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    MessageHandleService.c(context);
                }
            });
        }
    }

    public static void c(Context context) {
        try {
            a(context, a.poll());
        } catch (RuntimeException e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }

    public static void startService(final Context context) {
        final Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) MessageHandleService.class));
        ad.a(context).a(new Runnable() { // from class: com.xiaomi.mipush.sdk.MessageHandleService.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
                } catch (Exception e) {
                    com.xiaomi.channel.commonutils.logger.b.m1119a(e.getMessage());
                }
            }
        });
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public void onStart(Intent intent, int i) {
        super.onStart(intent, i);
    }

    public static void a(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        b(context);
    }

    public static void addJob(Context context, a aVar) {
        if (aVar != null) {
            a.add(aVar);
            b(context);
            startService(context);
        }
    }

    public static void com_xiaomi_mipush_sdk_MessageHandleService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(MessageHandleService messageHandleService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        messageHandleService.com_xiaomi_mipush_sdk_MessageHandleService__attachBaseContext$___twin___(context);
    }

    public static void a(Context context, a aVar) {
        String[] stringArrayExtra;
        if (aVar == null) {
            return;
        }
        try {
            PushMessageReceiver pushMessageReceiverM1140a = aVar.m1140a();
            Intent intentA = aVar.a();
            int intExtra = intentA.getIntExtra(PushMessageHelper.MESSAGE_TYPE, 1);
            if (intExtra != 1) {
                if (intExtra != 3) {
                    if (intExtra == 5 && PushMessageHelper.ERROR_TYPE_NEED_PERMISSION.equals(intentA.getStringExtra(PushMessageHelper.ERROR_TYPE)) && (stringArrayExtra = intentA.getStringArrayExtra(PushMessageHelper.ERROR_MESSAGE)) != null) {
                        com.xiaomi.channel.commonutils.logger.b.e("begin execute onRequirePermissions, lack of necessary permissions");
                        pushMessageReceiverM1140a.onRequirePermissions(context, stringArrayExtra);
                        return;
                    }
                    return;
                }
                MiPushCommandMessage miPushCommandMessage = (MiPushCommandMessage) intentA.getSerializableExtra(PushMessageHelper.KEY_COMMAND);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("(Local) begin execute onCommandResult, command=");
                sb.append(miPushCommandMessage.getCommand());
                sb.append(", resultCode=");
                sb.append(miPushCommandMessage.getResultCode());
                sb.append(", reason=");
                sb.append(miPushCommandMessage.getReason());
                com.xiaomi.channel.commonutils.logger.b.e(StringBuilderCache.release(sb));
                pushMessageReceiverM1140a.onCommandResult(context, miPushCommandMessage);
                if (TextUtils.equals(miPushCommandMessage.getCommand(), ec.COMMAND_REGISTER.f457a)) {
                    pushMessageReceiverM1140a.onReceiveRegisterResult(context, miPushCommandMessage);
                    PushMessageHandler.a(context, miPushCommandMessage);
                    if (miPushCommandMessage.getResultCode() == 0) {
                        f.b(context);
                        return;
                    }
                    return;
                }
                return;
            }
            PushMessageHandler.a aVarA = t.a(context).a(intentA);
            int intExtra2 = intentA.getIntExtra("eventMessageType", -1);
            if (aVarA != null) {
                if (aVarA instanceof MiPushMessage) {
                    MiPushMessage miPushMessage = (MiPushMessage) aVarA;
                    if (!miPushMessage.isArrivedMessage()) {
                        pushMessageReceiverM1140a.onReceiveMessage(context, miPushMessage);
                    }
                    if (miPushMessage.getPassThrough() == 1) {
                        ds.a(context.getApplicationContext()).a(context.getPackageName(), intentA, 2004, (String) null);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("begin execute onReceivePassThroughMessage from ");
                        sb2.append(miPushMessage.getMessageId());
                        com.xiaomi.channel.commonutils.logger.b.d("MessageHandleService", StringBuilderCache.release(sb2));
                        pushMessageReceiverM1140a.onReceivePassThroughMessage(context, miPushMessage);
                        return;
                    }
                    if (miPushMessage.isNotified()) {
                        if (intExtra2 != 1000) {
                            ds.a(context.getApplicationContext()).a(context.getPackageName(), intentA, 3007, (String) null);
                        } else {
                            ds.a(context.getApplicationContext()).a(context.getPackageName(), intentA, 1007, (String) null);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("begin execute onNotificationMessageClicked from\u3000");
                        sb3.append(miPushMessage.getMessageId());
                        com.xiaomi.channel.commonutils.logger.b.d("MessageHandleService", StringBuilderCache.release(sb3));
                        pushMessageReceiverM1140a.onNotificationMessageClicked(context, miPushMessage);
                        return;
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("begin execute onNotificationMessageArrived from ");
                    sb4.append(miPushMessage.getMessageId());
                    com.xiaomi.channel.commonutils.logger.b.d("MessageHandleService", StringBuilderCache.release(sb4));
                    pushMessageReceiverM1140a.onNotificationMessageArrived(context, miPushMessage);
                    return;
                }
                if (aVarA instanceof MiPushCommandMessage) {
                    MiPushCommandMessage miPushCommandMessage2 = (MiPushCommandMessage) aVarA;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("begin execute onCommandResult, command=");
                    sb5.append(miPushCommandMessage2.getCommand());
                    sb5.append(", resultCode=");
                    sb5.append(miPushCommandMessage2.getResultCode());
                    sb5.append(", reason=");
                    sb5.append(miPushCommandMessage2.getReason());
                    com.xiaomi.channel.commonutils.logger.b.d("MessageHandleService", StringBuilderCache.release(sb5));
                    pushMessageReceiverM1140a.onCommandResult(context, miPushCommandMessage2);
                    if (TextUtils.equals(miPushCommandMessage2.getCommand(), ec.COMMAND_REGISTER.f457a)) {
                        pushMessageReceiverM1140a.onReceiveRegisterResult(context, miPushCommandMessage2);
                        PushMessageHandler.a(context, miPushCommandMessage2);
                        if (miPushCommandMessage2.getResultCode() == 0) {
                            f.b(context);
                            return;
                        }
                        return;
                    }
                    return;
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("unknown raw message: ");
                sb6.append(aVarA);
                com.xiaomi.channel.commonutils.logger.b.d("MessageHandleService", StringBuilderCache.release(sb6));
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.d("MessageHandleService", "no message from raw for receiver");
        } catch (RuntimeException e) {
            com.xiaomi.channel.commonutils.logger.b.a("MessageHandleService", e);
        }
    }

    public static int com_xiaomi_mipush_sdk_MessageHandleService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(MessageHandleService messageHandleService, Intent intent, int i, int i2) {
        int iCom_xiaomi_mipush_sdk_MessageHandleService__onStartCommand$___twin___ = messageHandleService.com_xiaomi_mipush_sdk_MessageHandleService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(messageHandleService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(messageHandleService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(messageHandleService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_xiaomi_mipush_sdk_MessageHandleService__onStartCommand$___twin___;
    }
}
