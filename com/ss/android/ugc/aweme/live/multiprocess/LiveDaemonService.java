package com.ss.android.ugc.aweme.live.multiprocess;

import X.AbstractBinderC2267111Dhi;
import X.BinderC941100aUL;
import X.C912940Zkv;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Process;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveDaemonService extends Service {
    public IBinder a;
    public final BinderC941100aUL b = new AbstractBinderC2267111Dhi() { // from class: X.0aUL
        @Override // X.InterfaceC941110aUM
        public final int LLFFF(InterfaceC941110aUM liveConnectBinder) {
            Intrinsics.checkNotNullParameter(liveConnectBinder, "liveConnectBinder");
            this.b.a = liveConnectBinder.asBinder();
            return Process.myPid();
        }
    };

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.b;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        Boolean boolValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on onUnbind,is main process alive: ");
        IBinder iBinder = this.a;
        if (iBinder != null) {
            boolValueOf = Boolean.valueOf(iBinder.pingBinder());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        C912940Zkv.LIZ.getClass();
        ILiveService iLiveServiceLIZIZ = C912940Zkv.LIZIZ();
        if (iLiveServiceLIZIZ != null) {
            iLiveServiceLIZIZ.sendLog("livesdk_monitor_crash_occur", new LinkedHashMap(), new Object[0]);
        }
        return super.onUnbind(intent);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(LiveDaemonService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LiveDaemonService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LiveDaemonService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return 2;
    }
}
