package com.ss.android.ugc.aweme.playlet.common;

import X.C1698160uBP;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class SeriesTabEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeriesTabEnum[] $VALUES;
    public static final C1698160uBP Companion;
    public static final SeriesTabEnum PLAYLET_RECOMMEND;
    public static final SeriesTabEnum PLAYLET_RELATIVE;
    public static final SeriesTabEnum PROFILE;
    public static final SeriesTabEnum SELECT_EPISODE;
    public static final SeriesTabEnum UNDEFINED;
    public final int type;
    public final String value;

    public static EnumEntries<SeriesTabEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public final String getValue() {
        return this.value;
    }

    public static SeriesTabEnum[] values() {
        return (SeriesTabEnum[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0uBP] */
    static {
        SeriesTabEnum seriesTabEnum = new SeriesTabEnum("SELECT_EPISODE", 0, "select_episode", 1);
        SELECT_EPISODE = seriesTabEnum;
        SeriesTabEnum seriesTabEnum2 = new SeriesTabEnum("PROFILE", 1, "profile", 2);
        PROFILE = seriesTabEnum2;
        SeriesTabEnum seriesTabEnum3 = new SeriesTabEnum("PLAYLET_RELATIVE", 2, "playlet_relative", 3);
        PLAYLET_RELATIVE = seriesTabEnum3;
        SeriesTabEnum seriesTabEnum4 = new SeriesTabEnum("PLAYLET_RECOMMEND", 3, "playlet_recommend", 4);
        PLAYLET_RECOMMEND = seriesTabEnum4;
        SeriesTabEnum seriesTabEnum5 = new SeriesTabEnum("UNDEFINED", 4, "undefined", -1);
        UNDEFINED = seriesTabEnum5;
        SeriesTabEnum[] seriesTabEnumArr = {seriesTabEnum, seriesTabEnum2, seriesTabEnum3, seriesTabEnum4, seriesTabEnum5};
        $VALUES = seriesTabEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seriesTabEnumArr);
        Companion = new Object() { // from class: X.0uBP
        };
    }

    public static SeriesTabEnum valueOf(String str) {
        return (SeriesTabEnum) Enum.valueOf(SeriesTabEnum.class, str);
    }

    public SeriesTabEnum(String str, int i, String str2, int i2) {
        this.value = str2;
        this.type = i2;
    }
}
