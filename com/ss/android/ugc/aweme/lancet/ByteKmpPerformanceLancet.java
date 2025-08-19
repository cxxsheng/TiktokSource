package com.ss.android.ugc.aweme.lancet;

import me.ele.lancet.base.Origin;

/* loaded from: classes16.dex */
public class ByteKmpPerformanceLancet {
    public static ByteKmpPerformanceTask enableFetchMeasureData;
    public static ByteKmpPerformanceTask enableRecomposeCost;

    public boolean recompose() {
        long jNanoTime = System.nanoTime();
        boolean zBooleanValue = ((Boolean) Origin.call()).booleanValue();
        ByteKmpPerformanceTask byteKmpPerformanceTask = enableRecomposeCost;
        if (byteKmpPerformanceTask != null && !byteKmpPerformanceTask.hasReport) {
            enableRecomposeCost.onEventListener.onEvent(System.nanoTime() - jNanoTime);
            enableRecomposeCost.hasReport = true;
        }
        return zBooleanValue;
    }

    public void onMeasure(int i, int i2) {
        long jNanoTime = System.nanoTime();
        Origin.callVoid();
        ByteKmpPerformanceTask byteKmpPerformanceTask = enableFetchMeasureData;
        if (byteKmpPerformanceTask != null && !byteKmpPerformanceTask.hasReport) {
            enableFetchMeasureData.onEventListener.onEvent(System.nanoTime() - jNanoTime);
            enableFetchMeasureData.hasReport = true;
        }
    }
}
