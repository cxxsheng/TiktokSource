package com.bytedance.android.shopping.store.hybrid.jsbcheck;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class CPUUsage {
    public Double avg;
    public final List<Double> detail = new ArrayList();
    public Double median;

    public final Double getAvg() {
        return this.avg;
    }

    public final List<Double> getDetail() {
        return this.detail;
    }

    public final Double getMedian() {
        return this.median;
    }

    public final void setAvg(Double d) {
        this.avg = d;
    }

    public final void setMedian(Double d) {
        this.median = d;
    }
}
