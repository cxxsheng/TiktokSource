package com.ss.android.ugc.aweme.feed.tag.template.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class TemplateTagImagesStyleLayout {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TemplateTagImagesStyleLayout[] $VALUES;
    public static final TemplateTagImagesStyleLayout LAYOUT_STACK;
    public final int value = 0;

    public static EnumEntries<TemplateTagImagesStyleLayout> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TemplateTagImagesStyleLayout[] values() {
        return (TemplateTagImagesStyleLayout[]) $VALUES.clone();
    }

    static {
        TemplateTagImagesStyleLayout templateTagImagesStyleLayout = new TemplateTagImagesStyleLayout();
        LAYOUT_STACK = templateTagImagesStyleLayout;
        TemplateTagImagesStyleLayout[] templateTagImagesStyleLayoutArr = {templateTagImagesStyleLayout};
        $VALUES = templateTagImagesStyleLayoutArr;
        $ENTRIES = EnumEntriesKt.enumEntries(templateTagImagesStyleLayoutArr);
    }

    public static TemplateTagImagesStyleLayout valueOf(String str) {
        return (TemplateTagImagesStyleLayout) Enum.valueOf(TemplateTagImagesStyleLayout.class, str);
    }
}
