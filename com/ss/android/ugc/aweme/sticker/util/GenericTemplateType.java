package com.ss.android.ugc.aweme.sticker.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class GenericTemplateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GenericTemplateType[] $VALUES;
    public static final GenericTemplateType LokiEffect;
    public static final GenericTemplateType None;
    public static final GenericTemplateType PixelImageTemplate;
    public static final GenericTemplateType PixelPlastic;
    public static final GenericTemplateType Vimo;
    public static final GenericTemplateType Xingtu;
    public final int index;

    public static EnumEntries<GenericTemplateType> getEntries() {
        return $ENTRIES;
    }

    public final int getIndex() {
        return this.index;
    }

    public static GenericTemplateType[] values() {
        return (GenericTemplateType[]) $VALUES.clone();
    }

    static {
        GenericTemplateType genericTemplateType = new GenericTemplateType("None", 0, 0);
        None = genericTemplateType;
        GenericTemplateType genericTemplateType2 = new GenericTemplateType("LokiEffect", 1, 1);
        LokiEffect = genericTemplateType2;
        GenericTemplateType genericTemplateType3 = new GenericTemplateType("Xingtu", 2, 2);
        Xingtu = genericTemplateType3;
        GenericTemplateType genericTemplateType4 = new GenericTemplateType("Vimo", 3, 3);
        Vimo = genericTemplateType4;
        GenericTemplateType genericTemplateType5 = new GenericTemplateType("PixelPlastic", 4, 4);
        PixelPlastic = genericTemplateType5;
        GenericTemplateType genericTemplateType6 = new GenericTemplateType("PixelImageTemplate", 5, 5);
        PixelImageTemplate = genericTemplateType6;
        GenericTemplateType[] genericTemplateTypeArr = {genericTemplateType, genericTemplateType2, genericTemplateType3, genericTemplateType4, genericTemplateType5, genericTemplateType6};
        $VALUES = genericTemplateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(genericTemplateTypeArr);
    }

    public static GenericTemplateType valueOf(String str) {
        return (GenericTemplateType) Enum.valueOf(GenericTemplateType.class, str);
    }

    public GenericTemplateType(String str, int i, int i2) {
        this.index = i2;
    }
}
