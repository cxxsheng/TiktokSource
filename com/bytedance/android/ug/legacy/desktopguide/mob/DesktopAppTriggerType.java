package com.bytedance.android.ug.legacy.desktopguide.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class DesktopAppTriggerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DesktopAppTriggerType[] $VALUES;
    public static final DesktopAppTriggerType LAUNCH;
    public static final DesktopAppTriggerType REFRESH;
    public static final DesktopAppTriggerType USER_OPERATION;
    public final String type;

    public static EnumEntries<DesktopAppTriggerType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static DesktopAppTriggerType[] values() {
        return (DesktopAppTriggerType[]) $VALUES.clone();
    }

    static {
        DesktopAppTriggerType desktopAppTriggerType = new DesktopAppTriggerType("USER_OPERATION", 0, "user_operation");
        USER_OPERATION = desktopAppTriggerType;
        DesktopAppTriggerType desktopAppTriggerType2 = new DesktopAppTriggerType("LAUNCH", 1, "launch");
        LAUNCH = desktopAppTriggerType2;
        DesktopAppTriggerType desktopAppTriggerType3 = new DesktopAppTriggerType("REFRESH", 2, "refresh");
        REFRESH = desktopAppTriggerType3;
        DesktopAppTriggerType[] desktopAppTriggerTypeArr = {desktopAppTriggerType, desktopAppTriggerType2, desktopAppTriggerType3};
        $VALUES = desktopAppTriggerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(desktopAppTriggerTypeArr);
    }

    public static DesktopAppTriggerType valueOf(String str) {
        return (DesktopAppTriggerType) Enum.valueOf(DesktopAppTriggerType.class, str);
    }

    public DesktopAppTriggerType(String str, int i, String str2) {
        this.type = str2;
    }
}
