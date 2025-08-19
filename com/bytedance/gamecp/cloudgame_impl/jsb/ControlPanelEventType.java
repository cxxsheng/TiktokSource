package com.bytedance.gamecp.cloudgame_impl.jsb;

import X.C12AA;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class ControlPanelEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ControlPanelEventType[] $VALUES;
    public static final ControlPanelEventType CLICK;
    public static final C12AA Companion;
    public static final ControlPanelEventType SHOW;
    public final String key;

    public static EnumEntries<ControlPanelEventType> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static ControlPanelEventType[] values() {
        return (ControlPanelEventType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.12AA] */
    static {
        ControlPanelEventType controlPanelEventType = new ControlPanelEventType("CLICK", 0, "click");
        CLICK = controlPanelEventType;
        ControlPanelEventType controlPanelEventType2 = new ControlPanelEventType("SHOW", 1, "show");
        SHOW = controlPanelEventType2;
        ControlPanelEventType[] controlPanelEventTypeArr = {controlPanelEventType, controlPanelEventType2};
        $VALUES = controlPanelEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(controlPanelEventTypeArr);
        Companion = new Object() { // from class: X.12AA
        };
    }

    public static ControlPanelEventType valueOf(String str) {
        return (ControlPanelEventType) Enum.valueOf(ControlPanelEventType.class, str);
    }

    public ControlPanelEventType(String str, int i, String str2) {
        this.key = str2;
    }
}
