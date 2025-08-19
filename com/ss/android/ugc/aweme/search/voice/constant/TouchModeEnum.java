package com.ss.android.ugc.aweme.search.voice.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class TouchModeEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TouchModeEnum[] $VALUES;
    public static final TouchModeEnum CLICK;
    public static final TouchModeEnum PRESS;

    public static EnumEntries<TouchModeEnum> getEntries() {
        return $ENTRIES;
    }

    public static TouchModeEnum[] values() {
        return (TouchModeEnum[]) $VALUES.clone();
    }

    static {
        TouchModeEnum touchModeEnum = new TouchModeEnum("CLICK", 0);
        CLICK = touchModeEnum;
        TouchModeEnum touchModeEnum2 = new TouchModeEnum("PRESS", 1);
        PRESS = touchModeEnum2;
        TouchModeEnum[] touchModeEnumArr = {touchModeEnum, touchModeEnum2};
        $VALUES = touchModeEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(touchModeEnumArr);
    }

    public static TouchModeEnum valueOf(String str) {
        return (TouchModeEnum) Enum.valueOf(TouchModeEnum.class, str);
    }

    public TouchModeEnum(String str, int i) {
    }
}
