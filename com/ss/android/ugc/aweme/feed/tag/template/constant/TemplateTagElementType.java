package com.ss.android.ugc.aweme.feed.tag.template.constant;

import X.C20275914Fe;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class TemplateTagElementType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TemplateTagElementType[] $VALUES;
    public static final C20275914Fe Companion;
    public static final TemplateTagElementType IMAGE;
    public static final TemplateTagElementType MULTI_IMAGES;
    public static final TemplateTagElementType MULTI_TEXTS;
    public static final TemplateTagElementType TEXT;
    public final int value;

    public static EnumEntries<TemplateTagElementType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TemplateTagElementType[] values() {
        return (TemplateTagElementType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.14Fe] */
    static {
        TemplateTagElementType templateTagElementType = new TemplateTagElementType("TEXT", 0, 0);
        TEXT = templateTagElementType;
        TemplateTagElementType templateTagElementType2 = new TemplateTagElementType("MULTI_TEXTS", 1, 1);
        MULTI_TEXTS = templateTagElementType2;
        TemplateTagElementType templateTagElementType3 = new TemplateTagElementType("IMAGE", 2, 2);
        IMAGE = templateTagElementType3;
        TemplateTagElementType templateTagElementType4 = new TemplateTagElementType("MULTI_IMAGES", 3, 3);
        MULTI_IMAGES = templateTagElementType4;
        TemplateTagElementType[] templateTagElementTypeArr = {templateTagElementType, templateTagElementType2, templateTagElementType3, templateTagElementType4};
        $VALUES = templateTagElementTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(templateTagElementTypeArr);
        Companion = new Object() { // from class: X.14Fe
        };
    }

    public static TemplateTagElementType valueOf(String str) {
        return (TemplateTagElementType) Enum.valueOf(TemplateTagElementType.class, str);
    }

    public TemplateTagElementType(String str, int i, int i2) {
        this.value = i2;
    }
}
