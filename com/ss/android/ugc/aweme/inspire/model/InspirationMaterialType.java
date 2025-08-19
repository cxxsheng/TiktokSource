package com.ss.android.ugc.aweme.inspire.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class InspirationMaterialType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InspirationMaterialType[] $VALUES;
    public static final InspirationMaterialType AigcEffect;
    public static final InspirationMaterialType Effect;
    public static final InspirationMaterialType ImageTemplate;
    public static final InspirationMaterialType UlikeTemplate;
    public static final InspirationMaterialType UlikeVimoTemplate;
    public static final InspirationMaterialType VideoTemplatePixel;
    public static final InspirationMaterialType VideoTemplateVimo;
    public static final InspirationMaterialType VideoTemplateXingTu;
    public final int type;

    public static EnumEntries<InspirationMaterialType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static InspirationMaterialType[] values() {
        return (InspirationMaterialType[]) $VALUES.clone();
    }

    static {
        InspirationMaterialType inspirationMaterialType = new InspirationMaterialType("Effect", 0, 1);
        Effect = inspirationMaterialType;
        InspirationMaterialType inspirationMaterialType2 = new InspirationMaterialType("VideoTemplateXingTu", 1, 2);
        VideoTemplateXingTu = inspirationMaterialType2;
        InspirationMaterialType inspirationMaterialType3 = new InspirationMaterialType("VideoTemplateVimo", 2, 3);
        VideoTemplateVimo = inspirationMaterialType3;
        InspirationMaterialType inspirationMaterialType4 = new InspirationMaterialType("VideoTemplatePixel", 3, 4);
        VideoTemplatePixel = inspirationMaterialType4;
        InspirationMaterialType inspirationMaterialType5 = new InspirationMaterialType("ImageTemplate", 4, 5);
        ImageTemplate = inspirationMaterialType5;
        InspirationMaterialType inspirationMaterialType6 = new InspirationMaterialType("AigcEffect", 5, 6);
        AigcEffect = inspirationMaterialType6;
        InspirationMaterialType inspirationMaterialType7 = new InspirationMaterialType("UlikeTemplate", 6, 7);
        UlikeTemplate = inspirationMaterialType7;
        InspirationMaterialType inspirationMaterialType8 = new InspirationMaterialType("UlikeVimoTemplate", 7, 8);
        UlikeVimoTemplate = inspirationMaterialType8;
        InspirationMaterialType[] inspirationMaterialTypeArr = {inspirationMaterialType, inspirationMaterialType2, inspirationMaterialType3, inspirationMaterialType4, inspirationMaterialType5, inspirationMaterialType6, inspirationMaterialType7, inspirationMaterialType8};
        $VALUES = inspirationMaterialTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inspirationMaterialTypeArr);
    }

    public static InspirationMaterialType valueOf(String str) {
        return (InspirationMaterialType) Enum.valueOf(InspirationMaterialType.class, str);
    }

    public InspirationMaterialType(String str, int i, int i2) {
        this.type = i2;
    }
}
