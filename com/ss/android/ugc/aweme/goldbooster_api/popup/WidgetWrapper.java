package com.ss.android.ugc.aweme.goldbooster_api.popup;

import X.C1145140fnR;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class WidgetWrapper {
    public static final C1145140fnR Companion = new Object() { // from class: X.0fnR
    };

    @SerializedName("action")
    public final List<PopupAction> action;

    @SerializedName("key")
    public final String key;

    @SerializedName("log_extra")
    public final Map<String, String> logExtra;

    @SerializedName("type")
    public final int type;

    @SerializedName("ui_data")
    public final BaseWidget widget;

    public final WidgetWrapper copy(int i, String str, BaseWidget baseWidget, List<PopupAction> list, Map<String, String> map) {
        return new WidgetWrapper(i, str, baseWidget, list, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WidgetWrapper)) {
            return false;
        }
        WidgetWrapper widgetWrapper = (WidgetWrapper) obj;
        return this.type == widgetWrapper.type && Intrinsics.areEqual(this.key, widgetWrapper.key) && Intrinsics.areEqual(this.widget, widgetWrapper.widget) && Intrinsics.areEqual(this.action, widgetWrapper.action) && Intrinsics.areEqual(this.logExtra, widgetWrapper.logExtra);
    }

    public int hashCode() {
        int i = this.type * 31;
        String str = this.key;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        BaseWidget baseWidget = this.widget;
        int iHashCode2 = (iHashCode + (baseWidget == null ? 0 : baseWidget.hashCode())) * 31;
        List<PopupAction> list = this.action;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, String> map = this.logExtra;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final List<PopupAction> getAction() {
        return this.action;
    }

    public final String getKey() {
        return this.key;
    }

    public final Map<String, String> getLogExtra() {
        return this.logExtra;
    }

    public final int getType() {
        return this.type;
    }

    public final BaseWidget getWidget() {
        return this.widget;
    }

    public WidgetWrapper() {
        this(-1, null, null, null, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WidgetWrapper(type=");
        sb.append(this.type);
        sb.append(", key=");
        sb.append(this.key);
        sb.append(", widget=");
        sb.append(this.widget);
        sb.append(", action=");
        sb.append(this.action);
        sb.append(", logExtra=");
        sb.append(this.logExtra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public WidgetWrapper(int i, String str, BaseWidget baseWidget, List<PopupAction> list, Map<String, String> map) {
        this.type = i;
        this.key = str;
        this.widget = baseWidget;
        this.action = list;
        this.logExtra = map;
    }
}
