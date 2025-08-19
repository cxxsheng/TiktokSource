package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.replyemoji;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class StickType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StickType[] $VALUES;
    public static final StickType INTERACTIVE;
    public static final StickType SMALL;

    public static EnumEntries<StickType> getEntries() {
        return $ENTRIES;
    }

    public static StickType[] values() {
        return (StickType[]) $VALUES.clone();
    }

    static {
        StickType stickType = new StickType("INTERACTIVE", 0);
        INTERACTIVE = stickType;
        StickType stickType2 = new StickType("SMALL", 1);
        SMALL = stickType2;
        StickType[] stickTypeArr = {stickType, stickType2};
        $VALUES = stickTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stickTypeArr);
    }

    public static StickType valueOf(String str) {
        return (StickType) Enum.valueOf(StickType.class, str);
    }

    public StickType(String str, int i) {
    }
}
