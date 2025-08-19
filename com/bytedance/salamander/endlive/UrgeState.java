package com.bytedance.salamander.endlive;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UrgeState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UrgeState[] $VALUES;
    public static final UrgeState UrgeStateReward;
    public static final UrgeState UrgeStateWant;
    public final long value;

    public static EnumEntries<UrgeState> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static UrgeState[] values() {
        return (UrgeState[]) $VALUES.clone();
    }

    static {
        UrgeState urgeState = new UrgeState("UrgeStateWant", 0, 0L);
        UrgeStateWant = urgeState;
        UrgeState urgeState2 = new UrgeState("UrgeStateReward", 1, 1L);
        UrgeStateReward = urgeState2;
        UrgeState[] urgeStateArr = {urgeState, urgeState2};
        $VALUES = urgeStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(urgeStateArr);
    }

    public static UrgeState valueOf(String str) {
        return (UrgeState) Enum.valueOf(UrgeState.class, str);
    }

    public UrgeState(String str, int i, long j) {
        this.value = j;
    }
}
