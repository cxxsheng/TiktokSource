package com.bytedance.android.livesdkapi.roomplayer;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class PlayerClientType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayerClientType[] $VALUES;
    public static final PlayerClientType FIRST_SHOW;
    public static final PlayerClientType NORMAL;
    public final String type;

    public static EnumEntries<PlayerClientType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static PlayerClientType[] values() {
        return (PlayerClientType[]) $VALUES.clone();
    }

    static {
        PlayerClientType playerClientType = new PlayerClientType("NORMAL", 0, LiveAudienceAvatarConfig.DEFAULT);
        NORMAL = playerClientType;
        PlayerClientType playerClientType2 = new PlayerClientType("FIRST_SHOW", 1, "vs_first_show");
        FIRST_SHOW = playerClientType2;
        PlayerClientType[] playerClientTypeArr = {playerClientType, playerClientType2};
        $VALUES = playerClientTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playerClientTypeArr);
    }

    public static PlayerClientType valueOf(String str) {
        return (PlayerClientType) Enum.valueOf(PlayerClientType.class, str);
    }

    public PlayerClientType(String str, int i, String str2) {
        this.type = str2;
    }
}
