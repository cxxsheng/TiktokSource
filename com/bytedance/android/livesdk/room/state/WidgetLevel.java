package com.bytedance.android.livesdk.room.state;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class WidgetLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WidgetLevel[] $VALUES;
    public static final WidgetLevel ALL;
    public static final WidgetLevel P0;
    public static final WidgetLevel P1;
    public static final WidgetLevel P2;

    public static EnumEntries<WidgetLevel> getEntries() {
        return $ENTRIES;
    }

    public static WidgetLevel[] values() {
        return (WidgetLevel[]) $VALUES.clone();
    }

    static {
        WidgetLevel widgetLevel = new WidgetLevel("P0", 0);
        P0 = widgetLevel;
        WidgetLevel widgetLevel2 = new WidgetLevel("P1", 1);
        P1 = widgetLevel2;
        WidgetLevel widgetLevel3 = new WidgetLevel("P2", 2);
        P2 = widgetLevel3;
        WidgetLevel widgetLevel4 = new WidgetLevel("ALL", 3);
        ALL = widgetLevel4;
        WidgetLevel[] widgetLevelArr = {widgetLevel, widgetLevel2, widgetLevel3, widgetLevel4};
        $VALUES = widgetLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(widgetLevelArr);
    }

    public static WidgetLevel valueOf(String str) {
        return (WidgetLevel) Enum.valueOf(WidgetLevel.class, str);
    }

    public WidgetLevel(String str, int i) {
    }
}
