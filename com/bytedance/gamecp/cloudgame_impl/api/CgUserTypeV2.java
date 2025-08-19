package com.bytedance.gamecp.cloudgame_impl.api;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CgUserTypeV2 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CgUserTypeV2[] $VALUES;
    public static final CgUserTypeV2 MAP_AND_TEAM_PLAY;
    public static final CgUserTypeV2 NEW;
    public static final CgUserTypeV2 NORMAL;
    public static final CgUserTypeV2 VIP;
    public final String value;

    public static EnumEntries<CgUserTypeV2> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CgUserTypeV2[] values() {
        return (CgUserTypeV2[]) $VALUES.clone();
    }

    static {
        CgUserTypeV2 cgUserTypeV2 = new CgUserTypeV2("VIP", 0, "vip");
        VIP = cgUserTypeV2;
        CgUserTypeV2 cgUserTypeV22 = new CgUserTypeV2("NEW", 1, "new");
        NEW = cgUserTypeV22;
        CgUserTypeV2 cgUserTypeV23 = new CgUserTypeV2("NORMAL", 2, LiveAudienceAvatarConfig.DEFAULT);
        NORMAL = cgUserTypeV23;
        CgUserTypeV2 cgUserTypeV24 = new CgUserTypeV2("MAP_AND_TEAM_PLAY", 3, "map_and_team_play");
        MAP_AND_TEAM_PLAY = cgUserTypeV24;
        CgUserTypeV2[] cgUserTypeV2Arr = {cgUserTypeV2, cgUserTypeV22, cgUserTypeV23, cgUserTypeV24};
        $VALUES = cgUserTypeV2Arr;
        $ENTRIES = EnumEntriesKt.enumEntries(cgUserTypeV2Arr);
    }

    public static CgUserTypeV2 valueOf(String str) {
        return (CgUserTypeV2) Enum.valueOf(CgUserTypeV2.class, str);
    }

    public CgUserTypeV2(String str, int i, String str2) {
        this.value = str2;
    }
}
