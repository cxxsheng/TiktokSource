package com.ss.android.newmedia.message;

import X.C0HZ3;
import X.C0HZA;
import X.C0HZB;
import X.C440770HAa;
import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.PowerManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.notification.PushMsgHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;

/* loaded from: classes3.dex */
public class MessageReceiverService extends IntentService implements WeakHandler.IHandler {
    public WeakHandler mHandler;
    public Messenger mMessenger;

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_ss_android_newmedia_message_MessageReceiverService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_ss_android_newmedia_message_MessageReceiverService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
    }

    @Override // android.app.IntentService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return com_ss_android_newmedia_message_MessageReceiverService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.app.IntentService, android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    public MessageReceiverService() {
        super("MessageReceiverService");
    }

    private Messenger getMessenger() {
        if (this.mMessenger == null) {
            WeakHandler weakHandler = new WeakHandler(this);
            QmiHandler.setName2(weakHandler, "MessageReceiverService_getMessenger_mHandler");
            this.mHandler = weakHandler;
            this.mMessenger = new Messenger(this.mHandler);
        }
        return this.mMessenger;
    }

    private Handler getServiceHandler() throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = IntentService.class.getDeclaredField("mServiceHandler");
            declaredField.setAccessible(true);
            return (Handler) declaredField.get(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.new3.mes.MessageReceiverService", "getServiceHandler", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    private void tryWakeupScreen() {
        PowerManager powerManager = (PowerManager) getSystemService("power");
        C0HZB.LIZIZ().getClass();
        if (C0HZB.LIZLLL().LJJLIIIJLLLLLLLZ()) {
            boolean zIsInteractive = powerManager.isInteractive();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryWakeupScreen isScreenOn = ");
            sb.append(zIsInteractive);
            C0HZA.LIZIZ("MessageReceiverService", StringBuilderCache.release(sb));
            if (zIsInteractive) {
                return;
            }
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(268435462, "MessageReceiverService");
            C0HZB.LIZIZ().getClass();
            wakeLockNewWakeLock.acquire(C0HZB.LIZLLL().LJJIFFI());
        }
    }

    private String handleMySelfPushIntent(Intent intent) {
        if (intent == null || !"com.ss.android.message".equals(intent.getAction())) {
            return null;
        }
        return intent.getStringExtra("message_data");
    }

    @Override // android.app.IntentService, android.app.Service
    public IBinder onBind(final Intent intent) {
        C0HZA.LIZIZ("MessageReceiverService", "onBind");
        if (intent != null) {
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HAq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.onHandleIntent(intent);
                    this.b.stopSelf();
                }
            });
        }
        return getMessenger().getBinder();
    }

    @Override // android.app.IntentService
    public void onHandleIntent(Intent intent) {
        try {
            onReceive(this, intent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.new3.mes.MessageReceiverService", "onHandleIntent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void com_ss_android_newmedia_message_MessageReceiverService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(MessageReceiverService messageReceiverService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        messageReceiverService.com_ss_android_newmedia_message_MessageReceiverService__attachBaseContext$___twin___(context);
    }

    public void onReceive(Context context, Intent intent) {
        if (context != null && intent != null) {
            String action = intent.getAction();
            if (action != null) {
                C0HZA.LIZIZ("MessageReceiverService", "action = ".concat(action));
            }
            C0HZB.LIZIZ().getClass();
            if (!C0HZB.LJ()) {
                StringBuilder sb = new StringBuilder("notify enable = ");
                C0HZB.LIZIZ().getClass();
                sb.append(C0HZB.LJ());
                C0HZA.LJI("MessageReceiverService", sb.toString());
                return;
            }
            try {
                if ("com.ss.android.message".equals(action)) {
                    String strHandleMySelfPushIntent = handleMySelfPushIntent(intent);
                    if (StringUtils.isEmpty(strHandleMySelfPushIntent)) {
                        return;
                    }
                    C0HZA.LIZIZ("MessageReceiverService", "message received, msg is: " + strHandleMySelfPushIntent);
                    ((PushMsgHandler) C0HZ3.LJIJ()).LIZLLL(2, strHandleMySelfPushIntent, null);
                    tryWakeupScreen();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.new3.mes.MessageReceiverService", "orec1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0041 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int com_ss_android_newmedia_message_MessageReceiverService__onStartCommand$___twin___(final android.content.Intent r7, int r8, final int r9) {
        /*
            r6 = this;
            java.lang.String r5 = "1"
            java.lang.String r4 = "com_ss_android_newmedia_message_MessageReceiverService__onStartCommand$___twin___"
            java.lang.String r3 = "c.s.a.new3.mes.MessageReceiverService"
            r2 = 2
            int r1 = super.onStartCommand(r7, r8, r9)     // Catch: java.lang.Throwable -> Lc java.lang.NullPointerException -> L16
            goto L32
        Lc:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            goto L31
        L16:
            r1 = move-exception
            java.lang.String r0 = "java/lang/NullPointerException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            android.os.Handler r0 = r6.getServiceHandler()
            if (r0 != 0) goto L31
            X.0HAa r1 = X.C440770HAa.LIZJ()
            X.0HAp r0 = new X.0HAp
            r0.<init>()
            r1.LIZLLL(r0)
        L31:
            r1 = 2
        L32:
            java.lang.Class<X.0HBU> r0 = X.C0HBU.class
            com.ss.android.ug.bus.IUgBusService r0 = X.C0HKM.LIZ(r0)
            X.0HBU r0 = (X.C0HBU) r0
            boolean r0 = r0.LJIIIIZZ()
            if (r0 == 0) goto L41
            return r2
        L41:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.newmedia.message.MessageReceiverService.com_ss_android_newmedia_message_MessageReceiverService__onStartCommand$___twin___(android.content.Intent, int, int):int");
    }

    public static int com_ss_android_newmedia_message_MessageReceiverService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(MessageReceiverService messageReceiverService, Intent intent, int i, int i2) {
        int iCom_ss_android_newmedia_message_MessageReceiverService__onStartCommand$___twin___ = messageReceiverService.com_ss_android_newmedia_message_MessageReceiverService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(messageReceiverService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(messageReceiverService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(messageReceiverService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_ss_android_newmedia_message_MessageReceiverService__onStartCommand$___twin___;
    }
}
