package com.xiaomi.push.service;

import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.push.dy;

/* loaded from: classes3.dex */
public class XMJobService extends Service {
    public static Service a;

    /* renamed from: a, reason: collision with other field name */
    public IBinder f967a;

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_xiaomi_push_service_XMJobService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_xiaomi_push_service_XMJobService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_xiaomi_push_service_XMJobService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        a = null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f967a = new a(this).a;
        a = this;
    }

    public static class a extends JobService {
        public Binder a = (Binder) com.xiaomi.push.av.a((Object) this, "onBind", new Intent());

        /* renamed from: a, reason: collision with other field name */
        public Handler f968a;

        @Override // android.app.Service, android.content.ContextWrapper
        public void attachBaseContext(Context context) {
            com_xiaomi_push_service_XMJobService$a_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
        }

        public void com_xiaomi_push_service_XMJobService$a__attachBaseContext$___twin___(Context context) {
            super.attachBaseContext(context);
        }

        public int com_xiaomi_push_service_XMJobService$a__onStartCommand$___twin___(Intent intent, int i, int i2) {
            return super.onStartCommand(intent, i, i2);
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int i, int i2) {
            return com_xiaomi_push_service_XMJobService$a_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
        }

        /* renamed from: com.xiaomi.push.service.XMJobService$a$a, reason: collision with other inner class name */
        public static class HandlerC0481a extends TransmitHandler {
            public JobService a;

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_xiaomi_push_service_XMJobService$a$a_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public HandlerC0481a(JobService jobService) {
                super(jobService.getMainLooper());
                this.a = jobService;
            }

            public void com_xiaomi_push_service_XMJobService$a$a_fork_by_async_handleMessage(Message message) {
                if (message.what == 1) {
                    JobParameters jobParameters = (JobParameters) message.obj;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Job finished ");
                    sb.append(jobParameters.getJobId());
                    com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                    this.a.jobFinished(jobParameters, false);
                    if (jobParameters.getJobId() == 1) {
                        dy.a(false);
                    }
                }
            }
        }

        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters jobParameters) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Job stop ");
            sb.append(jobParameters.getJobId());
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            return false;
        }

        public a(Service service) {
            com.xiaomi.push.av.a((Object) this, "attachBaseContext", service);
        }

        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters jobParameters) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Job started ");
            sb.append(jobParameters.getJobId());
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            Intent intent = new Intent(this, (Class<?>) XMPushService.class);
            intent.setAction("com.xiaomi.push.timer");
            intent.setPackage(getPackageName());
            startService(intent);
            if (this.f968a == null) {
                HandlerC0481a handlerC0481a = new HandlerC0481a(this);
                QmiHandler.setName2(handlerC0481a, "XMJobService$a_onStartJob_a");
                this.f968a = handlerC0481a;
            }
            Handler handler = this.f968a;
            handler.sendMessage(Message.obtain(handler, 1, jobParameters));
            return true;
        }

        public static void com_xiaomi_push_service_XMJobService$a_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(a aVar, Context context) {
            if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
                PlayerJatoHelper.onStartService();
            }
            aVar.com_xiaomi_push_service_XMJobService$a__attachBaseContext$___twin___(context);
        }

        public static int com_xiaomi_push_service_XMJobService$a_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(a aVar, Intent intent, int i, int i2) {
            int iCom_xiaomi_push_service_XMJobService$a__onStartCommand$___twin___ = aVar.com_xiaomi_push_service_XMJobService$a__onStartCommand$___twin___(intent, i, i2);
            if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(aVar.getClass().getName())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(aVar.getClass().getName());
                sb.append("： hook onStartCommand, return START_NOT_STICKY");
                ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
                return 2;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(aVar.getClass().getName());
            sb2.append("： didn't hook onStartCommand");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
            return iCom_xiaomi_push_service_XMJobService$a__onStartCommand$___twin___;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        IBinder iBinder = this.f967a;
        if (iBinder != null) {
            return iBinder;
        }
        return new Binder();
    }

    public static void com_xiaomi_push_service_XMJobService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(XMJobService xMJobService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        xMJobService.com_xiaomi_push_service_XMJobService__attachBaseContext$___twin___(context);
    }

    public int com_xiaomi_push_service_XMJobService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        if (!com.xiaomi.push.j.m1703a((Context) this)) {
            return 2;
        }
        return iOnStartCommand;
    }

    public static int com_xiaomi_push_service_XMJobService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(XMJobService xMJobService, Intent intent, int i, int i2) {
        int iCom_xiaomi_push_service_XMJobService__onStartCommand$___twin___ = xMJobService.com_xiaomi_push_service_XMJobService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(xMJobService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(xMJobService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(xMJobService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_xiaomi_push_service_XMJobService__onStartCommand$___twin___;
    }
}
