package com.ss.android.monitor;

import X.C1259950imc;
import X.C997103oM;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.socialbase.downloader.depend.IDownloadDBListener;
import com.ss.android.socialbase.downloader.downloader.IDownloadMemoryInfoListener;
import com.ss.android.socialbase.downloader.model.DownloadDBInitInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.DownloadMonitReport;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class DownloadMonitor implements IDownloadMemoryInfoListener, IDownloadDBListener {
    public static final Lazy<Thread> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(316));
    public volatile boolean LIZ;
    public final AtomicInteger LIZIZ;

    public DownloadMonitor() {
        C997103oM.LIZ.LIZIZ("download_load_status", -1);
        this.LIZIZ = new AtomicInteger();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.IDownloadMemoryInfoListener
    public final void onVisitMemoryInfo() {
        if (!this.LIZ) {
            if ((Lego.INSTANCE.isBootFinish() && !Intrinsics.areEqual(ThreadMethodProxy.currentThread(), LIZJ.getValue())) || this.LIZIZ.incrementAndGet() > 1) {
                return;
            }
            Lazy lazy = DownloadMonitReport.LIZ;
            if (!((Boolean) DownloadMonitReport.LIZ.getValue()).booleanValue()) {
                return;
            }
            final Throwable th = new Throwable();
            Task.callInBackground(new Callable() { // from class: X.01V3
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    EnsureManager.ensureNotReachHere(th, "reportIllegalCallDownload");
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadDBListener
    public final void onInitFinish(DownloadDBInitInfo downloadDBInitInfo) throws JSONException {
        this.LIZ = true;
        if (downloadDBInitInfo == null) {
            return;
        }
        C1259950imc c1259950imc = C997103oM.LIZ;
        c1259950imc.LIZIZ("download_load_status", 1);
        c1259950imc.LIZIZ("download_load_time", Long.valueOf(downloadDBInitInfo.initDuration));
        c1259950imc.LIZIZ("download_load_count", Integer.valueOf(downloadDBInitInfo.diskCacheCount));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("init_duration", downloadDBInitInfo.initDuration);
            jSONObject.put("disk_cache_count", downloadDBInitInfo.diskCacheCount);
            jSONObject.put("disk_cache_size", downloadDBInitInfo.diskCacheSize);
            jSONObject.put("memory_cache_count", downloadDBInitInfo.memoryCacheCount);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.mon.dow55", "oinfin1", "java/lang/Exception", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("download_db_init_info", jSONObject, "com.ss.android.monitor.DownloadMonitor", "com.ss.android.monitor.DownloadMonitor", "onInitFinish", "(Lcom/ss/android/socialbase/downloader/model/DownloadDBInitInfo;)V", "0");
    }
}
