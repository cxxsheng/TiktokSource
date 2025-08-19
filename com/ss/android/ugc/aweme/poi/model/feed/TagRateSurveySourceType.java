package com.ss.android.ugc.aweme.poi.model.feed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TagRateSurveySourceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TagRateSurveySourceType[] $VALUES;
    public static final TagRateSurveySourceType TAG_RATE_SURVEY_SOURCE_TYPE_COI_SECOND_LAYER;
    public static final TagRateSurveySourceType TAG_RATE_SURVEY_SOURCE_TYPE_COMMENT_LIST;
    public static final TagRateSurveySourceType TAG_RATE_SURVEY_SOURCE_TYPE_ORDER_DETAIL;
    public static final TagRateSurveySourceType TAG_RATE_SURVEY_SOURCE_TYPE_UNKNOW;
    public final int value;

    public static EnumEntries<TagRateSurveySourceType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TagRateSurveySourceType[] values() {
        return (TagRateSurveySourceType[]) $VALUES.clone();
    }

    static {
        TagRateSurveySourceType tagRateSurveySourceType = new TagRateSurveySourceType("TAG_RATE_SURVEY_SOURCE_TYPE_UNKNOW", 0, 0);
        TAG_RATE_SURVEY_SOURCE_TYPE_UNKNOW = tagRateSurveySourceType;
        TagRateSurveySourceType tagRateSurveySourceType2 = new TagRateSurveySourceType("TAG_RATE_SURVEY_SOURCE_TYPE_ORDER_DETAIL", 1, 1);
        TAG_RATE_SURVEY_SOURCE_TYPE_ORDER_DETAIL = tagRateSurveySourceType2;
        TagRateSurveySourceType tagRateSurveySourceType3 = new TagRateSurveySourceType("TAG_RATE_SURVEY_SOURCE_TYPE_COMMENT_LIST", 2, 20);
        TAG_RATE_SURVEY_SOURCE_TYPE_COMMENT_LIST = tagRateSurveySourceType3;
        TagRateSurveySourceType tagRateSurveySourceType4 = new TagRateSurveySourceType("TAG_RATE_SURVEY_SOURCE_TYPE_COI_SECOND_LAYER", 3, 21);
        TAG_RATE_SURVEY_SOURCE_TYPE_COI_SECOND_LAYER = tagRateSurveySourceType4;
        TagRateSurveySourceType[] tagRateSurveySourceTypeArr = {tagRateSurveySourceType, tagRateSurveySourceType2, tagRateSurveySourceType3, tagRateSurveySourceType4};
        $VALUES = tagRateSurveySourceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tagRateSurveySourceTypeArr);
    }

    public static TagRateSurveySourceType valueOf(String str) {
        return (TagRateSurveySourceType) Enum.valueOf(TagRateSurveySourceType.class, str);
    }

    public TagRateSurveySourceType(String str, int i, int i2) {
        this.value = i2;
    }
}
