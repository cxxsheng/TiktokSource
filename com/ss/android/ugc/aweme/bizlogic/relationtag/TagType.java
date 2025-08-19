package com.ss.android.ugc.aweme.bizlogic.relationtag;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class TagType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TagType[] $VALUES;
    public static final TagType COLORFUL;
    public static final TagType GRAYED;
    public static final TagType INVISIBLE;

    public static EnumEntries<TagType> getEntries() {
        return $ENTRIES;
    }

    public static TagType[] values() {
        return (TagType[]) $VALUES.clone();
    }

    static {
        TagType tagType = new TagType("INVISIBLE", 0);
        INVISIBLE = tagType;
        TagType tagType2 = new TagType("GRAYED", 1);
        GRAYED = tagType2;
        TagType tagType3 = new TagType("COLORFUL", 2);
        COLORFUL = tagType3;
        TagType[] tagTypeArr = {tagType, tagType2, tagType3};
        $VALUES = tagTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tagTypeArr);
    }

    public static TagType valueOf(String str) {
        return (TagType) Enum.valueOf(TagType.class, str);
    }

    public TagType(String str, int i) {
    }
}
