package com.facebook.common.memory;

/* loaded from: classes32.dex */
public enum MemoryTrimType {
    OnCloseToDalvikHeapLimit(0.5d),
    OnSystemMemoryCriticallyLowWhileAppInForeground(1.0d),
    OnSystemLowMemoryWhileAppInForeground(0.5d),
    OnSystemLowMemoryWhileAppInBackground(1.0d),
    OnAppBackgrounded(1.0d);

    public double mSuggestedTrimRatio;

    public double getSuggestedTrimRatio() {
        return this.mSuggestedTrimRatio;
    }

    MemoryTrimType(double d) {
        this.mSuggestedTrimRatio = d;
    }
}
