package com.ss.android.ugc.aweme.live.multiprocess;

import X.AbstractBinderC460640Hv9;
import X.C442690HHk;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.live.LiveMultiProcessMiddleActivity;
import com.ss.android.ugc.aweme.live.multiprocess.LiveMultiProcessChildService;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class LiveMultiProcessChildService extends Service {
    public static final C442690HHk Companion = new Object() { // from class: X.0HHk
    };
    public static ParcelFileDescriptor parcelFileDescriptor;
    public final AbstractBinderC460640Hv9 stub = new AbstractBinderC460640Hv9() { // from class: X.0HHi
        @Override // X.InterfaceC460630Hv8
        public final void LJJJ() {
            ALogger.i("LiveMultiProcessChildService", "LiveMultiProcessChildService,kill self");
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LiveMultiProcessChildService$stub$1_killSelf");
            transmitHandler.post(new Runnable() { // from class: X.0HHj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LiveMultiProcessMiddleActivity liveMultiProcessMiddleActivity;
                    WeakReference<LiveMultiProcessMiddleActivity> weakReference = LiveMultiProcessMiddleActivity.h;
                    if (weakReference != null && (liveMultiProcessMiddleActivity = weakReference.get()) != null && !liveMultiProcessMiddleActivity.isDestroyed()) {
                        liveMultiProcessMiddleActivity.finish();
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
                }
            });
        }

        @Override // X.InterfaceC460630Hv8
        public final ParcelFileDescriptor LJJIFFI(int i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getPfd,type:");
            sb.append(i);
            ALogger.i("LiveMultiProcessChildService", StringBuilderCache.release(sb));
            if (i == 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("pfd:");
                C442690HHk c442690HHk = LiveMultiProcessChildService.Companion;
                c442690HHk.getClass();
                sb2.append(LiveMultiProcessChildService.parcelFileDescriptor);
                ALogger.i("LiveMultiProcessChildService", StringBuilderCache.release(sb2));
                c442690HHk.getClass();
                return LiveMultiProcessChildService.parcelFileDescriptor;
            }
            return null;
        }
    };

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_ss_android_ugc_aweme_live_multiprocess_LiveMultiProcessChildService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_ss_android_ugc_aweme_live_multiprocess_LiveMultiProcessChildService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    public int com_ss_android_ugc_aweme_live_multiprocess_LiveMultiProcessChildService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_ss_android_ugc_aweme_live_multiprocess_LiveMultiProcessChildService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public final AbstractBinderC460640Hv9 getStub() {
        return this.stub;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        ALogger.i("LiveMultiProcessChildService", "LiveMultiProcessChildService,onCreate");
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ALogger.i("LiveMultiProcessChildService", "LiveMultiProcessChildService,onDestroy");
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        ALogger.i("LiveMultiProcessChildService", "LiveMultiProcessChildService,onBind");
        return this.stub;
    }

    public static void com_ss_android_ugc_aweme_live_multiprocess_LiveMultiProcessChildService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(LiveMultiProcessChildService liveMultiProcessChildService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        liveMultiProcessChildService.com_ss_android_ugc_aweme_live_multiprocess_LiveMultiProcessChildService__attachBaseContext$___twin___(context);
    }

    public static int com_ss_android_ugc_aweme_live_multiprocess_LiveMultiProcessChildService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(LiveMultiProcessChildService liveMultiProcessChildService, Intent intent, int i, int i2) {
        int iCom_ss_android_ugc_aweme_live_multiprocess_LiveMultiProcessChildService__onStartCommand$___twin___ = liveMultiProcessChildService.com_ss_android_ugc_aweme_live_multiprocess_LiveMultiProcessChildService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(LiveMultiProcessChildService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LiveMultiProcessChildService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LiveMultiProcessChildService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_ss_android_ugc_aweme_live_multiprocess_LiveMultiProcessChildService__onStartCommand$___twin___;
    }
}
