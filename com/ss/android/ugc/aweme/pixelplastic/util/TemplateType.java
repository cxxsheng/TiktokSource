package com.ss.android.ugc.aweme.pixelplastic.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class TemplateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TemplateType[] $VALUES;
    public static final TemplateType LokiEffect;
    public static final TemplateType None;
    public static final TemplateType PixelImageTemplate;
    public static final TemplateType PixelPlastic;
    public static final TemplateType Vimo;
    public static final TemplateType Xingtu;
    public final int index;

    public static EnumEntries<TemplateType> getEntries() {
        return $ENTRIES;
    }

    public final int getIndex() {
        return this.index;
    }

    public static TemplateType[] values() {
        return (TemplateType[]) $VALUES.clone();
    }

    static {
        TemplateType templateType = new TemplateType("None", 0, 0);
        None = templateType;
        TemplateType templateType2 = new TemplateType("LokiEffect", 1, 1);
        LokiEffect = templateType2;
        TemplateType templateType3 = new TemplateType("Xingtu", 2, 2);
        Xingtu = templateType3;
        TemplateType templateType4 = new TemplateType("Vimo", 3, 3);
        Vimo = templateType4;
        TemplateType templateType5 = new TemplateType("PixelPlastic", 4, 4);
        PixelPlastic = templateType5;
        TemplateType templateType6 = new TemplateType("PixelImageTemplate", 5, 5);
        PixelImageTemplate = templateType6;
        TemplateType[] templateTypeArr = {templateType, templateType2, templateType3, templateType4, templateType5, templateType6};
        $VALUES = templateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(templateTypeArr);
    }

    public static TemplateType valueOf(String str) {
        return (TemplateType) Enum.valueOf(TemplateType.class, str);
    }

    public TemplateType(String str, int i, int i2) {
        this.index = i2;
    }
}
