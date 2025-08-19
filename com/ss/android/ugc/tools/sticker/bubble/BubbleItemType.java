package com.ss.android.ugc.tools.sticker.bubble;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class BubbleItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BubbleItemType[] $VALUES;
    public static final BubbleItemType DELETE;
    public static final BubbleItemType EDIT;
    public static final BubbleItemType EDIT_SUBTITLE;
    public static final BubbleItemType PIN;
    public static final BubbleItemType PLAY_VIDEO;
    public static final BubbleItemType READ_TEXT;
    public static final BubbleItemType SET_TIME_RANGE;

    public static EnumEntries<BubbleItemType> getEntries() {
        return $ENTRIES;
    }

    public static BubbleItemType[] values() {
        return (BubbleItemType[]) $VALUES.clone();
    }

    static {
        BubbleItemType bubbleItemType = new BubbleItemType("EDIT", 0);
        EDIT = bubbleItemType;
        BubbleItemType bubbleItemType2 = new BubbleItemType("READ_TEXT", 1);
        READ_TEXT = bubbleItemType2;
        BubbleItemType bubbleItemType3 = new BubbleItemType("SET_TIME_RANGE", 2);
        SET_TIME_RANGE = bubbleItemType3;
        BubbleItemType bubbleItemType4 = new BubbleItemType("DELETE", 3);
        DELETE = bubbleItemType4;
        BubbleItemType bubbleItemType5 = new BubbleItemType("PIN", 4);
        PIN = bubbleItemType5;
        BubbleItemType bubbleItemType6 = new BubbleItemType("PLAY_VIDEO", 5);
        PLAY_VIDEO = bubbleItemType6;
        BubbleItemType bubbleItemType7 = new BubbleItemType("EDIT_SUBTITLE", 6);
        EDIT_SUBTITLE = bubbleItemType7;
        BubbleItemType[] bubbleItemTypeArr = {bubbleItemType, bubbleItemType2, bubbleItemType3, bubbleItemType4, bubbleItemType5, bubbleItemType6, bubbleItemType7};
        $VALUES = bubbleItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bubbleItemTypeArr);
    }

    public static BubbleItemType valueOf(String str) {
        return (BubbleItemType) Enum.valueOf(BubbleItemType.class, str);
    }

    public BubbleItemType(String str, int i) {
    }
}
