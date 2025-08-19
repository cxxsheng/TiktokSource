package com.bytedance.ies.sdk.widgets.api;

import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.perf.WidgetCostModule;
import java.util.Map;

/* loaded from: classes46.dex */
public interface IWidgetService {
    void aLogI(String str, String str2);

    boolean enableFrameLoad();

    float getFrameRatio();

    Map<String, String> getLogCommonParams(Map<String, WidgetCostModule> map);

    String getRoomScene(Widget widget);

    String getRoomScene(Map<String, Object> map);

    String getUserType(boolean z);

    boolean isNewPriority();

    void sendLog(String str, Map<String, String> map, Object... objArr);
}
