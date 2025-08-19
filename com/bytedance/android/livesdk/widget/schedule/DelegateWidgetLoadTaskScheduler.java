package com.bytedance.android.livesdk.widget.schedule;

import X.C069Y;
import X.C1GQ6;
import com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler;
import com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class DelegateWidgetLoadTaskScheduler implements ILiveWidgetLoadTaskScheduler {
    public WeakReference<ILiveWidgetLoadTaskScheduler> LIZ;
    public final C069Y LIZIZ = new C069Y();

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onAllWidgetLoaded() {
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onContinueShow() {
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onDestroy() {
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onDirectCompleteShow() {
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onP0WidgetLoaded() {
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onP1WidgetLoaded() {
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onP2WidgetLoaded() {
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onPartShow() {
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void setData(DataCenter dataCenter) {
    }

    public final void setActualScheduler(ILiveWidgetLoadTaskScheduler actual) {
        Intrinsics.checkNotNullParameter(actual, "actual");
        this.LIZ = new WeakReference<>(actual);
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public void scheduleP0WidgetLoadTask(C1GQ6 task, IWidgetVisibilityControl widgetVisibilityControl) {
        ILiveWidgetLoadTaskScheduler iLiveWidgetLoadTaskScheduler;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(widgetVisibilityControl, "widgetVisibilityControl");
        WeakReference<ILiveWidgetLoadTaskScheduler> weakReference = this.LIZ;
        if (weakReference != null && (iLiveWidgetLoadTaskScheduler = weakReference.get()) != null) {
            iLiveWidgetLoadTaskScheduler.scheduleP0WidgetLoadTask(task, widgetVisibilityControl);
        } else {
            this.LIZIZ.scheduleP0WidgetLoadTask(task, widgetVisibilityControl);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public void scheduleP1WidgetLoadTask(C1GQ6 task, IWidgetVisibilityControl widgetVisibilityControl) {
        ILiveWidgetLoadTaskScheduler iLiveWidgetLoadTaskScheduler;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(widgetVisibilityControl, "widgetVisibilityControl");
        WeakReference<ILiveWidgetLoadTaskScheduler> weakReference = this.LIZ;
        if (weakReference != null && (iLiveWidgetLoadTaskScheduler = weakReference.get()) != null) {
            iLiveWidgetLoadTaskScheduler.scheduleP1WidgetLoadTask(task, widgetVisibilityControl);
        } else {
            this.LIZIZ.scheduleP1WidgetLoadTask(task, widgetVisibilityControl);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public void scheduleP2WidgetLoadTask(C1GQ6 task, IWidgetVisibilityControl widgetVisibilityControl) {
        ILiveWidgetLoadTaskScheduler iLiveWidgetLoadTaskScheduler;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(widgetVisibilityControl, "widgetVisibilityControl");
        WeakReference<ILiveWidgetLoadTaskScheduler> weakReference = this.LIZ;
        if (weakReference != null && (iLiveWidgetLoadTaskScheduler = weakReference.get()) != null) {
            iLiveWidgetLoadTaskScheduler.scheduleP2WidgetLoadTask(task, widgetVisibilityControl);
        } else {
            this.LIZIZ.scheduleP2WidgetLoadTask(task, widgetVisibilityControl);
        }
    }
}
