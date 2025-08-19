package com.bytedance.android.ug.legacy.desktopguide.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class DesktopAppAuthorizeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DesktopAppAuthorizeType[] $VALUES;
    public static final DesktopAppAuthorizeType OFF;
    public static final DesktopAppAuthorizeType ON;
    public static final DesktopAppAuthorizeType UNKNOWN;
    public final String type;

    public static EnumEntries<DesktopAppAuthorizeType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static DesktopAppAuthorizeType[] values() {
        return (DesktopAppAuthorizeType[]) $VALUES.clone();
    }

    static {
        DesktopAppAuthorizeType desktopAppAuthorizeType = new DesktopAppAuthorizeType("ON", 0, "on");
        ON = desktopAppAuthorizeType;
        DesktopAppAuthorizeType desktopAppAuthorizeType2 = new DesktopAppAuthorizeType("OFF", 1, "off");
        OFF = desktopAppAuthorizeType2;
        DesktopAppAuthorizeType desktopAppAuthorizeType3 = new DesktopAppAuthorizeType("UNKNOWN", 2, "unknown");
        UNKNOWN = desktopAppAuthorizeType3;
        DesktopAppAuthorizeType[] desktopAppAuthorizeTypeArr = {desktopAppAuthorizeType, desktopAppAuthorizeType2, desktopAppAuthorizeType3};
        $VALUES = desktopAppAuthorizeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(desktopAppAuthorizeTypeArr);
    }

    public static DesktopAppAuthorizeType valueOf(String str) {
        return (DesktopAppAuthorizeType) Enum.valueOf(DesktopAppAuthorizeType.class, str);
    }

    public DesktopAppAuthorizeType(String str, int i, String str2) {
        this.type = str2;
    }
}
