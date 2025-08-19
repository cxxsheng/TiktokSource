package com.bytedance.ies.ugc.aweme.classroom.course.video.tips;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class TipType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TipType[] $VALUES;
    public static final TipType CHANGE_RESOLUTION;
    public static final TipType CHANGE_RESOLUTION_COMPLETE;
    public static final TipType DEFAULT;
    public static final TipType END_TRIAL;
    public static final TipType FORECAST;
    public static final TipType GUIDE_USER_SWITCH_RESOLUTION;
    public static final TipType ON_TRIAL;
    public static final TipType PLAY_END;
    public static final TipType PLAY_NEXT;
    public static final TipType START_TRIAL;
    public final int priority;

    public static EnumEntries<TipType> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static TipType[] values() {
        return (TipType[]) $VALUES.clone();
    }

    static {
        TipType tipType = new TipType("DEFAULT", 0, 1);
        DEFAULT = tipType;
        TipType tipType2 = new TipType("PLAY_NEXT", 1, 1);
        PLAY_NEXT = tipType2;
        TipType tipType3 = new TipType("PLAY_END", 2, 1);
        PLAY_END = tipType3;
        TipType tipType4 = new TipType("FORECAST", 3, 1);
        FORECAST = tipType4;
        TipType tipType5 = new TipType("GUIDE_USER_SWITCH_RESOLUTION", 4, 1);
        GUIDE_USER_SWITCH_RESOLUTION = tipType5;
        TipType tipType6 = new TipType("CHANGE_RESOLUTION", 5, 2);
        CHANGE_RESOLUTION = tipType6;
        TipType tipType7 = new TipType("CHANGE_RESOLUTION_COMPLETE", 6, 2);
        CHANGE_RESOLUTION_COMPLETE = tipType7;
        TipType tipType8 = new TipType("START_TRIAL", 7, UserPublishActiveness.INVALID_VALUE);
        START_TRIAL = tipType8;
        TipType tipType9 = new TipType("ON_TRIAL", 8, UserPublishActiveness.INVALID_VALUE);
        ON_TRIAL = tipType9;
        TipType tipType10 = new TipType("END_TRIAL", 9, UserPublishActiveness.INVALID_VALUE);
        END_TRIAL = tipType10;
        TipType[] tipTypeArr = {tipType, tipType2, tipType3, tipType4, tipType5, tipType6, tipType7, tipType8, tipType9, tipType10};
        $VALUES = tipTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tipTypeArr);
    }

    public static TipType valueOf(String str) {
        return (TipType) Enum.valueOf(TipType.class, str);
    }

    public TipType(String str, int i, int i2) {
        this.priority = i2;
    }
}
