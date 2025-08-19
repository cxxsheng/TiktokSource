package com.ss.android.ugc.aweme.comment.adapter.vh.components.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class ElementComponentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ElementComponentType[] $VALUES;
    public static final ElementComponentType BURY;
    public static final ElementComponentType DIGG;
    public static final ElementComponentType SHARE;
    public static final ElementComponentType UNDEFINED;
    public final boolean defaultVisible;
    public final int position;

    public static EnumEntries<ElementComponentType> getEntries() {
        return $ENTRIES;
    }

    public final boolean getDefaultVisible() {
        return this.defaultVisible;
    }

    public final int getPosition() {
        return this.position;
    }

    public static ElementComponentType[] values() {
        return (ElementComponentType[]) $VALUES.clone();
    }

    static {
        ElementComponentType elementComponentType = new ElementComponentType("UNDEFINED", 0, 0, false);
        UNDEFINED = elementComponentType;
        ElementComponentType elementComponentType2 = new ElementComponentType("DIGG", 1, 1, true);
        DIGG = elementComponentType2;
        ElementComponentType elementComponentType3 = new ElementComponentType("BURY", 2, 0, true);
        BURY = elementComponentType3;
        ElementComponentType elementComponentType4 = new ElementComponentType("SHARE", 3, 0, false);
        SHARE = elementComponentType4;
        ElementComponentType[] elementComponentTypeArr = {elementComponentType, elementComponentType2, elementComponentType3, elementComponentType4};
        $VALUES = elementComponentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(elementComponentTypeArr);
    }

    public static ElementComponentType valueOf(String str) {
        return (ElementComponentType) Enum.valueOf(ElementComponentType.class, str);
    }

    public ElementComponentType(String str, int i, int i2, boolean z) {
        this.position = i2;
        this.defaultVisible = z;
    }
}
