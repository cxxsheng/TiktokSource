package com.lynx.tasm.fluency;

import android.os.SystemClock;
import android.view.Choreographer;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.utils.DeviceUtils;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes46.dex */
public class LynxFpsTracer {
    public final WeakReference<LynxContext> mContext;
    public int mCounter;
    public volatile boolean mFPSState;
    public Choreographer.FrameCallback mFrameCallback;
    public IFluencyCallback mIFluencyCallback;
    public long mMonitorDur;
    public long mStartTime;
    public long mStartTimeNanos = -1;
    public long mLastFrameNanos = -1;
    public int mMaxRefreshRate = -1;
    public LinkedList<Long> mFrameCostList = new LinkedList<>();

    public interface IFluencyCallback {
        void report(LynxFpsRawMetrics lynxFpsRawMetrics);
    }

    public static class LynxFpsRawMetrics {
        public int drop1;
        public long drop1Duration;
        public int drop25;
        public long drop25Duration;
        public int drop3;
        public long drop3Duration;
        public int drop7;
        public long drop7Duration;
        public long duration;
        public int fps;
        public int frames;
        public int maximumFrames;
    }

    public void start() {
        if (this.mFPSState) {
            return;
        }
        startInternal();
        this.mFPSState = true;
    }

    public void stop() {
        if (!this.mFPSState) {
            return;
        }
        endInternal();
        this.mFPSState = false;
    }

    private void endInternal() {
        this.mMonitorDur = SystemClock.elapsedRealtime() - this.mStartTime;
        if (this.mFrameCallback != null) {
            Choreographer.getInstance().removeFrameCallback(this.mFrameCallback);
        }
        doReport();
    }

    public int getRefreshRate() {
        LynxContext lynxContext = this.mContext.get();
        if (lynxContext != null) {
            return getRoundedRate(DeviceUtils.getRefreshRate(lynxContext));
        }
        return 60;
    }

    private void startInternal() {
        this.mFrameCostList.clear();
        this.mStartTimeNanos = -1L;
        this.mLastFrameNanos = -1L;
        this.mCounter = 0;
        this.mFrameCallback = new Choreographer.FrameCallback() { // from class: com.lynx.tasm.fluency.LynxFpsTracer.1
            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                LynxFpsTracer lynxFpsTracer = LynxFpsTracer.this;
                if (lynxFpsTracer.mStartTimeNanos == -1) {
                    lynxFpsTracer.mStartTimeNanos = j;
                }
                lynxFpsTracer.mCounter++;
                if (lynxFpsTracer.mFPSState) {
                    Choreographer.getInstance().postFrameCallback(this);
                }
                LynxFpsTracer lynxFpsTracer2 = LynxFpsTracer.this;
                lynxFpsTracer2.doDropCompute(lynxFpsTracer2.mLastFrameNanos, j);
                LynxFpsTracer.this.mLastFrameNanos = j;
            }
        };
        try {
            this.mStartTime = SystemClock.elapsedRealtime();
            Choreographer.getInstance().postFrameCallback(this.mFrameCallback);
        } catch (Exception unused) {
            this.mFPSState = false;
            this.mStartTimeNanos = -1L;
            this.mLastFrameNanos = -1L;
            this.mCounter = 0;
            this.mFrameCallback = null;
            this.mStartTime = -1L;
        }
    }

    private void doReport() {
        int i;
        IFluencyCallback iFluencyCallback;
        LynxFpsRawMetrics lynxFpsRawMetrics = new LynxFpsRawMetrics();
        lynxFpsRawMetrics.duration = this.mMonitorDur;
        if (this.mLastFrameNanos - this.mStartTimeNanos > 0 && (i = this.mCounter) > 1) {
            lynxFpsRawMetrics.fps = (int) ((((i - 1) * 1000000.0d) * 1000.0d) / r5);
            lynxFpsRawMetrics.maximumFrames = this.mMaxRefreshRate;
            this.mMaxRefreshRate = -1;
            if (this.mFrameCostList.isEmpty()) {
                return;
            }
            LinkedList<Long> linkedList = this.mFrameCostList;
            this.mFrameCostList = new LinkedList<>();
            if (!linkedList.isEmpty()) {
                int i2 = lynxFpsRawMetrics.maximumFrames - 1;
                Iterator<Long> it = linkedList.iterator();
                while (it.hasNext()) {
                    Long next = it.next();
                    int iMax = Math.max(Math.min(getDroppedCount(next, 16.666666666666668d), i2), 0);
                    long jLongValue = (next.longValue() / 100) - ((long) 16.666666666666668d);
                    lynxFpsRawMetrics.frames++;
                    if (iMax >= 1) {
                        lynxFpsRawMetrics.drop1++;
                        lynxFpsRawMetrics.drop1Duration += jLongValue;
                        if (iMax >= 3) {
                            lynxFpsRawMetrics.drop3++;
                            lynxFpsRawMetrics.drop3Duration += jLongValue;
                            if (iMax >= 7) {
                                lynxFpsRawMetrics.drop7++;
                                lynxFpsRawMetrics.drop7Duration += jLongValue;
                                if (iMax >= 25) {
                                    lynxFpsRawMetrics.drop25++;
                                    lynxFpsRawMetrics.drop25Duration += jLongValue;
                                }
                            }
                        }
                    }
                }
            }
            LynxContext lynxContext = this.mContext.get();
            if (lynxContext != null && lynxContext.enableEventReporter() && (iFluencyCallback = this.mIFluencyCallback) != null) {
                iFluencyCallback.report(lynxFpsRawMetrics);
            }
        }
    }

    public void setFluencyCallback(IFluencyCallback iFluencyCallback) {
        this.mIFluencyCallback = iFluencyCallback;
    }

    public LynxFpsTracer(LynxContext lynxContext) {
        this.mContext = new WeakReference<>(lynxContext);
    }

    private int getRoundedRate(float f) {
        if (Math.abs(f - 60.0f) < 5.1f) {
            return 60;
        }
        if (Math.abs(f - 90.0f) < 5.1f) {
            return 90;
        }
        if (Math.abs(f - 120.0f) < 5.1f) {
            return 120;
        }
        return (int) f;
    }

    private int getDroppedCount(Long l, double d) {
        return (int) (((l.longValue() + (r4 - 1)) / ((int) (d * 100.0d))) - 1);
    }

    public void doDropCompute(long j, long j2) {
        if (this.mLastFrameNanos <= 0) {
            return;
        }
        double d = (j2 - j) / 1000000.0d;
        if (((long) d) <= 0) {
            return;
        }
        if (this.mMaxRefreshRate == -1) {
            this.mMaxRefreshRate = getRefreshRate();
        }
        if (this.mFrameCostList.size() > 20000) {
            this.mFrameCostList.poll();
        }
        this.mFrameCostList.add(Long.valueOf((long) (d * 100.0d)));
    }
}
