package com.ss.android.ugc.aweme.feed.tag.template.constant;

import X.C1674170tYi;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class TemplateTagContainerTemplate {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TemplateTagContainerTemplate[] $VALUES;
    public static final C1674170tYi Companion;
    public static final TemplateTagContainerTemplate IMAGE;
    public static final TemplateTagContainerTemplate IMAGE_TEXT;
    public static final TemplateTagContainerTemplate IMAGE_TEXT_IMAGE;
    public static final TemplateTagContainerTemplate TEXT;
    public static final TemplateTagContainerTemplate TEXT_IMAGE;
    public final int value;

    public static EnumEntries<TemplateTagContainerTemplate> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TemplateTagContainerTemplate[] values() {
        return (TemplateTagContainerTemplate[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0tYi] */
    static {
        TemplateTagContainerTemplate templateTagContainerTemplate = new TemplateTagContainerTemplate("TEXT", 0, 0);
        TEXT = templateTagContainerTemplate;
        TemplateTagContainerTemplate templateTagContainerTemplate2 = new TemplateTagContainerTemplate("IMAGE_TEXT", 1, 1);
        IMAGE_TEXT = templateTagContainerTemplate2;
        TemplateTagContainerTemplate templateTagContainerTemplate3 = new TemplateTagContainerTemplate("IMAGE", 2, 2);
        IMAGE = templateTagContainerTemplate3;
        TemplateTagContainerTemplate templateTagContainerTemplate4 = new TemplateTagContainerTemplate("TEXT_IMAGE", 3, 3);
        TEXT_IMAGE = templateTagContainerTemplate4;
        TemplateTagContainerTemplate templateTagContainerTemplate5 = new TemplateTagContainerTemplate("IMAGE_TEXT_IMAGE", 4, 4);
        IMAGE_TEXT_IMAGE = templateTagContainerTemplate5;
        TemplateTagContainerTemplate[] templateTagContainerTemplateArr = {templateTagContainerTemplate, templateTagContainerTemplate2, templateTagContainerTemplate3, templateTagContainerTemplate4, templateTagContainerTemplate5};
        $VALUES = templateTagContainerTemplateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(templateTagContainerTemplateArr);
        Companion = new Object() { // from class: X.0tYi
        };
    }

    public static TemplateTagContainerTemplate valueOf(String str) {
        return (TemplateTagContainerTemplate) Enum.valueOf(TemplateTagContainerTemplate.class, str);
    }

    public TemplateTagContainerTemplate(String str, int i, int i2) {
        this.value = i2;
    }
}
