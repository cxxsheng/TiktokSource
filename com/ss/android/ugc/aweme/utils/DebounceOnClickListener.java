package com.ss.android.ugc.aweme.utils;

import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public abstract class DebounceOnClickListener implements View.OnClickListener {
    public final long delayInterval;
    public final Runnable enableAgainRunnable;
    public boolean enabled;

    public abstract void doClick(View view);

    public DebounceOnClickListener() {
        this(300L);
    }

    public DebounceOnClickListener(long j) {
        this.enabled = true;
        this.enableAgainRunnable = new Runnable() { // from class: X.15OH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.enabled = true;
            }
        };
        this.delayInterval = j;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (this.enabled) {
            this.enabled = false;
            TimonTransmit.android_view_View_postDelayed(view, this.enableAgainRunnable, this.delayInterval);
            doClick(view);
        }
    }
}
