package com.bytedance.android.xr.fusion.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class InteractState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InteractState[] $VALUES;
    public static final InteractState EFFECT_GAME;
    public static final InteractState FEED_SHARE;
    public static final InteractState OFF;
    public final int value;

    public static EnumEntries<InteractState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static InteractState[] values() {
        return (InteractState[]) $VALUES.clone();
    }

    static {
        InteractState interactState = new InteractState("OFF", 0, 0);
        OFF = interactState;
        InteractState interactState2 = new InteractState("FEED_SHARE", 1, 1);
        FEED_SHARE = interactState2;
        InteractState interactState3 = new InteractState("EFFECT_GAME", 2, 2);
        EFFECT_GAME = interactState3;
        InteractState[] interactStateArr = {interactState, interactState2, interactState3};
        $VALUES = interactStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interactStateArr);
    }

    public static InteractState valueOf(String str) {
        return (InteractState) Enum.valueOf(InteractState.class, str);
    }

    public InteractState(String str, int i, int i2) {
        this.value = i2;
    }
}
