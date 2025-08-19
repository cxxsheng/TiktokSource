package com.ss.android.ugc.aweme.feed.tag.template.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class TemplateTagImageStyleShape {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TemplateTagImageStyleShape[] $VALUES;
    public static final TemplateTagImageStyleShape SHAPE_CIRCLE;
    public static final TemplateTagImageStyleShape SHAPE_ORIGIN;
    public final int value;

    public static EnumEntries<TemplateTagImageStyleShape> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TemplateTagImageStyleShape[] values() {
        return (TemplateTagImageStyleShape[]) $VALUES.clone();
    }

    static {
        TemplateTagImageStyleShape templateTagImageStyleShape = new TemplateTagImageStyleShape("SHAPE_ORIGIN", 0, 0);
        SHAPE_ORIGIN = templateTagImageStyleShape;
        TemplateTagImageStyleShape templateTagImageStyleShape2 = new TemplateTagImageStyleShape("SHAPE_CIRCLE", 1, 1);
        SHAPE_CIRCLE = templateTagImageStyleShape2;
        TemplateTagImageStyleShape[] templateTagImageStyleShapeArr = {templateTagImageStyleShape, templateTagImageStyleShape2};
        $VALUES = templateTagImageStyleShapeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(templateTagImageStyleShapeArr);
    }

    public static TemplateTagImageStyleShape valueOf(String str) {
        return (TemplateTagImageStyleShape) Enum.valueOf(TemplateTagImageStyleShape.class, str);
    }

    public TemplateTagImageStyleShape(String str, int i, int i2) {
        this.value = i2;
    }
}
