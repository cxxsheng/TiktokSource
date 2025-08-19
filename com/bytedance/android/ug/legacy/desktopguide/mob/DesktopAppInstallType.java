package com.bytedance.android.ug.legacy.desktopguide.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class DesktopAppInstallType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DesktopAppInstallType[] $VALUES;
    public static final DesktopAppInstallType MICRO;
    public static final DesktopAppInstallType SHORTCUT;
    public static final DesktopAppInstallType WIDGET;
    public final String type;

    public static EnumEntries<DesktopAppInstallType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static DesktopAppInstallType[] values() {
        return (DesktopAppInstallType[]) $VALUES.clone();
    }

    static {
        DesktopAppInstallType desktopAppInstallType = new DesktopAppInstallType("MICRO", 0, "micro");
        MICRO = desktopAppInstallType;
        DesktopAppInstallType desktopAppInstallType2 = new DesktopAppInstallType("SHORTCUT", 1, "shortcut");
        SHORTCUT = desktopAppInstallType2;
        DesktopAppInstallType desktopAppInstallType3 = new DesktopAppInstallType("WIDGET", 2, "widget");
        WIDGET = desktopAppInstallType3;
        DesktopAppInstallType[] desktopAppInstallTypeArr = {desktopAppInstallType, desktopAppInstallType2, desktopAppInstallType3};
        $VALUES = desktopAppInstallTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(desktopAppInstallTypeArr);
    }

    public static DesktopAppInstallType valueOf(String str) {
        return (DesktopAppInstallType) Enum.valueOf(DesktopAppInstallType.class, str);
    }

    public DesktopAppInstallType(String str, int i, String str2) {
        this.type = str2;
    }
}
