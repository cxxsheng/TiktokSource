package com.tt.miniapp.monitor.thread;

import android.app.Application;
import android.os.Looper;
import android.os.SystemClock;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.monitor.thread.LooperMonitor;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import com.tt.miniapphost.util.JsonBuilder;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LooperMonitorHolder implements LooperMonitor.MonitorListener {
    public final BdpAppContext appContext;
    public Boolean cacheAllowAppContext;
    public final String cacheName;
    public final long createTimeMs;
    public boolean isReleased;
    public ILifecycleObserver lifecycleObserver;
    public final Looper looper;
    public final LooperMonitor monitor;
    public final String name;
    public final DurationStatistics statistics;

    public final boolean isReleased() {
        return this.isReleased;
    }

    public final void release() {
        BdpAppContext bdpAppContext;
        this.isReleased = true;
        ILifecycleObserver iLifecycleObserver = this.lifecycleObserver;
        if (iLifecycleObserver != null && (bdpAppContext = this.appContext) != null) {
            bdpAppContext.removeLifeObserver(iLifecycleObserver);
        }
        this.monitor.stopMonitor();
        ThreadMonitor.removeLooper(this.appContext, this.name);
    }

    public final boolean allowAppContext() {
        BdpAppContext bdpAppContext = this.appContext;
        if (bdpAppContext == null) {
            return true;
        }
        if (bdpAppContext.getAppInfo().getAppId() == null) {
            return false;
        }
        Boolean bool = this.cacheAllowAppContext;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zAllowAppContext = ThreadMonitor.allowAppContext(this.appContext);
        this.cacheAllowAppContext = Boolean.valueOf(zAllowAppContext);
        return zAllowAppContext;
    }

    @Override // com.tt.miniapp.monitor.thread.LooperMonitor.MonitorListener
    public void taskFinish(long j) {
        this.statistics.updateOnce(-1L, j);
    }

    @Override // com.tt.miniapp.monitor.thread.LooperMonitor.MonitorListener
    public void warning(long j, StackTraceElement[] stacks) throws JSONException {
        String appId;
        Long startUpTimeMs;
        IAppInfo appInfo;
        Intrinsics.checkNotNullParameter(stacks, "stacks");
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : stacks) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("\nat ");
            sb2.append(stackTraceElement);
            sb.append(StringBuilderCache.release(sb2));
        }
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("processors", Integer.valueOf(ThreadMonitor.processors));
        jsonBuilder.put("process_name", ProcessUtil.getCurProcessName(hostApplication));
        jsonBuilder.put("task_type", this.name);
        jsonBuilder.put("setting_version", Integer.valueOf(ThreadMonitor.getSettingConfig().version));
        jsonBuilder.put("stacks", sb.toString());
        BdpAppContext bdpAppContext = this.appContext;
        if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null) {
            appId = appInfo.getAppId();
        } else {
            appId = null;
        }
        jsonBuilder.put("mini_app_id", appId);
        JSONObject jSONObjectBuild = jsonBuilder.build();
        JsonBuilder jsonBuilder2 = new JsonBuilder();
        jsonBuilder2.put("looper_execute_threshold_ms", Long.valueOf(j));
        jsonBuilder2.put("process_startup_dur_ms", Long.valueOf(jElapsedRealtime - ThreadMonitor.processStartUpTimeMs));
        BdpAppContext bdpAppContext2 = this.appContext;
        if (bdpAppContext2 != null && (startUpTimeMs = bdpAppContext2.getStartUpTimeMs()) != null) {
            jsonBuilder2.put("miniapp_startup_dur_ms", Long.valueOf(jElapsedRealtime - startUpTimeMs.longValue()));
        }
        AppBrandMonitor.event(this.appContext, null, null, "thread_looper_execute_warning", jSONObjectBuild, jsonBuilder2.build(), null);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("looper execute warning name:");
        sb3.append(this.name);
        sb3.append(" thresholdMs:");
        sb3.append(j);
        sb3.append(" stack:");
        sb3.append((Object) sb);
        BdpLogger.i("ThreadMonitor", StringBuilderCache.release(sb3));
    }

    public LooperMonitorHolder(BdpAppContext bdpAppContext, String name, Looper looper) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.appContext = bdpAppContext;
        this.name = name;
        this.looper = looper;
        this.cacheName = ThreadMonitor.cacheHolderName(bdpAppContext, name);
        this.monitor = new LooperMonitor(looper);
        this.statistics = new DurationStatistics();
        this.createTimeMs = SystemClock.elapsedRealtime();
        if (bdpAppContext != null) {
            ILifecycleObserver iLifecycleObserver = new ILifecycleObserver() { // from class: com.tt.miniapp.monitor.thread.LooperMonitorHolder.1
                @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
                public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        LooperMonitorHolder.this.release();
                    }
                }
            };
            this.lifecycleObserver = iLifecycleObserver;
            bdpAppContext.addLifeObserver(iLifecycleObserver);
        }
    }
}
