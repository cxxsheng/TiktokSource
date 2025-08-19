package com.ss.android.ugc.aweme.dsp.download;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LunaNotificationAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LunaNotificationAction[] $VALUES;
    public static final LunaNotificationAction GUIDE;
    public static final LunaNotificationAction INSTALL;
    public static final LunaNotificationAction NONE;
    public final String value;

    public static EnumEntries<LunaNotificationAction> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static LunaNotificationAction[] values() {
        return (LunaNotificationAction[]) $VALUES.clone();
    }

    static {
        LunaNotificationAction lunaNotificationAction = new LunaNotificationAction("NONE", 0, "none");
        NONE = lunaNotificationAction;
        LunaNotificationAction lunaNotificationAction2 = new LunaNotificationAction("INSTALL", 1, "install");
        INSTALL = lunaNotificationAction2;
        LunaNotificationAction lunaNotificationAction3 = new LunaNotificationAction("GUIDE", 2, "guide");
        GUIDE = lunaNotificationAction3;
        LunaNotificationAction[] lunaNotificationActionArr = {lunaNotificationAction, lunaNotificationAction2, lunaNotificationAction3};
        $VALUES = lunaNotificationActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lunaNotificationActionArr);
    }

    public static LunaNotificationAction valueOf(String str) {
        return (LunaNotificationAction) Enum.valueOf(LunaNotificationAction.class, str);
    }

    public LunaNotificationAction(String str, int i, String str2) {
        this.value = str2;
    }
}
