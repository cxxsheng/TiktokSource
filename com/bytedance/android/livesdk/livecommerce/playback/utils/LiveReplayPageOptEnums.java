package com.bytedance.android.livesdk.livecommerce.playback.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class LiveReplayPageOptEnums {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveReplayPageOptEnums[] $VALUES;
    public static final LiveReplayPageOptEnums DEFAULT;
    public static final LiveReplayPageOptEnums MULTI_CARD;
    public static final LiveReplayPageOptEnums SINGLE_CARD;
    public final int trial;

    public static EnumEntries<LiveReplayPageOptEnums> getEntries() {
        return $ENTRIES;
    }

    public final int getTrial() {
        return this.trial;
    }

    public static LiveReplayPageOptEnums[] values() {
        return (LiveReplayPageOptEnums[]) $VALUES.clone();
    }

    static {
        LiveReplayPageOptEnums liveReplayPageOptEnums = new LiveReplayPageOptEnums("DEFAULT", 0, 0);
        DEFAULT = liveReplayPageOptEnums;
        LiveReplayPageOptEnums liveReplayPageOptEnums2 = new LiveReplayPageOptEnums("SINGLE_CARD", 1, 1);
        SINGLE_CARD = liveReplayPageOptEnums2;
        LiveReplayPageOptEnums liveReplayPageOptEnums3 = new LiveReplayPageOptEnums("MULTI_CARD", 2, 2);
        MULTI_CARD = liveReplayPageOptEnums3;
        LiveReplayPageOptEnums[] liveReplayPageOptEnumsArr = {liveReplayPageOptEnums, liveReplayPageOptEnums2, liveReplayPageOptEnums3};
        $VALUES = liveReplayPageOptEnumsArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveReplayPageOptEnumsArr);
    }

    public static LiveReplayPageOptEnums valueOf(String str) {
        return (LiveReplayPageOptEnums) Enum.valueOf(LiveReplayPageOptEnums.class, str);
    }

    public LiveReplayPageOptEnums(String str, int i, int i2) {
        this.trial = i2;
    }
}
