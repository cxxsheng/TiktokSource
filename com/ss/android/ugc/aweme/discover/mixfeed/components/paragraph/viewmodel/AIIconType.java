package com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class AIIconType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AIIconType[] $VALUES;
    public static final AIIconType AI_DESC;
    public static final AIIconType SHORT_ANSWER;
    public static final AIIconType VIDEO_ABSTRACT;
    public static final AIIconType VIDEO_SUMMARY;

    public static EnumEntries<AIIconType> getEntries() {
        return $ENTRIES;
    }

    public static AIIconType[] values() {
        return (AIIconType[]) $VALUES.clone();
    }

    static {
        AIIconType aIIconType = new AIIconType("VIDEO_SUMMARY", 0);
        VIDEO_SUMMARY = aIIconType;
        AIIconType aIIconType2 = new AIIconType("AI_DESC", 1);
        AI_DESC = aIIconType2;
        AIIconType aIIconType3 = new AIIconType("VIDEO_ABSTRACT", 2);
        VIDEO_ABSTRACT = aIIconType3;
        AIIconType aIIconType4 = new AIIconType("SHORT_ANSWER", 3);
        SHORT_ANSWER = aIIconType4;
        AIIconType[] aIIconTypeArr = {aIIconType, aIIconType2, aIIconType3, aIIconType4};
        $VALUES = aIIconTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aIIconTypeArr);
    }

    public static AIIconType valueOf(String str) {
        return (AIIconType) Enum.valueOf(AIIconType.class, str);
    }

    public AIIconType(String str, int i) {
    }
}
