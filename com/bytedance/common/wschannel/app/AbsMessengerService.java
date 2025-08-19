package com.bytedance.common.wschannel.app;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.common.wschannel.WsChannelSdk;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public abstract class AbsMessengerService extends Service implements WeakHandler.IHandler {
    public WeakHandler mHandler;
    public Messenger mMessenger;

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_bytedance_common_wschannel_app_AbsMessengerService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_bytedance_common_wschannel_app_AbsMessengerService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_bytedance_common_wschannel_app_AbsMessengerService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return com_bytedance_common_wschannel_app_AbsMessengerService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    public void tryInitInPushProcess() {
        WsChannelSdk.init(getApplication(), null);
    }

    @Override // android.app.Service
    public void onCreate() {
        ThreadPlus.submitRunnable(new Runnable() { // from class: com.bytedance.common.wschannel.app.AbsMessengerService.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AbsMessengerService.this.tryInitInPushProcess();
            }
        });
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "AbsMessengerService_onCreate_mHandler");
        this.mHandler = weakHandler;
        this.mMessenger = new Messenger(this.mHandler);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.mMessenger.getBinder();
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        return super.onUnbind(intent);
    }

    public static void com_bytedance_common_wschannel_app_AbsMessengerService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(AbsMessengerService absMessengerService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        absMessengerService.com_bytedance_common_wschannel_app_AbsMessengerService__attachBaseContext$___twin___(context);
    }

    public static int com_bytedance_common_wschannel_app_AbsMessengerService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(AbsMessengerService absMessengerService, Intent intent, int i, int i2) {
        int iCom_bytedance_common_wschannel_app_AbsMessengerService__onStartCommand$___twin___ = absMessengerService.com_bytedance_common_wschannel_app_AbsMessengerService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(absMessengerService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(absMessengerService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(absMessengerService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_bytedance_common_wschannel_app_AbsMessengerService__onStartCommand$___twin___;
    }
}
