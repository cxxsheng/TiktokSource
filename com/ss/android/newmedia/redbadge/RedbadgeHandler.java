package com.ss.android.newmedia.redbadge;

import X.C0HBO;
import X.C0HBU;
import X.C0HKM;
import X.C0HZA;
import X.C440770HAa;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class RedbadgeHandler extends Service implements WeakHandler.IHandler {
    public WeakHandler mHandler;
    public Messenger mMessenger;

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_ss_android_newmedia_redbadge_RedbadgeHandler_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_ss_android_newmedia_redbadge_RedbadgeHandler__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
    }

    public void onHandleIntent(Intent intent) {
        com_ss_android_newmedia_redbadge_RedbadgeHandler_com_ss_android_ugc_aweme_lancet_PushCrashFixLancet_onHandleIntent(this, intent);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_ss_android_newmedia_redbadge_RedbadgeHandler_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C0HZA.LIZIZ("RedbadgeHandler", "onCreate");
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "RedbadgeHandler_onCreate_mHandler");
        this.mHandler = weakHandler;
        this.mMessenger = new Messenger(this.mHandler);
    }

    @Override // android.app.Service
    public IBinder onBind(final Intent intent) {
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HAl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.onHandleIntent(intent);
                this.b.stopSelf();
            }
        });
        return this.mMessenger.getBinder();
    }

    public void com_ss_android_newmedia_redbadge_RedbadgeHandler__onHandleIntent$___twin___(Intent intent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHandleIntent = ");
        sb.append(intent);
        C0HZA.LIZIZ("RedbadgeHandler", StringBuilderCache.release(sb));
        if (intent == null) {
            return;
        }
        try {
            if ("com.ss.android.redbadge.message".equals(intent.getAction())) {
                String stringExtra = intent.getStringExtra("message_data");
                boolean booleanExtra = intent.getBooleanExtra("has_app_foreground", false);
                C0HBO.LIZLLL(this).LIZIZ(stringExtra, intent.getStringExtra("red_data_from"), intent.getStringExtra("use_last_resp_reason"), booleanExtra);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedbadgeHandler", "com_ss_android_newmedia_redbadge_RedbadgeHandler__onHandleIntent$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void com_ss_android_newmedia_redbadge_RedbadgeHandler_com_ss_android_ugc_aweme_lancet_PushCrashFixLancet_onHandleIntent(RedbadgeHandler redbadgeHandler, Intent intent) {
        if (intent == null) {
            return;
        }
        redbadgeHandler.com_ss_android_newmedia_redbadge_RedbadgeHandler__onHandleIntent$___twin___(intent);
    }

    public static void com_ss_android_newmedia_redbadge_RedbadgeHandler_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(RedbadgeHandler redbadgeHandler, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        redbadgeHandler.com_ss_android_newmedia_redbadge_RedbadgeHandler__attachBaseContext$___twin___(context);
    }

    public int com_ss_android_newmedia_redbadge_RedbadgeHandler__onStartCommand$___twin___(final Intent intent, int i, int i2) {
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HAk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.onHandleIntent(intent);
                this.b.stopSelf();
            }
        });
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        if (((C0HBU) C0HKM.LIZ(C0HBU.class)).LJIIIIZZ()) {
            return 2;
        }
        return iOnStartCommand;
    }

    public static int com_ss_android_newmedia_redbadge_RedbadgeHandler_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(RedbadgeHandler redbadgeHandler, Intent intent, int i, int i2) {
        int iCom_ss_android_newmedia_redbadge_RedbadgeHandler__onStartCommand$___twin___ = redbadgeHandler.com_ss_android_newmedia_redbadge_RedbadgeHandler__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(redbadgeHandler.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(redbadgeHandler.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(redbadgeHandler.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_ss_android_newmedia_redbadge_RedbadgeHandler__onStartCommand$___twin___;
    }
}
