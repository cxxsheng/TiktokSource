package com.tt.miniapp.monitor.frame;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.view.FrameMetrics;
import android.view.Window;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.monitor.performance.until.FpsUtil;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class FrameMetricsHelper {
    public static boolean isMonitoring;
    public static long overTimeTotal;
    public static final FrameMetricsHelper INSTANCE = new FrameMetricsHelper();
    public static final Lazy handler$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(296));
    public static final HashMap<Activity, Window.OnFrameMetricsAvailableListener> frameMetricsMap = new HashMap<>();
    public static final ArrayList<Long> vsyncDiffList = new ArrayList<>();
    public static long startVsync = -1;
    public static long lastVsync = -1;
    public static long lastDuration = -1;

    private final Handler getHandler() {
        return (Handler) handler$delegate.getValue();
    }

    private final boolean isOpen() {
        if (Build.VERSION.SDK_INT >= 28) {
            return true;
        }
        return false;
    }

    public final void startMonitor() {
        if (!isOpen()) {
            return;
        }
        getHandler().post(new Runnable() { // from class: com.tt.miniapp.monitor.frame.FrameMetricsHelper.startMonitor.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FrameMetricsHelper.isMonitoring = true;
            }
        });
    }

    public final void stopMonitor() {
        if (!isOpen()) {
            return;
        }
        getHandler().post(new Runnable() { // from class: com.tt.miniapp.monitor.frame.FrameMetricsHelper.stopMonitor.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FrameMetricsHelper.isMonitoring = false;
            }
        });
    }

    public final void stop(Activity activity) {
        Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListenerRemove;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (isOpen() && (onFrameMetricsAvailableListenerRemove = frameMetricsMap.remove(activity)) != null) {
            activity.getWindow().removeOnFrameMetricsAvailableListener(onFrameMetricsAvailableListenerRemove);
        }
    }

    public final void start(Activity activity, final MiniAppContext appContext) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (!isOpen()) {
            return;
        }
        HashMap<Activity, Window.OnFrameMetricsAvailableListener> map = frameMetricsMap;
        if (map.containsKey(activity)) {
            return;
        }
        Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener = new Window.OnFrameMetricsAvailableListener() { // from class: com.tt.miniapp.monitor.frame.FrameMetricsHelper.start.1
            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
                if (!FrameMetricsHelper.isMonitoring) {
                    if (FrameMetricsHelper.overTimeTotal >= 0 && FrameMetricsHelper.startVsync > 0 && FrameMetricsHelper.lastVsync > FrameMetricsHelper.startVsync) {
                        final float f = FrameMetricsHelper.overTimeTotal / (FrameMetricsHelper.lastVsync - FrameMetricsHelper.startVsync);
                        final int iPredictedFps = FpsUtil.predictedFps(FrameMetricsHelper.vsyncDiffList);
                        Event.Builder builder = Event.builder("mp_frame_info_monitor", appContext, null, null);
                        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.monitor.frame.FrameMetricsHelper.start.1.1
                            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
                            public void lazyParams() {
                                kv("over_time_rate", Float.valueOf(f));
                                kv("predicted_fps", Integer.valueOf(iPredictedFps));
                            }
                        });
                        builder.flush();
                    }
                    FrameMetricsHelper.startVsync = -1L;
                    FrameMetricsHelper.overTimeTotal = 0L;
                    FrameMetricsHelper.lastVsync = -1L;
                    FrameMetricsHelper.lastDuration = -1L;
                    FrameMetricsHelper.vsyncDiffList.clear();
                    return;
                }
                if (FrameMetricsHelper.lastVsync >= 0 && FrameMetricsHelper.lastDuration >= 0) {
                    long metric = frameMetrics.getMetric(11);
                    long j = metric - FrameMetricsHelper.lastVsync;
                    FrameMetricsHelper.vsyncDiffList.add(Long.valueOf(j));
                    if (FrameMetricsHelper.lastDuration > j) {
                        FrameMetricsHelper.overTimeTotal += FrameMetricsHelper.lastDuration - j;
                    }
                    FrameMetricsHelper.lastVsync = metric;
                    FrameMetricsHelper.lastDuration = frameMetrics.getMetric(8);
                    return;
                }
                FrameMetricsHelper.lastDuration = frameMetrics.getMetric(8);
                FrameMetricsHelper.lastVsync = frameMetrics.getMetric(11);
                FrameMetricsHelper.startVsync = FrameMetricsHelper.lastVsync;
            }
        };
        activity.getWindow().addOnFrameMetricsAvailableListener(onFrameMetricsAvailableListener, INSTANCE.getHandler());
        map.put(activity, onFrameMetricsAvailableListener);
    }
}
