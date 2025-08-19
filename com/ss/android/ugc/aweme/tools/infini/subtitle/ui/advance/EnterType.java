package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class EnterType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EnterType[] $VALUES;
    public static final EnterType ALL;
    public static final EnterType CORNER;
    public static final EnterType EDIT;
    public static final EnterType STYLE;

    public static EnumEntries<EnterType> getEntries() {
        return $ENTRIES;
    }

    public static EnterType[] values() {
        return (EnterType[]) $VALUES.clone();
    }

    static {
        EnterType enterType = new EnterType("ALL", 0);
        ALL = enterType;
        EnterType enterType2 = new EnterType("STYLE", 1);
        STYLE = enterType2;
        EnterType enterType3 = new EnterType("EDIT", 2);
        EDIT = enterType3;
        EnterType enterType4 = new EnterType("CORNER", 3);
        CORNER = enterType4;
        EnterType[] enterTypeArr = {enterType, enterType2, enterType3, enterType4};
        $VALUES = enterTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(enterTypeArr);
    }

    public static EnterType valueOf(String str) {
        return (EnterType) Enum.valueOf(EnterType.class, str);
    }

    public EnterType(String str, int i) {
    }
}
