package com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.header;

import X.C10AZ;
import X.C19244010Ah;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class MobType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MobType[] $VALUES;
    public static final MobType AWEME_MORE_CLICK;
    public static final C19244010Ah Companion;
    public static final MobType DOWNLOAD_IC_CLICK;
    public static final MobType FAVORITE_IC_CLICK;
    public static final MobType HISTORY_IC_CLICK;
    public static final MobType LIMITED_TIME_FREE;
    public static final MobType MORE_CLICK;
    public static final MobType NEW_YEAR_SHOW;
    public static final MobType NO_MATCH;
    public static final MobType REFRESH_CLICK;
    public static final MobType VIEW_ALL_CLICK;
    public final int type;

    public static EnumEntries<MobType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static MobType[] values() {
        return (MobType[]) $VALUES.clone();
    }

    public final String getEventName() {
        switch (C10AZ.LIZ[ordinal()]) {
            case 1:
                return "pad_history_module_click";
            case 2:
                return "pad_favourite_module_click";
            case 3:
                return "pad_download_module_click";
            case 4:
            case 7:
                return "pad_more_module_click";
            case 5:
            case 6:
                return "pad_cinema_new_year_show";
            case 8:
                return "pad_refresh_module_click";
            case 9:
                return "pad_view_all_module_click";
            case 10:
                return "pad_mob_not_defined";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.10Ah] */
    static {
        MobType mobType = new MobType("NO_MATCH", 0, -1);
        NO_MATCH = mobType;
        MobType mobType2 = new MobType("HISTORY_IC_CLICK", 1, 0);
        HISTORY_IC_CLICK = mobType2;
        MobType mobType3 = new MobType("FAVORITE_IC_CLICK", 2, 1);
        FAVORITE_IC_CLICK = mobType3;
        MobType mobType4 = new MobType("DOWNLOAD_IC_CLICK", 3, 2);
        DOWNLOAD_IC_CLICK = mobType4;
        MobType mobType5 = new MobType("MORE_CLICK", 4, 3);
        MORE_CLICK = mobType5;
        MobType mobType6 = new MobType("AWEME_MORE_CLICK", 5, 4);
        AWEME_MORE_CLICK = mobType6;
        MobType mobType7 = new MobType("VIEW_ALL_CLICK", 6, 5);
        VIEW_ALL_CLICK = mobType7;
        MobType mobType8 = new MobType("NEW_YEAR_SHOW", 7, 6);
        NEW_YEAR_SHOW = mobType8;
        MobType mobType9 = new MobType("LIMITED_TIME_FREE", 8, 7);
        LIMITED_TIME_FREE = mobType9;
        MobType mobType10 = new MobType("REFRESH_CLICK", 9, 8);
        REFRESH_CLICK = mobType10;
        MobType[] mobTypeArr = {mobType, mobType2, mobType3, mobType4, mobType5, mobType6, mobType7, mobType8, mobType9, mobType10};
        $VALUES = mobTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mobTypeArr);
        Companion = new Object() { // from class: X.10Ah
        };
    }

    public static MobType valueOf(String str) {
        return (MobType) Enum.valueOf(MobType.class, str);
    }

    public MobType(String str, int i, int i2) {
        this.type = i2;
    }
}
