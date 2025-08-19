package com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class ParagraphTextButtonType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ParagraphTextButtonType[] $VALUES;
    public static final ParagraphTextButtonType CLICK_AT;
    public static final ParagraphTextButtonType CLICK_ENTITY_WORD;
    public static final ParagraphTextButtonType CLICK_HASH_TAG;
    public static final ParagraphTextButtonType CLICK_IMAGE;
    public static final ParagraphTextButtonType CLICK_TEXT;
    public final String buttonTypeName;

    public static EnumEntries<ParagraphTextButtonType> getEntries() {
        return $ENTRIES;
    }

    public final String getButtonTypeName() {
        return this.buttonTypeName;
    }

    public static ParagraphTextButtonType[] values() {
        return (ParagraphTextButtonType[]) $VALUES.clone();
    }

    static {
        ParagraphTextButtonType paragraphTextButtonType = new ParagraphTextButtonType("CLICK_TEXT", 0, "click_text");
        CLICK_TEXT = paragraphTextButtonType;
        ParagraphTextButtonType paragraphTextButtonType2 = new ParagraphTextButtonType("CLICK_HASH_TAG", 1, "click_hashtag");
        CLICK_HASH_TAG = paragraphTextButtonType2;
        ParagraphTextButtonType paragraphTextButtonType3 = new ParagraphTextButtonType("CLICK_AT", 2, "click_at");
        CLICK_AT = paragraphTextButtonType3;
        ParagraphTextButtonType paragraphTextButtonType4 = new ParagraphTextButtonType("CLICK_IMAGE", 3, "click_image");
        CLICK_IMAGE = paragraphTextButtonType4;
        ParagraphTextButtonType paragraphTextButtonType5 = new ParagraphTextButtonType("CLICK_ENTITY_WORD", 4, "click_entity_word");
        CLICK_ENTITY_WORD = paragraphTextButtonType5;
        ParagraphTextButtonType[] paragraphTextButtonTypeArr = {paragraphTextButtonType, paragraphTextButtonType2, paragraphTextButtonType3, paragraphTextButtonType4, paragraphTextButtonType5};
        $VALUES = paragraphTextButtonTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(paragraphTextButtonTypeArr);
    }

    public static ParagraphTextButtonType valueOf(String str) {
        return (ParagraphTextButtonType) Enum.valueOf(ParagraphTextButtonType.class, str);
    }

    public ParagraphTextButtonType(String str, int i, String str2) {
        this.buttonTypeName = str2;
    }
}
