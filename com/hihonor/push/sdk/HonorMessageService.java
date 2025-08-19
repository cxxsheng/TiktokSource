package com.hihonor.push.sdk;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public abstract class HonorMessageService extends Service {
    public static final /* synthetic */ int c = 0;
    public final a a;
    public final Messenger b;

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_hihonor_push_sdk_HonorMessageService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_hihonor_push_sdk_HonorMessageService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public void onMessageReceived(HonorPushDataMsg honorPushDataMsg) {
    }

    public void onNewToken(String str) {
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return com_hihonor_push_sdk_HonorMessageService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public HonorMessageService() {
        a aVar = new a(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(aVar, "HonorMessageService_<init>_a");
        this.a = aVar;
        this.b = new Messenger(aVar);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.b.getBinder();
    }

    public static class a extends TransmitHandler {
        public final WeakReference<HonorMessageService> a;

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_hihonor_push_sdk_HonorMessageService$a_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public void com_hihonor_push_sdk_HonorMessageService$a_fork_by_async_handleMessage(Message message) {
            Bundle data;
            HonorMessageService honorMessageService = this.a.get();
            if (honorMessageService != null && (data = message.getData()) != null) {
                Intent intent = new Intent();
                intent.putExtras(data);
                honorMessageService.a(intent);
            }
        }

        public a(Looper looper, HonorMessageService honorMessageService) {
            super(looper);
            this.a = new WeakReference<>(honorMessageService);
        }
    }

    public final void a(Intent intent) {
        try {
            if (TextUtils.equals(intent.getStringExtra("event_type"), "down_msg_receive_token")) {
                String stringExtra = intent.getStringExtra("push_token");
                Context contextA = l.e.a();
                d dVar = d.b;
                if (!TextUtils.equals(stringExtra, dVar.b(contextA))) {
                    dVar.a(contextA, stringExtra);
                }
                onNewToken(stringExtra);
                return;
            }
            a1 a1VarA = b.a(new q0(intent));
            com.hihonor.push.sdk.a aVar = new com.hihonor.push.sdk.a(this);
            a1VarA.getClass();
            a1VarA.a(new t0(o0.c.a, aVar));
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatch message error. ");
            sb.append(e.getMessage());
            StringBuilderCache.release(sb);
        }
    }

    public static void com_hihonor_push_sdk_HonorMessageService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(HonorMessageService honorMessageService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        honorMessageService.com_hihonor_push_sdk_HonorMessageService__attachBaseContext$___twin___(context);
    }

    public final int com_hihonor_push_sdk_HonorMessageService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        a(intent);
        return 2;
    }

    public static int com_hihonor_push_sdk_HonorMessageService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(HonorMessageService honorMessageService, Intent intent, int i, int i2) {
        int iCom_hihonor_push_sdk_HonorMessageService__onStartCommand$___twin___ = honorMessageService.com_hihonor_push_sdk_HonorMessageService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(honorMessageService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(honorMessageService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(honorMessageService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_hihonor_push_sdk_HonorMessageService__onStartCommand$___twin___;
    }
}
