package com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class LiveSkyLightBizType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveSkyLightBizType[] $VALUES;
    public static final LiveSkyLightBizType FAKE;
    public static final LiveSkyLightBizType HISTORY_RECORD;
    public static final LiveSkyLightBizType LIVING;
    public static final LiveSkyLightBizType UNKNOWN;
    public final String desc;
    public final int type;

    public static EnumEntries<LiveSkyLightBizType> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getType() {
        return this.type;
    }

    public static LiveSkyLightBizType[] values() {
        return (LiveSkyLightBizType[]) $VALUES.clone();
    }

    static {
        LiveSkyLightBizType liveSkyLightBizType = new LiveSkyLightBizType("UNKNOWN", 0, -1, "未知业务");
        UNKNOWN = liveSkyLightBizType;
        LiveSkyLightBizType liveSkyLightBizType2 = new LiveSkyLightBizType("FAKE", 1, 0, "端上假数据");
        FAKE = liveSkyLightBizType2;
        LiveSkyLightBizType liveSkyLightBizType3 = new LiveSkyLightBizType("LIVING", 2, 1, "直播中");
        LIVING = liveSkyLightBizType3;
        LiveSkyLightBizType liveSkyLightBizType4 = new LiveSkyLightBizType("HISTORY_RECORD", 3, 2, "观看记录");
        HISTORY_RECORD = liveSkyLightBizType4;
        LiveSkyLightBizType[] liveSkyLightBizTypeArr = {liveSkyLightBizType, liveSkyLightBizType2, liveSkyLightBizType3, liveSkyLightBizType4};
        $VALUES = liveSkyLightBizTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveSkyLightBizTypeArr);
    }

    public static LiveSkyLightBizType valueOf(String str) {
        return (LiveSkyLightBizType) Enum.valueOf(LiveSkyLightBizType.class, str);
    }

    public LiveSkyLightBizType(String str, int i, int i2, String str2) {
        this.type = i2;
        this.desc = str2;
    }
}
