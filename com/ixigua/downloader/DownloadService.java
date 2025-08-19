package com.ixigua.downloader;

import X.C19849412ef;
import X.C19849712ei;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* loaded from: classes35.dex */
public final class DownloadService extends Service {
    public C19849412ef a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        C19849712ei.LIZLLL().LIZJ(this);
        C19849412ef c19849412ef = C19849712ei.LIZLLL().LJFF;
        this.a = c19849412ef;
        if (c19849412ef != null) {
            new WeakReference(this);
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        Logger.debug();
        C19849412ef c19849412ef = this.a;
        if (c19849412ef != null) {
            c19849412ef.LIZIZ = false;
        }
        this.a = null;
        super.onDestroy();
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, final int i, final int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        Logger.debug();
        C19849412ef c19849412ef = this.a;
        if (c19849412ef != null) {
            c19849412ef.LIZIZ = true;
        }
        new ThreadPlus(new Runnable(intent, i, i2) { // from class: X.12ec
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19849412ef c19849412ef2 = this.a.a;
                if (c19849412ef2 != null) {
                    c19849412ef2.LIZIZ = true;
                    c19849412ef2.LIZ();
                }
            }
        }, "downloader", false).start();
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(DownloadService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(DownloadService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DownloadService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return 3;
    }
}
