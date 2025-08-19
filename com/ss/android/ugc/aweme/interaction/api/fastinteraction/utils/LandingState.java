package com.ss.android.ugc.aweme.interaction.api.fastinteraction.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class LandingState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LandingState[] $VALUES;
    public static final LandingState DEFAULT;
    public static final LandingState FAST_COMMENT;
    public static final LandingState FAST_REPLY;

    public static EnumEntries<LandingState> getEntries() {
        return $ENTRIES;
    }

    public static LandingState[] values() {
        return (LandingState[]) $VALUES.clone();
    }

    static {
        LandingState landingState = new LandingState("DEFAULT", 0);
        DEFAULT = landingState;
        LandingState landingState2 = new LandingState("FAST_REPLY", 1);
        FAST_REPLY = landingState2;
        LandingState landingState3 = new LandingState("FAST_COMMENT", 2);
        FAST_COMMENT = landingState3;
        LandingState[] landingStateArr = {landingState, landingState2, landingState3};
        $VALUES = landingStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(landingStateArr);
    }

    public static LandingState valueOf(String str) {
        return (LandingState) Enum.valueOf(LandingState.class, str);
    }

    public LandingState(String str, int i) {
    }
}
