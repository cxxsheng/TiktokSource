package com.ss.android.ugc.aweme.pad_api.business.feed.right_menu.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class PadRightSafeAreaClazz {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadRightSafeAreaClazz[] $VALUES;
    public static final PadRightSafeAreaClazz RIGHT_SAFE_AREA_LARGE;
    public static final PadRightSafeAreaClazz RIGHT_SAFE_AREA_LARGE_499;
    public static final PadRightSafeAreaClazz RIGHT_SAFE_AREA_LARGE_527;
    public static final PadRightSafeAreaClazz RIGHT_SAFE_AREA_MEDIUM;
    public static final PadRightSafeAreaClazz RIGHT_SAFE_AREA_SMALL;
    public static final PadRightSafeAreaClazz RIGHT_SAFE_AREA_SMALL_333;
    public static final PadRightSafeAreaClazz RIGHT_SAFE_AREA_SMALL_334;
    public static final PadRightSafeAreaClazz RIGHT_SAFE_AREA_SMALL_394;
    public final String clazzName;
    public final float sizeValue;

    public static EnumEntries<PadRightSafeAreaClazz> getEntries() {
        return $ENTRIES;
    }

    public final String getClazzName() {
        return this.clazzName;
    }

    public final float getSizeValue() {
        return this.sizeValue;
    }

    public static PadRightSafeAreaClazz[] values() {
        return (PadRightSafeAreaClazz[]) $VALUES.clone();
    }

    static {
        PadRightSafeAreaClazz padRightSafeAreaClazz = new PadRightSafeAreaClazz("RIGHT_SAFE_AREA_LARGE_527", 0, 527.0f, "RIGHT_SAFE_AREA_LARGE_527");
        RIGHT_SAFE_AREA_LARGE_527 = padRightSafeAreaClazz;
        PadRightSafeAreaClazz padRightSafeAreaClazz2 = new PadRightSafeAreaClazz("RIGHT_SAFE_AREA_LARGE_499", 1, 499.0f, "RIGHT_SAFE_AREA_LARGE_499");
        RIGHT_SAFE_AREA_LARGE_499 = padRightSafeAreaClazz2;
        PadRightSafeAreaClazz padRightSafeAreaClazz3 = new PadRightSafeAreaClazz("RIGHT_SAFE_AREA_LARGE", 2, 435.0f, "RIGHT_SAFE_AREA_LARGE");
        RIGHT_SAFE_AREA_LARGE = padRightSafeAreaClazz3;
        PadRightSafeAreaClazz padRightSafeAreaClazz4 = new PadRightSafeAreaClazz("RIGHT_SAFE_AREA_MEDIUM", 3, 419.0f, "RIGHT_SAFE_AREA_MEDIUM");
        RIGHT_SAFE_AREA_MEDIUM = padRightSafeAreaClazz4;
        PadRightSafeAreaClazz padRightSafeAreaClazz5 = new PadRightSafeAreaClazz("RIGHT_SAFE_AREA_SMALL", 4, 418.0f, "RIGHT_SAFE_AREA_SMALL");
        RIGHT_SAFE_AREA_SMALL = padRightSafeAreaClazz5;
        PadRightSafeAreaClazz padRightSafeAreaClazz6 = new PadRightSafeAreaClazz("RIGHT_SAFE_AREA_SMALL_394", 5, 394.0f, "RIGHT_SAFE_AREA_SMALL_394");
        RIGHT_SAFE_AREA_SMALL_394 = padRightSafeAreaClazz6;
        PadRightSafeAreaClazz padRightSafeAreaClazz7 = new PadRightSafeAreaClazz("RIGHT_SAFE_AREA_SMALL_334", 6, 334.0f, "RIGHT_SAFE_AREA_SMALL_334");
        RIGHT_SAFE_AREA_SMALL_334 = padRightSafeAreaClazz7;
        PadRightSafeAreaClazz padRightSafeAreaClazz8 = new PadRightSafeAreaClazz("RIGHT_SAFE_AREA_SMALL_333", 7, 333.0f, "RIGHT_SAFE_AREA_SMALL_333");
        RIGHT_SAFE_AREA_SMALL_333 = padRightSafeAreaClazz8;
        PadRightSafeAreaClazz[] padRightSafeAreaClazzArr = {padRightSafeAreaClazz, padRightSafeAreaClazz2, padRightSafeAreaClazz3, padRightSafeAreaClazz4, padRightSafeAreaClazz5, padRightSafeAreaClazz6, padRightSafeAreaClazz7, padRightSafeAreaClazz8};
        $VALUES = padRightSafeAreaClazzArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padRightSafeAreaClazzArr);
    }

    public static PadRightSafeAreaClazz valueOf(String str) {
        return (PadRightSafeAreaClazz) Enum.valueOf(PadRightSafeAreaClazz.class, str);
    }

    public PadRightSafeAreaClazz(String str, int i, float f, String str2) {
        this.sizeValue = f;
        this.clazzName = str2;
    }
}
