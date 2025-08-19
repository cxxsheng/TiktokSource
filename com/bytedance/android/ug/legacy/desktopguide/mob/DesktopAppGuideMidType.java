package com.bytedance.android.ug.legacy.desktopguide.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class DesktopAppGuideMidType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DesktopAppGuideMidType[] $VALUES;
    public static final DesktopAppGuideMidType ADD_POP;
    public static final DesktopAppGuideMidType ADD_SHORTCUT_AUTHORITY;
    public static final DesktopAppGuideMidType GUIDE_POP;
    public static final DesktopAppGuideMidType LONG_PIC_TEACH;
    public static final DesktopAppGuideMidType WIDGET_ADD_SHORTCUT_AUTHORITY;
    public final String type;

    public static EnumEntries<DesktopAppGuideMidType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static DesktopAppGuideMidType[] values() {
        return (DesktopAppGuideMidType[]) $VALUES.clone();
    }

    static {
        DesktopAppGuideMidType desktopAppGuideMidType = new DesktopAppGuideMidType("ADD_SHORTCUT_AUTHORITY", 0, "add_shortcut_authority");
        ADD_SHORTCUT_AUTHORITY = desktopAppGuideMidType;
        DesktopAppGuideMidType desktopAppGuideMidType2 = new DesktopAppGuideMidType("ADD_POP", 1, "add_pop");
        ADD_POP = desktopAppGuideMidType2;
        DesktopAppGuideMidType desktopAppGuideMidType3 = new DesktopAppGuideMidType("GUIDE_POP", 2, "guide_pop");
        GUIDE_POP = desktopAppGuideMidType3;
        DesktopAppGuideMidType desktopAppGuideMidType4 = new DesktopAppGuideMidType("LONG_PIC_TEACH", 3, "long_pic_teach");
        LONG_PIC_TEACH = desktopAppGuideMidType4;
        DesktopAppGuideMidType desktopAppGuideMidType5 = new DesktopAppGuideMidType("WIDGET_ADD_SHORTCUT_AUTHORITY", 4, "widget_add_shortcut_authority");
        WIDGET_ADD_SHORTCUT_AUTHORITY = desktopAppGuideMidType5;
        DesktopAppGuideMidType[] desktopAppGuideMidTypeArr = {desktopAppGuideMidType, desktopAppGuideMidType2, desktopAppGuideMidType3, desktopAppGuideMidType4, desktopAppGuideMidType5};
        $VALUES = desktopAppGuideMidTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(desktopAppGuideMidTypeArr);
    }

    public static DesktopAppGuideMidType valueOf(String str) {
        return (DesktopAppGuideMidType) Enum.valueOf(DesktopAppGuideMidType.class, str);
    }

    public DesktopAppGuideMidType(String str, int i, String str2) {
        this.type = str2;
    }
}
