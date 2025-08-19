package com.bytedance.gamecp.cloudgame_impl.helper;

import X.C192198100z;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class CloudGamePlayType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CloudGamePlayType[] $VALUES;
    public static final C192198100z Companion;
    public static final CloudGamePlayType DEFAULT;
    public static final CloudGamePlayType INTERACTION_PLAY;
    public static final CloudGamePlayType MAP_PLAY;
    public static final CloudGamePlayType TEAM_PLAY;
    public final int type;

    public static EnumEntries<CloudGamePlayType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static CloudGamePlayType[] values() {
        return (CloudGamePlayType[]) $VALUES.clone();
    }

    static {
        CloudGamePlayType cloudGamePlayType = new CloudGamePlayType("DEFAULT", 0, 0);
        DEFAULT = cloudGamePlayType;
        CloudGamePlayType cloudGamePlayType2 = new CloudGamePlayType("MAP_PLAY", 1, 1);
        MAP_PLAY = cloudGamePlayType2;
        CloudGamePlayType cloudGamePlayType3 = new CloudGamePlayType("TEAM_PLAY", 2, 2);
        TEAM_PLAY = cloudGamePlayType3;
        CloudGamePlayType cloudGamePlayType4 = new CloudGamePlayType("INTERACTION_PLAY", 3, 3);
        INTERACTION_PLAY = cloudGamePlayType4;
        CloudGamePlayType[] cloudGamePlayTypeArr = {cloudGamePlayType, cloudGamePlayType2, cloudGamePlayType3, cloudGamePlayType4};
        $VALUES = cloudGamePlayTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cloudGamePlayTypeArr);
        Companion = new C192198100z();
    }

    public static CloudGamePlayType valueOf(String str) {
        return (CloudGamePlayType) Enum.valueOf(CloudGamePlayType.class, str);
    }

    public CloudGamePlayType(String str, int i, int i2) {
        this.type = i2;
    }
}
