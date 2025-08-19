package com.ss.android.ugc.aweme.feed.model.reward;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes40.dex */
public final class DualPendantInspireInfo extends InspireInfo {

    @SerializedName("dual_widget_info")
    public final DualWidgetInfo dualWidgetInfo;

    @SerializedName("widget_template_url")
    public final String widgetTemplateUrl;

    public final DualWidgetInfo getDualWidgetInfo() {
        return this.dualWidgetInfo;
    }

    public final String getWidgetTemplateUrl() {
        return this.widgetTemplateUrl;
    }

    public DualPendantInspireInfo() {
        this(null, null);
    }

    public DualPendantInspireInfo(DualWidgetInfo dualWidgetInfo, String str) {
        super(0, 0, null, 1, true, null, null, null, null, null, null, 3, null, null, null, null, null);
        this.dualWidgetInfo = dualWidgetInfo;
        this.widgetTemplateUrl = str;
    }
}
