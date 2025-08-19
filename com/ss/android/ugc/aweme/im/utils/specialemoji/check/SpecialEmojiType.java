package com.ss.android.ugc.aweme.im.utils.specialemoji.check;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class SpecialEmojiType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SpecialEmojiType[] $VALUES;
    public static final SpecialEmojiType COMBINE;
    public static final SpecialEmojiType CONTINUOUS;
    public static final SpecialEmojiType ECOMMERCE_GIFT;
    public static final SpecialEmojiType ENFORCE;
    public static final SpecialEmojiType SINGLE;
    public static final SpecialEmojiType TEXT_MAGIC;
    public int value;

    public static EnumEntries<SpecialEmojiType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SpecialEmojiType[] values() {
        return (SpecialEmojiType[]) $VALUES.clone();
    }

    static {
        SpecialEmojiType specialEmojiType = new SpecialEmojiType("SINGLE", 0);
        SINGLE = specialEmojiType;
        SpecialEmojiType specialEmojiType2 = new SpecialEmojiType("COMBINE", 1);
        COMBINE = specialEmojiType2;
        SpecialEmojiType specialEmojiType3 = new SpecialEmojiType("CONTINUOUS", 2);
        CONTINUOUS = specialEmojiType3;
        SpecialEmojiType specialEmojiType4 = new SpecialEmojiType("TEXT_MAGIC", 3);
        TEXT_MAGIC = specialEmojiType4;
        SpecialEmojiType specialEmojiType5 = new SpecialEmojiType("ECOMMERCE_GIFT", 4);
        ECOMMERCE_GIFT = specialEmojiType5;
        SpecialEmojiType specialEmojiType6 = new SpecialEmojiType("ENFORCE", 5);
        ENFORCE = specialEmojiType6;
        SpecialEmojiType[] specialEmojiTypeArr = {specialEmojiType, specialEmojiType2, specialEmojiType3, specialEmojiType4, specialEmojiType5, specialEmojiType6};
        $VALUES = specialEmojiTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(specialEmojiTypeArr);
    }

    public final void setValue(int i) {
        this.value = i;
    }

    public static SpecialEmojiType valueOf(String str) {
        return (SpecialEmojiType) Enum.valueOf(SpecialEmojiType.class, str);
    }

    public SpecialEmojiType(String str, int i) {
    }
}
