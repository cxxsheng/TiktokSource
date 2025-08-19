package com.ss.android.ugc.aweme.interaction.api.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Story2SpanInteractionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Story2SpanInteractionType[] $VALUES;
    public static final Story2SpanInteractionType TYPE_COMMENT;
    public static final Story2SpanInteractionType TYPE_DIGG;
    public final int value;

    public static EnumEntries<Story2SpanInteractionType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static Story2SpanInteractionType[] values() {
        return (Story2SpanInteractionType[]) $VALUES.clone();
    }

    static {
        Story2SpanInteractionType story2SpanInteractionType = new Story2SpanInteractionType("TYPE_COMMENT", 0, 1);
        TYPE_COMMENT = story2SpanInteractionType;
        Story2SpanInteractionType story2SpanInteractionType2 = new Story2SpanInteractionType("TYPE_DIGG", 1, 2);
        TYPE_DIGG = story2SpanInteractionType2;
        Story2SpanInteractionType[] story2SpanInteractionTypeArr = {story2SpanInteractionType, story2SpanInteractionType2};
        $VALUES = story2SpanInteractionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(story2SpanInteractionTypeArr);
    }

    public static Story2SpanInteractionType valueOf(String str) {
        return (Story2SpanInteractionType) Enum.valueOf(Story2SpanInteractionType.class, str);
    }

    public Story2SpanInteractionType(String str, int i, int i2) {
        this.value = i2;
    }
}
