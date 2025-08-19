package com.tt.miniapp.view;

import android.os.SystemClock;
import android.view.View;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;

/* loaded from: classes4.dex */
public class MultipleTimesClickListener implements View.OnClickListener {
    public final long intervalTime;
    public int mClickTimes;
    public long mLastClickTime;
    public final int totalClickTimes;

    public void onMultipleClick(View view) {
    }

    public MultipleTimesClickListener() {
        this(0, 0L);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.mLastClickTime > this.intervalTime && this.mClickTimes != 0) {
            this.mClickTimes = 1;
            this.mLastClickTime = jElapsedRealtime;
        } else {
            this.mLastClickTime = jElapsedRealtime;
            this.mClickTimes++;
        }
        if (this.mClickTimes >= this.totalClickTimes) {
            onMultipleClick(view);
            this.mClickTimes = 0;
        }
    }

    public MultipleTimesClickListener(int i, long j) {
        this.totalClickTimes = i;
        this.intervalTime = j;
    }
}
