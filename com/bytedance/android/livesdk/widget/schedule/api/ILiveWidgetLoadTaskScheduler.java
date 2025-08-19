package com.bytedance.android.livesdk.widget.schedule.api;

import X.C1GQ6;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* loaded from: classes34.dex */
public interface ILiveWidgetLoadTaskScheduler {
    void onAllWidgetLoaded();

    void onContinueShow();

    void onDestroy();

    void onDirectCompleteShow();

    void onP0WidgetLoaded();

    void onP1WidgetLoaded();

    void onP2WidgetLoaded();

    void onPartShow();

    void scheduleP0WidgetLoadTask(C1GQ6 c1gq6, IWidgetVisibilityControl iWidgetVisibilityControl);

    void scheduleP1WidgetLoadTask(C1GQ6 c1gq6, IWidgetVisibilityControl iWidgetVisibilityControl);

    void scheduleP2WidgetLoadTask(C1GQ6 c1gq6, IWidgetVisibilityControl iWidgetVisibilityControl);

    void setData(DataCenter dataCenter);
}
