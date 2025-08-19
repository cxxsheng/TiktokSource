package com.ss.android.ugc.aweme.closefriends.aggregation.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class MomentLoadDirection {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MomentLoadDirection[] $VALUES;
    public static final MomentLoadDirection LOAD_MORE;
    public static final MomentLoadDirection LOAD_PRE;
    public final int value;

    public static EnumEntries<MomentLoadDirection> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MomentLoadDirection[] values() {
        return (MomentLoadDirection[]) $VALUES.clone();
    }

    static {
        MomentLoadDirection momentLoadDirection = new MomentLoadDirection("LOAD_MORE", 0, 1);
        LOAD_MORE = momentLoadDirection;
        MomentLoadDirection momentLoadDirection2 = new MomentLoadDirection("LOAD_PRE", 1, 2);
        LOAD_PRE = momentLoadDirection2;
        MomentLoadDirection[] momentLoadDirectionArr = {momentLoadDirection, momentLoadDirection2};
        $VALUES = momentLoadDirectionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(momentLoadDirectionArr);
    }

    public static MomentLoadDirection valueOf(String str) {
        return (MomentLoadDirection) Enum.valueOf(MomentLoadDirection.class, str);
    }

    public MomentLoadDirection(String str, int i, int i2) {
        this.value = i2;
    }
}
