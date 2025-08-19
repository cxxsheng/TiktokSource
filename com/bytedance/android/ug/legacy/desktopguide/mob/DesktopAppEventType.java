package com.bytedance.android.ug.legacy.desktopguide.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DesktopAppEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DesktopAppEventType[] $VALUES;
    public static final DesktopAppEventType INSTALL;
    public static final DesktopAppEventType REMOVE;
    public final String type;

    public static EnumEntries<DesktopAppEventType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static DesktopAppEventType[] values() {
        return (DesktopAppEventType[]) $VALUES.clone();
    }

    static {
        DesktopAppEventType desktopAppEventType = new DesktopAppEventType("INSTALL", 0, "install");
        INSTALL = desktopAppEventType;
        DesktopAppEventType desktopAppEventType2 = new DesktopAppEventType("REMOVE", 1, "remove");
        REMOVE = desktopAppEventType2;
        DesktopAppEventType[] desktopAppEventTypeArr = {desktopAppEventType, desktopAppEventType2};
        $VALUES = desktopAppEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(desktopAppEventTypeArr);
    }

    public static DesktopAppEventType valueOf(String str) {
        return (DesktopAppEventType) Enum.valueOf(DesktopAppEventType.class, str);
    }

    public DesktopAppEventType(String str, int i, String str2) {
        this.type = str2;
    }
}
