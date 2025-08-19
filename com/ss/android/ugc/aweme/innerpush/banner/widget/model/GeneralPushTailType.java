package com.ss.android.ugc.aweme.innerpush.banner.widget.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class GeneralPushTailType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GeneralPushTailType[] $VALUES;
    public final int value;
    public static final GeneralPushTailType NONE = new GeneralPushTailType("NONE", 0, 0);
    public static final GeneralPushTailType ARROW = new GeneralPushTailType("ARROW", 1, 1);
    public static final GeneralPushTailType TEXT = new GeneralPushTailType("TEXT", 2, 2);
    public static final GeneralPushTailType ICON = new GeneralPushTailType("ICON", 3, 3);
    public static final GeneralPushTailType COVER = new GeneralPushTailType("COVER", 4, 4);
    public static final GeneralPushTailType CIRCLE = new GeneralPushTailType("CIRCLE", 5, 5);

    public static final /* synthetic */ GeneralPushTailType[] $values() {
        return new GeneralPushTailType[]{NONE, ARROW, TEXT, ICON, COVER, CIRCLE};
    }

    public static EnumEntries<GeneralPushTailType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static GeneralPushTailType[] values() {
        return (GeneralPushTailType[]) $VALUES.clone();
    }

    static {
        GeneralPushTailType[] generalPushTailTypeArr$values = $values();
        $VALUES = generalPushTailTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(generalPushTailTypeArr$values);
    }

    public static GeneralPushTailType valueOf(String str) {
        return (GeneralPushTailType) Enum.valueOf(GeneralPushTailType.class, str);
    }

    public GeneralPushTailType(String str, int i, int i2) {
        this.value = i2;
    }
}
