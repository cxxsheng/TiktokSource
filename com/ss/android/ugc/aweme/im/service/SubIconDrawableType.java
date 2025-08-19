package com.ss.android.ugc.aweme.im.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SubIconDrawableType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SubIconDrawableType[] $VALUES;
    public static final SubIconDrawableType AtMe;
    public static final SubIconDrawableType Comment;
    public static final SubIconDrawableType Digg;
    public static final SubIconDrawableType DirectMsg;
    public final int value;

    public static EnumEntries<SubIconDrawableType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SubIconDrawableType[] values() {
        return (SubIconDrawableType[]) $VALUES.clone();
    }

    static {
        SubIconDrawableType subIconDrawableType = new SubIconDrawableType("Comment", 0, 0);
        Comment = subIconDrawableType;
        SubIconDrawableType subIconDrawableType2 = new SubIconDrawableType("Digg", 1, 1);
        Digg = subIconDrawableType2;
        SubIconDrawableType subIconDrawableType3 = new SubIconDrawableType("AtMe", 2, 2);
        AtMe = subIconDrawableType3;
        SubIconDrawableType subIconDrawableType4 = new SubIconDrawableType("DirectMsg", 3, 3);
        DirectMsg = subIconDrawableType4;
        SubIconDrawableType[] subIconDrawableTypeArr = {subIconDrawableType, subIconDrawableType2, subIconDrawableType3, subIconDrawableType4};
        $VALUES = subIconDrawableTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(subIconDrawableTypeArr);
    }

    public static SubIconDrawableType valueOf(String str) {
        return (SubIconDrawableType) Enum.valueOf(SubIconDrawableType.class, str);
    }

    public SubIconDrawableType(String str, int i, int i2) {
        this.value = i2;
    }
}
