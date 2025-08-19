package com.bytedance.android.window.shop.repository.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class WindowSceneType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowSceneType[] $VALUES;
    public static final WindowSceneType CROPPED_OPT_STYLE;
    public static final WindowSceneType CROPPED_STYLE;
    public static final WindowSceneType DEFAULT;
    public final int type;

    public static EnumEntries<WindowSceneType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static WindowSceneType[] values() {
        return (WindowSceneType[]) $VALUES.clone();
    }

    static {
        WindowSceneType windowSceneType = new WindowSceneType("DEFAULT", 0, 0);
        DEFAULT = windowSceneType;
        WindowSceneType windowSceneType2 = new WindowSceneType("CROPPED_STYLE", 1, 1);
        CROPPED_STYLE = windowSceneType2;
        WindowSceneType windowSceneType3 = new WindowSceneType("CROPPED_OPT_STYLE", 2, 2);
        CROPPED_OPT_STYLE = windowSceneType3;
        WindowSceneType[] windowSceneTypeArr = {windowSceneType, windowSceneType2, windowSceneType3};
        $VALUES = windowSceneTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowSceneTypeArr);
    }

    public static WindowSceneType valueOf(String str) {
        return (WindowSceneType) Enum.valueOf(WindowSceneType.class, str);
    }

    public WindowSceneType(String str, int i, int i2) {
        this.type = i2;
    }
}
