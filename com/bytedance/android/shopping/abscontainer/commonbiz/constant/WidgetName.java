package com.bytedance.android.shopping.abscontainer.commonbiz.constant;

import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class WidgetName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WidgetName[] $VALUES;
    public static final WidgetName BODY;
    public static final WidgetName CONTENT;
    public static final WidgetName DIALOG;
    public static final WidgetName FOOTER;
    public static final WidgetName GUIDE;
    public static final WidgetName HEADER;
    public static final WidgetName HEADER_CEILING;
    public static final WidgetName MASK_BACKGROUND;
    public static final WidgetName MASK_LAYER;
    public static final WidgetName OVERLAY;
    public static final WidgetName POPUP;
    public static final WidgetName TOP;
    public final String value;

    public static EnumEntries<WidgetName> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static WidgetName[] values() {
        return (WidgetName[]) $VALUES.clone();
    }

    static {
        WidgetName widgetName = new WidgetName("BODY", 0, "body");
        BODY = widgetName;
        WidgetName widgetName2 = new WidgetName("MASK_BACKGROUND", 1, "mask_background");
        MASK_BACKGROUND = widgetName2;
        WidgetName widgetName3 = new WidgetName("MASK_LAYER", 2, "mask_layer");
        MASK_LAYER = widgetName3;
        WidgetName widgetName4 = new WidgetName("DIALOG", 3, "dialog");
        DIALOG = widgetName4;
        WidgetName widgetName5 = new WidgetName("TOP", 4, "top");
        TOP = widgetName5;
        WidgetName widgetName6 = new WidgetName("GUIDE", 5, "guide");
        GUIDE = widgetName6;
        WidgetName widgetName7 = new WidgetName("HEADER_CEILING", 6, "header_ceiling");
        HEADER_CEILING = widgetName7;
        WidgetName widgetName8 = new WidgetName("HEADER", 7, "header");
        HEADER = widgetName8;
        WidgetName widgetName9 = new WidgetName("FOOTER", 8, "footer");
        FOOTER = widgetName9;
        WidgetName widgetName10 = new WidgetName("POPUP", 9, "popup");
        POPUP = widgetName10;
        WidgetName widgetName11 = new WidgetName("CONTENT", 10, MiPushMessage.KEY_CONTENT);
        CONTENT = widgetName11;
        WidgetName widgetName12 = new WidgetName("OVERLAY", 11, "overlay");
        OVERLAY = widgetName12;
        WidgetName[] widgetNameArr = {widgetName, widgetName2, widgetName3, widgetName4, widgetName5, widgetName6, widgetName7, widgetName8, widgetName9, widgetName10, widgetName11, widgetName12};
        $VALUES = widgetNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(widgetNameArr);
    }

    public static WidgetName valueOf(String str) {
        return (WidgetName) Enum.valueOf(WidgetName.class, str);
    }

    public WidgetName(String str, int i, String str2) {
        this.value = str2;
    }
}
