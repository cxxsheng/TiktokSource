package com.relax.relaxframework;

/* loaded from: classes45.dex */
public enum FeatureList {
    PagePhaseListener(1),
    RendererDestroyElement(2);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    FeatureList(long j) {
        this.value = j;
    }
}
