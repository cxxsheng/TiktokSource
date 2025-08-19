package com.ss.android.ugc.aweme.lancet;

/* loaded from: classes54.dex */
public class ByteKmpPerformanceTask {
    public boolean hasReport;
    public OnEventListener onEventListener;

    public interface OnEventListener {
        void onEvent(long j);
    }

    public ByteKmpPerformanceTask(boolean z, OnEventListener onEventListener) {
        this.hasReport = z;
        this.onEventListener = onEventListener;
    }
}
