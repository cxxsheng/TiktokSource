package com.ss.android.ugc.aweme.popview.pizza;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PopViewClickType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PopViewClickType[] $VALUES;
    public static final PopViewClickType ACCEPT;
    public static final PopViewClickType CLOSE;
    public static final PopViewClickType HOLD;
    public static final PopViewClickType OTHER;
    public final String type;

    public static EnumEntries<PopViewClickType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static PopViewClickType[] values() {
        return (PopViewClickType[]) $VALUES.clone();
    }

    static {
        PopViewClickType popViewClickType = new PopViewClickType("ACCEPT", 0, "accept");
        ACCEPT = popViewClickType;
        PopViewClickType popViewClickType2 = new PopViewClickType("HOLD", 1, "hold");
        HOLD = popViewClickType2;
        PopViewClickType popViewClickType3 = new PopViewClickType("CLOSE", 2, "close");
        CLOSE = popViewClickType3;
        PopViewClickType popViewClickType4 = new PopViewClickType("OTHER", 3, "other");
        OTHER = popViewClickType4;
        PopViewClickType[] popViewClickTypeArr = {popViewClickType, popViewClickType2, popViewClickType3, popViewClickType4};
        $VALUES = popViewClickTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(popViewClickTypeArr);
    }

    public static PopViewClickType valueOf(String str) {
        return (PopViewClickType) Enum.valueOf(PopViewClickType.class, str);
    }

    public PopViewClickType(String str, int i, String str2) {
        this.type = str2;
    }
}
