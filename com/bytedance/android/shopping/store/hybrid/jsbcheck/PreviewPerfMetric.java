package com.bytedance.android.shopping.store.hybrid.jsbcheck;

/* loaded from: classes7.dex */
public final class PreviewPerfMetric {
    public final CPUUsage cpuUsage = new CPUUsage();
    public final FPS fps = new FPS();
    public final JSB jsb = new JSB();
    public Integer perfDuration;

    public final CPUUsage getCpuUsage() {
        return this.cpuUsage;
    }

    public final FPS getFps() {
        return this.fps;
    }

    public final JSB getJsb() {
        return this.jsb;
    }

    public final Integer getPerfDuration() {
        return this.perfDuration;
    }

    public final void setPerfDuration(Integer num) {
        this.perfDuration = num;
    }
}
