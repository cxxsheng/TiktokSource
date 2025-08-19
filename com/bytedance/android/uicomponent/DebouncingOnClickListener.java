package com.bytedance.android.uicomponent;

import Y.ARunnableS145S0000000_3;
import android.view.View;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public abstract class DebouncingOnClickListener implements View.OnClickListener {
    public static boolean b = true;
    public static final ARunnableS145S0000000_3 c = new ARunnableS145S0000000_3(5);
    public final long a;

    public abstract void LIZ(View view);

    public DebouncingOnClickListener() {
        this(0);
    }

    public DebouncingOnClickListener(int i) {
        this.a = 500L;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (b) {
            b = false;
            TimonTransmit.android_view_View_postDelayed(view, c, this.a);
            LIZ(view);
        }
    }
}
