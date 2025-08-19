package com.bytedance.common.wschannel.server;

import android.content.Context;
import android.content.Intent;
import android.os.Message;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.common.wschannel.MemTrimListener;
import com.bytedance.common.wschannel.WsChannelSdk;
import com.bytedance.common.wschannel.app.AbsMessengerService;
import com.bytedance.common.wschannel.app.IWsApp;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class WsChannelService extends AbsMessengerService {
    @Override // com.bytedance.common.wschannel.app.AbsMessengerService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_bytedance_common_wschannel_server_WsChannelService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_bytedance_common_wschannel_server_WsChannelService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // com.bytedance.common.wschannel.app.AbsMessengerService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_bytedance_common_wschannel_server_WsChannelService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // com.bytedance.common.wschannel.app.AbsMessengerService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.bytedance.common.wschannel.app.AbsMessengerService, android.app.Service
    public void onCreate() {
        Logger.debug();
        super.onCreate();
    }

    public static int getClientKey(IWsApp iWsApp) {
        if (iWsApp == null) {
            return Integer.MIN_VALUE;
        }
        return iWsApp.getChannelId();
    }

    @Override // com.bytedance.common.wschannel.app.AbsMessengerService, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        super.handleMsg(message);
        if (message == null) {
            return;
        }
        Logger.debug();
        PushChannelManager.inst(this).handleMsg(message);
    }

    public void handleIntent(Intent intent) {
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if ("com.bytedance.article.wschannel.appstate".equals(action)) {
            int intExtra = intent.getIntExtra("app_state", -1);
            Message message = new Message();
            message.what = 2;
            message.arg1 = intExtra;
            handleMsg(message);
            return;
        }
        if ("com.bytedance.article.wschannel.networkstate".equals(action)) {
            int intExtra2 = intent.getIntExtra("network_state", -1);
            Message message2 = new Message();
            message2.what = 3;
            message2.arg1 = intExtra2;
            handleMsg(message2);
            return;
        }
        if (!"com.bytedance.article.wschannel.mem_trim".equals(action)) {
            return;
        }
        int intExtra3 = intent.getIntExtra("mem_trim", -1);
        MemTrimListener memTrimListener = WsChannelSdk.getMemTrimListener();
        if (memTrimListener == null) {
            return;
        }
        memTrimListener.onTrimMemory(intExtra3);
    }

    public static void com_bytedance_common_wschannel_server_WsChannelService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(WsChannelService wsChannelService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        wsChannelService.com_bytedance_common_wschannel_server_WsChannelService__attachBaseContext$___twin___(context);
    }

    public static class Msg {
        public final int channelId;
        public final byte[] data;
        public final WsChannelMsg message;
        public final long ts;

        public Msg(int i, byte[] bArr, long j) {
            this.channelId = i;
            this.data = bArr;
            this.ts = j;
        }

        public Msg(int i, WsChannelMsg wsChannelMsg, long j) {
            this.channelId = i;
            this.message = wsChannelMsg;
            this.ts = j;
        }
    }

    public int com_bytedance_common_wschannel_server_WsChannelService__onStartCommand$___twin___(final Intent intent, int i, int i2) {
        Logger.debug();
        ThreadPlus.submitRunnable(new Runnable() { // from class: com.bytedance.common.wschannel.server.WsChannelService.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                WsChannelService.this.handleIntent(intent);
            }
        });
        return 2;
    }

    public static int com_bytedance_common_wschannel_server_WsChannelService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(WsChannelService wsChannelService, Intent intent, int i, int i2) {
        int iCom_bytedance_common_wschannel_server_WsChannelService__onStartCommand$___twin___ = wsChannelService.com_bytedance_common_wschannel_server_WsChannelService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(wsChannelService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(wsChannelService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(wsChannelService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_bytedance_common_wschannel_server_WsChannelService__onStartCommand$___twin___;
    }
}
