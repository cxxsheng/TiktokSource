package com.hihonor.mcs.system.diagnosis.core.performance;

import com.hihonor.mcs.system.diagnosis.core.BasePayload;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes19.dex */
public class PerformancePayload extends BasePayload {
    public static final long serialVersionUID = 8704899546781516578L;
    public List<AppStartupSlowMetric> appStartupSlowMetrics = new ArrayList();
    public List<AppSkipFrameMetric> appSkipFrameMetrics = new ArrayList();
    public List<AnimationJankFrameMetric> animationJankFrameMetrics = new ArrayList();
    public List<FlingJankFrameMetric> flingJankFrameMetrics = new ArrayList();
    public List<ActivityStartTimeoutMetric> activityStartTimeoutMetrics = new ArrayList();

    public List<ActivityStartTimeoutMetric> getActivityStartTimeoutMetrics() {
        return this.activityStartTimeoutMetrics;
    }

    public List<AnimationJankFrameMetric> getAnimationJankFrameMetrics() {
        return this.animationJankFrameMetrics;
    }

    public List<AppSkipFrameMetric> getAppSkipFrameMetrics() {
        return this.appSkipFrameMetrics;
    }

    public List<AppStartupSlowMetric> getAppStartupSlowMetrics() {
        return this.appStartupSlowMetrics;
    }

    public List<FlingJankFrameMetric> getFlingJankFrameMetrics() {
        return this.flingJankFrameMetrics;
    }

    public void setActivityStartTimeoutMetrics(ArrayList<ActivityStartTimeoutMetric> arrayList) {
        this.activityStartTimeoutMetrics = arrayList;
    }

    public void setAnimationJankFrameMetrics(ArrayList<AnimationJankFrameMetric> arrayList) {
        this.animationJankFrameMetrics = arrayList;
    }

    public void setAppSkipFrameMetrics(ArrayList<AppSkipFrameMetric> arrayList) {
        this.appSkipFrameMetrics = arrayList;
    }

    public void setAppStartupSlowMetrics(ArrayList<AppStartupSlowMetric> arrayList) {
        this.appStartupSlowMetrics = arrayList;
    }

    public void setFlingJankFrameMetrics(ArrayList<FlingJankFrameMetric> arrayList) {
        this.flingJankFrameMetrics = arrayList;
    }
}
