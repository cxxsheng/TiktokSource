package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class TagReverseType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TagReverseType[] $VALUES;
    public static final TagReverseType RELATION_LABEL;
    public static final TagReverseType RELATION_LABEL_HELPER;
    public static final TagReverseType TAG_REVERSE_ID;
    public static final TagReverseType TAG_TEMPLATE;
    public static final TagReverseType TEXT_VIDEO_LABEL;
    public static final TagReverseType VIDEO_LABEL;

    public static EnumEntries<TagReverseType> getEntries() {
        return $ENTRIES;
    }

    public static TagReverseType[] values() {
        return (TagReverseType[]) $VALUES.clone();
    }

    static {
        TagReverseType tagReverseType = new TagReverseType("RELATION_LABEL", 0);
        RELATION_LABEL = tagReverseType;
        TagReverseType tagReverseType2 = new TagReverseType("RELATION_LABEL_HELPER", 1);
        RELATION_LABEL_HELPER = tagReverseType2;
        TagReverseType tagReverseType3 = new TagReverseType("TAG_REVERSE_ID", 2);
        TAG_REVERSE_ID = tagReverseType3;
        TagReverseType tagReverseType4 = new TagReverseType("TAG_TEMPLATE", 3);
        TAG_TEMPLATE = tagReverseType4;
        TagReverseType tagReverseType5 = new TagReverseType("VIDEO_LABEL", 4);
        VIDEO_LABEL = tagReverseType5;
        TagReverseType tagReverseType6 = new TagReverseType("TEXT_VIDEO_LABEL", 5);
        TEXT_VIDEO_LABEL = tagReverseType6;
        TagReverseType[] tagReverseTypeArr = {tagReverseType, tagReverseType2, tagReverseType3, tagReverseType4, tagReverseType5, tagReverseType6};
        $VALUES = tagReverseTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tagReverseTypeArr);
    }

    public static TagReverseType valueOf(String str) {
        return (TagReverseType) Enum.valueOf(TagReverseType.class, str);
    }

    public TagReverseType(String str, int i) {
    }
}
