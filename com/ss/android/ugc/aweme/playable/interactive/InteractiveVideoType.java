package com.ss.android.ugc.aweme.playable.interactive;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class InteractiveVideoType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InteractiveVideoType[] $VALUES;
    public static final InteractiveVideoType END;
    public static final InteractiveVideoType GENERAL;
    public static final InteractiveVideoType LOOP;
    public static final InteractiveVideoType START;
    public final int value;

    public static EnumEntries<InteractiveVideoType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static InteractiveVideoType[] values() {
        return (InteractiveVideoType[]) $VALUES.clone();
    }

    static {
        InteractiveVideoType interactiveVideoType = new InteractiveVideoType("START", 0, 1);
        START = interactiveVideoType;
        InteractiveVideoType interactiveVideoType2 = new InteractiveVideoType("GENERAL", 1, 2);
        GENERAL = interactiveVideoType2;
        InteractiveVideoType interactiveVideoType3 = new InteractiveVideoType("LOOP", 2, 3);
        LOOP = interactiveVideoType3;
        InteractiveVideoType interactiveVideoType4 = new InteractiveVideoType("END", 3, 4);
        END = interactiveVideoType4;
        InteractiveVideoType[] interactiveVideoTypeArr = {interactiveVideoType, interactiveVideoType2, interactiveVideoType3, interactiveVideoType4};
        $VALUES = interactiveVideoTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interactiveVideoTypeArr);
    }

    public static InteractiveVideoType valueOf(String str) {
        return (InteractiveVideoType) Enum.valueOf(InteractiveVideoType.class, str);
    }

    public InteractiveVideoType(String str, int i, int i2) {
        this.value = i2;
    }
}
