package com.bytedance.common.wschannel.client;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.wschannel.SocketHandler;
import com.bytedance.common.wschannel.client.ClientMsgParser;
import com.bytedance.common.wschannel.model.ClientServiceTrace;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.common.wschannel.utils.TimeCompactUtil;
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
public abstract class AbsWsClientService extends Service implements WeakHandler.IHandler, ClientMsgParser.ParserListener {
    public final Handler mHandler;
    public Messenger mMessenger;
    public final ClientMsgParser parser;

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_bytedance_common_wschannel_client_AbsWsClientService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_bytedance_common_wschannel_client_AbsWsClientService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // com.bytedance.common.wschannel.client.ClientMsgParser.ParserListener
    public void onReceive(WsChannelMsg wsChannelMsg) {
    }

    @Override // com.bytedance.common.wschannel.client.ClientMsgParser.ParserListener
    public void onSendResult(String str, boolean z) {
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return com_bytedance_common_wschannel_client_AbsWsClientService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        Logger.debug();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.mMessenger = new Messenger(this.mHandler);
    }

    public AbsWsClientService() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "AbsWsClientService_<init>_mHandler");
        this.mHandler = weakHandler;
        this.parser = new ClientMsgParser(this);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.mMessenger.getBinder();
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        try {
            final long timeStampNanos = TimeCompactUtil.getTimeStampNanos();
            if (message != null && message.what == 10123) {
                final Intent intent = (Intent) message.getData().getParcelable("DATA_INTENT");
                Logger.debug();
                if (intent != null) {
                    SocketHandler.inst().postRunnable(new Runnable() { // from class: com.bytedance.common.wschannel.client.AbsWsClientService.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            AbsWsClientService.this.handleIntent(intent, timeStampNanos);
                        }
                    });
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.cli.AbsWsClientService", "hms", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void handleIntent(Intent intent, long j) {
        if (intent == null) {
            return;
        }
        this.parser.parse(intent, new ClientServiceTrace(j));
    }

    public static void com_bytedance_common_wschannel_client_AbsWsClientService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(AbsWsClientService absWsClientService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        absWsClientService.com_bytedance_common_wschannel_client_AbsWsClientService__attachBaseContext$___twin___(context);
    }

    public int com_bytedance_common_wschannel_client_AbsWsClientService__onStartCommand$___twin___(final Intent intent, int i, int i2) {
        String string;
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStartCommand intent = ");
            if (intent != null) {
                string = intent.toString();
            } else {
                string = "null";
            }
            sb.append(string);
            Logger.d("AbsWsClientService", StringBuilderCache.release(sb));
        }
        final long timeStampNanos = TimeCompactUtil.getTimeStampNanos();
        SocketHandler.inst().postRunnable(new Runnable() { // from class: com.bytedance.common.wschannel.client.AbsWsClientService.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AbsWsClientService.this.handleIntent(intent, timeStampNanos);
            }
        });
        return 2;
    }

    public static int com_bytedance_common_wschannel_client_AbsWsClientService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(AbsWsClientService absWsClientService, Intent intent, int i, int i2) {
        int iCom_bytedance_common_wschannel_client_AbsWsClientService__onStartCommand$___twin___ = absWsClientService.com_bytedance_common_wschannel_client_AbsWsClientService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(absWsClientService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(absWsClientService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(absWsClientService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_bytedance_common_wschannel_client_AbsWsClientService__onStartCommand$___twin___;
    }
}
