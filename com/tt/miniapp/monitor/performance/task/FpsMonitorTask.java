package com.tt.miniapp.monitor.performance.task;

import android.view.Choreographer;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.monitor.performance.PerfDataPacker;
import com.tt.miniapp.monitor.performance.PerfMonitor;
import com.tt.miniapp.monitor.performance.until.FpsUtil;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class FpsMonitorTask implements Choreographer.FrameCallback {
    public final int frameCountThreshold;
    public Choreographer mChoreographer;
    public BdpAppContext mContext;
    public int mFrameCounter;
    public PerfMonitor.InnerPerformanceListener mListener;
    public PerfDataPacker mPacker;
    public long mStartTimeNano = Long.MIN_VALUE;
    public final ArrayList<Long> mFrameIntervalList = new ArrayList<>();
    public long mTempFrameTimeNano = Long.MIN_VALUE;
    public boolean mMonitoring = false;
    public PerfMonitor.MonitorScene mCurrentMonitorScene = PerfMonitor.MonitorScene.DEFAULT;

    private void flushData() {
        PerfDataPacker perfDataPacker = this.mPacker;
        if (perfDataPacker != null) {
            perfDataPacker.flushFpsMonitor(this.mCurrentMonitorScene);
        }
    }

    public void stopMonitor() {
        if (this.mMonitoring) {
            this.mMonitoring = false;
            this.mChoreographer.removeFrameCallback(this);
            this.mStartTimeNano = Long.MIN_VALUE;
            flushData();
        }
    }

    public void setMonitorListener(PerfMonitor.InnerPerformanceListener innerPerformanceListener) {
        this.mListener = innerPerformanceListener;
    }

    public void startMonitor(PerfMonitor.MonitorScene monitorScene) {
        if (this.mMonitoring) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("FpsMonitorTask", "flush monitoring fps", "origin scene:", this.mCurrentMonitorScene.getValue(), "new scene:", monitorScene);
            }
            flushData();
        }
        if (!this.mMonitoring) {
            this.mChoreographer.postFrameCallback(this);
        }
        this.mCurrentMonitorScene = monitorScene;
        this.mStartTimeNano = Long.MIN_VALUE;
        this.mMonitoring = true;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) throws JSONException {
        if (!this.mMonitoring) {
            this.mStartTimeNano = Long.MIN_VALUE;
            return;
        }
        if (this.mStartTimeNano == Long.MIN_VALUE) {
            this.mStartTimeNano = j;
            this.mFrameCounter = 0;
        }
        int i = this.mFrameCounter;
        if (i >= this.frameCountThreshold) {
            buildFpsInfo(j);
            this.mStartTimeNano = Long.MIN_VALUE;
            this.mTempFrameTimeNano = Long.MIN_VALUE;
            this.mFrameIntervalList.clear();
        } else {
            this.mFrameCounter = i + 1;
            long j2 = this.mTempFrameTimeNano;
            if (j2 != Long.MIN_VALUE) {
                this.mFrameIntervalList.add(Long.valueOf(j - j2));
            }
            this.mTempFrameTimeNano = j;
        }
        this.mChoreographer.postFrameCallback(this);
    }

    private void buildFpsInfo(long j) throws JSONException {
        long j2 = this.mStartTimeNano;
        if (j2 >= 0 && j >= 0) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long millis = timeUnit.toMillis(j);
            long millis2 = timeUnit.toMillis(this.mStartTimeNano);
            if (millis <= millis2) {
                BdpLogger.e("FpsMonitorTask", "unexpected startTimeMillis:", Long.valueOf(millis2), "frameTimeMillis:", Long.valueOf(millis));
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("startTimeMillis", millis2);
                    jSONObject.put("frameTimeMillis", millis);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.mon.pe.ta.FpsMonitorTask", "buildFpsInfo", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("FpsMonitorTask", e);
                }
                reportFpsError(2, jSONObject);
                return;
            }
            PerformanceEntity.FpsInfo fpsInfo = new PerformanceEntity.FpsInfo();
            fpsInfo.intervalMillis = millis - millis2;
            fpsInfo.count = this.mFrameCounter;
            long jFps = fpsInfo.fps();
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("FpsMonitorTask", "fps:", Long.valueOf(jFps), "fpsInfo:", fpsInfo);
            }
            if (jFps > 0 && jFps < 130) {
                fpsInfo.predictedFps = FpsUtil.predictedFps(this.mFrameIntervalList);
                PerfMonitor.InnerPerformanceListener innerPerformanceListener = this.mListener;
                if (innerPerformanceListener != null) {
                    innerPerformanceListener.onPerfData(fpsInfo);
                    return;
                }
                return;
            }
            BdpLogger.e("FpsMonitorTask", "unexpected fps:", Long.valueOf(jFps), fpsInfo, "scene:", this.mCurrentMonitorScene.getValue());
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("startTimeMillis", millis2);
                jSONObject2.put("frameTimeMillis", millis);
                jSONObject2.put("fps", jFps);
                jSONObject2.put("interval", fpsInfo.intervalMillis);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.mon.pe.ta.FpsMonitorTask", "buildFpsInfo", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("FpsMonitorTask", e2);
            }
            reportFpsError(3, jSONObject2);
            return;
        }
        BdpLogger.e("FpsMonitorTask", "unexpected startTimeNano:", Long.valueOf(j2), "frameTimeNanos:", Long.valueOf(j));
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("startTimeNano", this.mStartTimeNano);
            jSONObject3.put("frameTimeNanos", j);
        } catch (JSONException e3) {
            CatcherTrace.reportThrowable(e3, "c.tt.m.mon.pe.ta.FpsMonitorTask", "buildFpsInfo", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("FpsMonitorTask", e3);
        }
        reportFpsError(1, jSONObject3);
    }

    private void reportFpsError(final int i, final JSONObject jSONObject) {
        BdpPool.execute(BdpTask.TaskType.CPU, new Runnable() { // from class: com.tt.miniapp.monitor.performance.task.FpsMonitorTask.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 != null) {
                    try {
                        jSONObject2.put(Scene.SCENE_SERVICE, FpsMonitorTask.this.mCurrentMonitorScene.getValue());
                        jSONObject.put("count", FpsMonitorTask.this.mFrameCounter);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.mon.pe.ta.FpsMonitorTask$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        BdpLogger.e("FpsMonitorTask", e);
                    }
                }
                AppBrandMonitor.statusRate(FpsMonitorTask.this.mContext, null, null, "mp_calculate_fps_error", i, jSONObject);
            }
        });
    }

    public FpsMonitorTask(BdpAppContext bdpAppContext, Choreographer choreographer, int i, PerfDataPacker perfDataPacker) {
        this.mContext = bdpAppContext;
        this.mChoreographer = choreographer;
        this.frameCountThreshold = i;
        this.mPacker = perfDataPacker;
    }
}
