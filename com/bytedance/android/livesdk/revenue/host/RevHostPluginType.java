package com.bytedance.android.livesdk.revenue.host;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes46.dex */
public final class RevHostPluginType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevHostPluginType[] $VALUES;
    public static final RevHostPluginType LITE_PLAYER_CONTAINER;
    public static final RevHostPluginType LivePcdnDouyin;
    public static final RevHostPluginType Player;
    public static final RevHostPluginType XGPlayer;

    public static EnumEntries<RevHostPluginType> getEntries() {
        return $ENTRIES;
    }

    public static RevHostPluginType[] values() {
        return (RevHostPluginType[]) $VALUES.clone();
    }

    static {
        RevHostPluginType revHostPluginType = new RevHostPluginType("Player", 0);
        Player = revHostPluginType;
        RevHostPluginType revHostPluginType2 = new RevHostPluginType("XGPlayer", 1);
        XGPlayer = revHostPluginType2;
        RevHostPluginType revHostPluginType3 = new RevHostPluginType("LITE_PLAYER_CONTAINER", 2);
        LITE_PLAYER_CONTAINER = revHostPluginType3;
        RevHostPluginType revHostPluginType4 = new RevHostPluginType("LivePcdnDouyin", 3);
        LivePcdnDouyin = revHostPluginType4;
        RevHostPluginType[] revHostPluginTypeArr = {revHostPluginType, revHostPluginType2, revHostPluginType3, revHostPluginType4};
        $VALUES = revHostPluginTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revHostPluginTypeArr);
    }

    public static RevHostPluginType valueOf(String str) {
        return (RevHostPluginType) Enum.valueOf(RevHostPluginType.class, str);
    }

    public RevHostPluginType(String str, int i) {
    }
}
