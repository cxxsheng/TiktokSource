package com.bytedance.user.engagement.widget.service.interfaze;

import com.bytedance.user.engagement.service.WidgetService;
import java.util.Map;

/* loaded from: classes3.dex */
public interface IWidgetMonitorService {

    public enum IconWidgetStatusSource {
        ICON_WIDGET_STATUS_SOURCE_GET_STATUS,
        ICON_WIDGET_STATUS_SOURCE_BUILD_ICON_WIDGET
    }

    void onIconWidgetStatusEvent(IconWidgetStatusSource iconWidgetStatusSource, WidgetService.IconWidgetAbilityStatus iconWidgetAbilityStatus, Map<String, String> map);
}
