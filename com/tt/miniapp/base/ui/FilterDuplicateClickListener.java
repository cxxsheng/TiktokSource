package com.tt.miniapp.base.ui;

import android.os.SystemClock;
import android.view.View;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class FilterDuplicateClickListener implements View.OnClickListener {
    public long lastClickTimestamp = -1;

    public abstract void handleClick(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        ViewEventTracker.onViewClick(v);
        Intrinsics.checkNotNullParameter(v, "v");
        if (SystemClock.elapsedRealtime() - this.lastClickTimestamp < 500) {
            return;
        }
        this.lastClickTimestamp = SystemClock.elapsedRealtime();
        handleClick(v);
    }
}
