package com.ss.android.ugc.aweme.payment.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class GuideWatchAllShowEndAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GuideWatchAllShowEndAction[] $VALUES;
    public static final GuideWatchAllShowEndAction ENTER_AND_PLAY_NEXT_EPISODE;
    public static final GuideWatchAllShowEndAction UNKNOWN;
    public final int value;

    public static EnumEntries<GuideWatchAllShowEndAction> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static GuideWatchAllShowEndAction[] values() {
        return (GuideWatchAllShowEndAction[]) $VALUES.clone();
    }

    static {
        GuideWatchAllShowEndAction guideWatchAllShowEndAction = new GuideWatchAllShowEndAction("UNKNOWN", 0, 0);
        UNKNOWN = guideWatchAllShowEndAction;
        GuideWatchAllShowEndAction guideWatchAllShowEndAction2 = new GuideWatchAllShowEndAction("ENTER_AND_PLAY_NEXT_EPISODE", 1, 1);
        ENTER_AND_PLAY_NEXT_EPISODE = guideWatchAllShowEndAction2;
        GuideWatchAllShowEndAction[] guideWatchAllShowEndActionArr = {guideWatchAllShowEndAction, guideWatchAllShowEndAction2};
        $VALUES = guideWatchAllShowEndActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(guideWatchAllShowEndActionArr);
    }

    public static GuideWatchAllShowEndAction valueOf(String str) {
        return (GuideWatchAllShowEndAction) Enum.valueOf(GuideWatchAllShowEndAction.class, str);
    }

    public GuideWatchAllShowEndAction(String str, int i, int i2) {
        this.value = i2;
    }
}
