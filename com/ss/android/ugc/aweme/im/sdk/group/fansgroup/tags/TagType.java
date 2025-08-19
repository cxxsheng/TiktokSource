package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class TagType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TagType[] $VALUES;
    public static final TagType Active;
    public static final TagType Club;
    public static final TagType Commonality;
    public static final TagType FansValue;
    public static final TagType Identity;
    public static final TagType Subscription;
    public final int value;

    public static EnumEntries<TagType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TagType[] values() {
        return (TagType[]) $VALUES.clone();
    }

    static {
        TagType tagType = new TagType("Identity", 0, 0);
        Identity = tagType;
        TagType tagType2 = new TagType("Active", 1, 1);
        Active = tagType2;
        TagType tagType3 = new TagType("Club", 2, 2);
        Club = tagType3;
        TagType tagType4 = new TagType("Commonality", 3, 3);
        Commonality = tagType4;
        TagType tagType5 = new TagType("Subscription", 4, 4);
        Subscription = tagType5;
        TagType tagType6 = new TagType("FansValue", 5, 5);
        FansValue = tagType6;
        TagType[] tagTypeArr = {tagType, tagType2, tagType3, tagType4, tagType5, tagType6};
        $VALUES = tagTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tagTypeArr);
    }

    public static TagType valueOf(String str) {
        return (TagType) Enum.valueOf(TagType.class, str);
    }

    public TagType(String str, int i, int i2) {
        this.value = i2;
    }
}
