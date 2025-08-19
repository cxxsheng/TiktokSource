package com.xiaomi.mipush.sdk;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Message;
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
public abstract class BaseService extends Service {
    public a a;

    /* renamed from: a */
    public abstract boolean mo1146a();

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_xiaomi_mipush_sdk_BaseService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_xiaomi_mipush_sdk_BaseService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return com_xiaomi_mipush_sdk_BaseService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public static class a extends TransmitHandler {
        public WeakReference<BaseService> a;

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_xiaomi_mipush_sdk_BaseService$a_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public void a() {
            if (QmiHandler.hasMessages2(this, 1001)) {
                QmiHandler.removeMessages2(this, 1001);
            }
            sendEmptyMessageDelayed(1001, 1000L);
        }

        public a(WeakReference<BaseService> weakReference) {
            this.a = weakReference;
        }

        public void com_xiaomi_mipush_sdk_BaseService$a_fork_by_async_handleMessage(Message message) {
            WeakReference<BaseService> weakReference;
            BaseService baseService;
            if (message.what == 1001 && (weakReference = this.a) != null && (baseService = weakReference.get()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TimeoutHandler ");
                sb.append(baseService.toString());
                sb.append(" kill self");
                com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
                if (!baseService.mo1146a()) {
                    baseService.stopSelf();
                } else {
                    com.xiaomi.channel.commonutils.logger.b.c("TimeoutHandler has job");
                    sendEmptyMessageDelayed(1001, 1000L);
                }
            }
        }
    }

    public static void com_xiaomi_mipush_sdk_BaseService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(BaseService baseService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        baseService.com_xiaomi_mipush_sdk_BaseService__attachBaseContext$___twin___(context);
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i) {
        super.onStart(intent, i);
        if (this.a == null) {
            a aVar = new a(new WeakReference(this));
            QmiHandler.setName2(aVar, "BaseService_onStart_a");
            this.a = aVar;
        }
        this.a.a();
    }

    public int com_xiaomi_mipush_sdk_BaseService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        if (!com.xiaomi.push.j.m1703a((Context) this)) {
            return 2;
        }
        return iOnStartCommand;
    }

    public static int com_xiaomi_mipush_sdk_BaseService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(BaseService baseService, Intent intent, int i, int i2) {
        int iCom_xiaomi_mipush_sdk_BaseService__onStartCommand$___twin___ = baseService.com_xiaomi_mipush_sdk_BaseService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(baseService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(baseService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(baseService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_xiaomi_mipush_sdk_BaseService__onStartCommand$___twin___;
    }
}
