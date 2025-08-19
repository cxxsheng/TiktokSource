package com.ss.android.ugc.aweme.commercialize.pythia;

import X.C774440UJj;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FeedAdPythiaPerfLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedAdPythiaPerfLevel[] $VALUES;
    public static final C774440UJj Companion;
    public static final FeedAdPythiaPerfLevel INSTANT;
    public static final FeedAdPythiaPerfLevel RECENT;
    public static final FeedAdPythiaPerfLevel STABLE;
    public final int level;

    public static EnumEntries<FeedAdPythiaPerfLevel> getEntries() {
        return $ENTRIES;
    }

    public final int getLevel() {
        return this.level;
    }

    public static FeedAdPythiaPerfLevel[] values() {
        return (FeedAdPythiaPerfLevel[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0UJj] */
    static {
        FeedAdPythiaPerfLevel feedAdPythiaPerfLevel = new FeedAdPythiaPerfLevel("INSTANT", 0, 0);
        INSTANT = feedAdPythiaPerfLevel;
        FeedAdPythiaPerfLevel feedAdPythiaPerfLevel2 = new FeedAdPythiaPerfLevel("RECENT", 1, 1);
        RECENT = feedAdPythiaPerfLevel2;
        FeedAdPythiaPerfLevel feedAdPythiaPerfLevel3 = new FeedAdPythiaPerfLevel("STABLE", 2, 2);
        STABLE = feedAdPythiaPerfLevel3;
        FeedAdPythiaPerfLevel[] feedAdPythiaPerfLevelArr = {feedAdPythiaPerfLevel, feedAdPythiaPerfLevel2, feedAdPythiaPerfLevel3};
        $VALUES = feedAdPythiaPerfLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedAdPythiaPerfLevelArr);
        Companion = new Object() { // from class: X.0UJj
        };
    }

    public static FeedAdPythiaPerfLevel valueOf(String str) {
        return (FeedAdPythiaPerfLevel) Enum.valueOf(FeedAdPythiaPerfLevel.class, str);
    }

    public FeedAdPythiaPerfLevel(String str, int i, int i2) {
        this.level = i2;
    }
}
