package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class StyleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StyleType[] $VALUES;
    public static final StyleType MULTI_SPEED;
    public static final StyleType NORMAL;
    public static final StyleType REVERT;
    public static final StyleType SEEKBAR;
    public static final StyleType WEAKEN;

    public static EnumEntries<StyleType> getEntries() {
        return $ENTRIES;
    }

    public static StyleType[] values() {
        return (StyleType[]) $VALUES.clone();
    }

    static {
        StyleType styleType = new StyleType("MULTI_SPEED", 0);
        MULTI_SPEED = styleType;
        StyleType styleType2 = new StyleType("NORMAL", 1);
        NORMAL = styleType2;
        StyleType styleType3 = new StyleType("WEAKEN", 2);
        WEAKEN = styleType3;
        StyleType styleType4 = new StyleType("SEEKBAR", 3);
        SEEKBAR = styleType4;
        StyleType styleType5 = new StyleType("REVERT", 4);
        REVERT = styleType5;
        StyleType[] styleTypeArr = {styleType, styleType2, styleType3, styleType4, styleType5};
        $VALUES = styleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(styleTypeArr);
    }

    public static StyleType valueOf(String str) {
        return (StyleType) Enum.valueOf(StyleType.class, str);
    }

    public StyleType(String str, int i) {
    }
}
