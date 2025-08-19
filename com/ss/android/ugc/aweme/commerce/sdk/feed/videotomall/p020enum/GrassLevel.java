package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class GrassLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GrassLevel[] $VALUES;
    public static final GrassLevel GRASS_NORMAL;
    public static final GrassLevel GRASS_STRONG;
    public final String level;

    public static EnumEntries<GrassLevel> getEntries() {
        return $ENTRIES;
    }

    public final String getLevel() {
        return this.level;
    }

    public static GrassLevel[] values() {
        return (GrassLevel[]) $VALUES.clone();
    }

    static {
        GrassLevel grassLevel = new GrassLevel("GRASS_NORMAL", 0, ProfileManager.VERSION);
        GRASS_NORMAL = grassLevel;
        GrassLevel grassLevel2 = new GrassLevel("GRASS_STRONG", 1, "2");
        GRASS_STRONG = grassLevel2;
        GrassLevel[] grassLevelArr = {grassLevel, grassLevel2};
        $VALUES = grassLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(grassLevelArr);
    }

    public static GrassLevel valueOf(String str) {
        return (GrassLevel) Enum.valueOf(GrassLevel.class, str);
    }

    public GrassLevel(String str, int i, String str2) {
        this.level = str2;
    }
}
