package com.bytedance.ies.sdk.widgets.priority;

import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes46.dex */
public class ContinueLoadTask implements Runnable {
    public CallbackRunnable _d_p;
    public Runnable task;
    public Widget widget;
    public int widgetHash;
    public String widgetName;

    @Override // java.lang.Runnable
    public void run() {
        GroupSchedule.getInstance().enqueueContinueLoad(this.widget, new Runnable() { // from class: com.bytedance.ies.sdk.widgets.priority.ContinueLoadTask.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Runnable runnable = ContinueLoadTask.this.task;
                if (runnable != null) {
                    runnable.run();
                }
            }
        });
    }

    public ContinueLoadTask(Widget widget, Runnable runnable) {
        this.widgetName = widget.getClass().getSimpleName();
        this.widgetHash = widget.hashCode();
        this.widget = widget;
        this.task = runnable;
    }
}
