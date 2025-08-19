package com.ss.android.ugc.aweme.tools.infini.core.container;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class UIAreaGroupName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UIAreaGroupName[] $VALUES;
    public static final UIAreaGroupName COMMON;
    public static final UIAreaGroupName EDITOR_BOTTOM;
    public static final UIAreaGroupName EDITOR_PUBLISH;
    public static final UIAreaGroupName EDITOR_RIGHT;
    public static final UIAreaGroupName EDITOR_TOP;
    public static final UIAreaGroupName EDITOR_WINDOW;
    public static final UIAreaGroupName PERMANENT;

    public static EnumEntries<UIAreaGroupName> getEntries() {
        return $ENTRIES;
    }

    public static UIAreaGroupName[] values() {
        return (UIAreaGroupName[]) $VALUES.clone();
    }

    static {
        UIAreaGroupName uIAreaGroupName = new UIAreaGroupName("COMMON", 0);
        COMMON = uIAreaGroupName;
        UIAreaGroupName uIAreaGroupName2 = new UIAreaGroupName("PERMANENT", 1);
        PERMANENT = uIAreaGroupName2;
        UIAreaGroupName uIAreaGroupName3 = new UIAreaGroupName("EDITOR_TOP", 2);
        EDITOR_TOP = uIAreaGroupName3;
        UIAreaGroupName uIAreaGroupName4 = new UIAreaGroupName("EDITOR_RIGHT", 3);
        EDITOR_RIGHT = uIAreaGroupName4;
        UIAreaGroupName uIAreaGroupName5 = new UIAreaGroupName("EDITOR_BOTTOM", 4);
        EDITOR_BOTTOM = uIAreaGroupName5;
        UIAreaGroupName uIAreaGroupName6 = new UIAreaGroupName("EDITOR_PUBLISH", 5);
        EDITOR_PUBLISH = uIAreaGroupName6;
        UIAreaGroupName uIAreaGroupName7 = new UIAreaGroupName("EDITOR_WINDOW", 6);
        EDITOR_WINDOW = uIAreaGroupName7;
        UIAreaGroupName[] uIAreaGroupNameArr = {uIAreaGroupName, uIAreaGroupName2, uIAreaGroupName3, uIAreaGroupName4, uIAreaGroupName5, uIAreaGroupName6, uIAreaGroupName7};
        $VALUES = uIAreaGroupNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(uIAreaGroupNameArr);
    }

    public static UIAreaGroupName valueOf(String str) {
        return (UIAreaGroupName) Enum.valueOf(UIAreaGroupName.class, str);
    }

    public UIAreaGroupName(String str, int i) {
    }
}
