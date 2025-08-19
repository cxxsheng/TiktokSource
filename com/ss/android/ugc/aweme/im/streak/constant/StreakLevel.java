package com.ss.android.ugc.aweme.im.streak.constant;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class StreakLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StreakLevel[] $VALUES;
    public static final StreakLevel LEVEL_BLUE;
    public static final StreakLevel LEVEL_CLOSE_FRIEND;
    public static final StreakLevel LEVEL_GRAY;
    public static final StreakLevel LEVEL_GREEN;
    public static final StreakLevel LEVEL_NEW_FRIEND;
    public static final StreakLevel LEVEL_NORMAL;
    public static final StreakLevel LEVEL_NO_LEVEL;
    public static final StreakLevel LEVEL_PURPLE;
    public static final StreakLevel LEVEL_RECOVER_NORMAL;
    public static final StreakLevel LEVEL_TO_RECOVER;
    public final String level;

    public static EnumEntries<StreakLevel> getEntries() {
        return $ENTRIES;
    }

    public final String getLevel() {
        return this.level;
    }

    public static StreakLevel[] values() {
        return (StreakLevel[]) $VALUES.clone();
    }

    static {
        StreakLevel streakLevel = new StreakLevel("LEVEL_NO_LEVEL", 0, "noValue");
        LEVEL_NO_LEVEL = streakLevel;
        StreakLevel streakLevel2 = new StreakLevel("LEVEL_NORMAL", 1, LiveAudienceAvatarConfig.DEFAULT);
        LEVEL_NORMAL = streakLevel2;
        StreakLevel streakLevel3 = new StreakLevel("LEVEL_GRAY", 2, "gray");
        LEVEL_GRAY = streakLevel3;
        StreakLevel streakLevel4 = new StreakLevel("LEVEL_GREEN", 3, "green");
        LEVEL_GREEN = streakLevel4;
        StreakLevel streakLevel5 = new StreakLevel("LEVEL_PURPLE", 4, "purple");
        LEVEL_PURPLE = streakLevel5;
        StreakLevel streakLevel6 = new StreakLevel("LEVEL_BLUE", 5, "blue");
        LEVEL_BLUE = streakLevel6;
        StreakLevel streakLevel7 = new StreakLevel("LEVEL_CLOSE_FRIEND", 6, "closeFriend");
        LEVEL_CLOSE_FRIEND = streakLevel7;
        StreakLevel streakLevel8 = new StreakLevel("LEVEL_NEW_FRIEND", 7, "new_friend");
        LEVEL_NEW_FRIEND = streakLevel8;
        StreakLevel streakLevel9 = new StreakLevel("LEVEL_RECOVER_NORMAL", 8, "recover_normal");
        LEVEL_RECOVER_NORMAL = streakLevel9;
        StreakLevel streakLevel10 = new StreakLevel("LEVEL_TO_RECOVER", 9, "to_recover");
        LEVEL_TO_RECOVER = streakLevel10;
        StreakLevel[] streakLevelArr = {streakLevel, streakLevel2, streakLevel3, streakLevel4, streakLevel5, streakLevel6, streakLevel7, streakLevel8, streakLevel9, streakLevel10};
        $VALUES = streakLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(streakLevelArr);
    }

    public static StreakLevel valueOf(String str) {
        return (StreakLevel) Enum.valueOf(StreakLevel.class, str);
    }

    public StreakLevel(String str, int i, String str2) {
        this.level = str2;
    }
}
