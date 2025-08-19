package com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.players;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class PlaySourceRacePolicy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlaySourceRacePolicy[] $VALUES;
    public static final PlaySourceRacePolicy DISCARD;
    public static final PlaySourceRacePolicy InQueue;
    public static final PlaySourceRacePolicy InQueue_SEIZE;
    public static final PlaySourceRacePolicy MERGE_SEIZE;
    public static final PlaySourceRacePolicy SEIZE;

    public static EnumEntries<PlaySourceRacePolicy> getEntries() {
        return $ENTRIES;
    }

    public static PlaySourceRacePolicy[] values() {
        return (PlaySourceRacePolicy[]) $VALUES.clone();
    }

    static {
        PlaySourceRacePolicy playSourceRacePolicy = new PlaySourceRacePolicy("InQueue", 0);
        InQueue = playSourceRacePolicy;
        PlaySourceRacePolicy playSourceRacePolicy2 = new PlaySourceRacePolicy("DISCARD", 1);
        DISCARD = playSourceRacePolicy2;
        PlaySourceRacePolicy playSourceRacePolicy3 = new PlaySourceRacePolicy("SEIZE", 2);
        SEIZE = playSourceRacePolicy3;
        PlaySourceRacePolicy playSourceRacePolicy4 = new PlaySourceRacePolicy("MERGE_SEIZE", 3);
        MERGE_SEIZE = playSourceRacePolicy4;
        PlaySourceRacePolicy playSourceRacePolicy5 = new PlaySourceRacePolicy("InQueue_SEIZE", 4);
        InQueue_SEIZE = playSourceRacePolicy5;
        PlaySourceRacePolicy[] playSourceRacePolicyArr = {playSourceRacePolicy, playSourceRacePolicy2, playSourceRacePolicy3, playSourceRacePolicy4, playSourceRacePolicy5};
        $VALUES = playSourceRacePolicyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playSourceRacePolicyArr);
    }

    public static PlaySourceRacePolicy valueOf(String str) {
        return (PlaySourceRacePolicy) Enum.valueOf(PlaySourceRacePolicy.class, str);
    }

    public PlaySourceRacePolicy(String str, int i) {
    }
}
