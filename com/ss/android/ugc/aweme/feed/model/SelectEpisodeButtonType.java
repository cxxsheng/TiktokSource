package com.ss.android.ugc.aweme.feed.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SelectEpisodeButtonType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SelectEpisodeButtonType[] $VALUES;
    public static final SelectEpisodeButtonType LVIDEO_EPISODE;
    public static final SelectEpisodeButtonType UNKNOWN;
    public final int type;

    public static EnumEntries<SelectEpisodeButtonType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static SelectEpisodeButtonType[] values() {
        return (SelectEpisodeButtonType[]) $VALUES.clone();
    }

    static {
        SelectEpisodeButtonType selectEpisodeButtonType = new SelectEpisodeButtonType("UNKNOWN", 0, 0);
        UNKNOWN = selectEpisodeButtonType;
        SelectEpisodeButtonType selectEpisodeButtonType2 = new SelectEpisodeButtonType("LVIDEO_EPISODE", 1, 1);
        LVIDEO_EPISODE = selectEpisodeButtonType2;
        SelectEpisodeButtonType[] selectEpisodeButtonTypeArr = {selectEpisodeButtonType, selectEpisodeButtonType2};
        $VALUES = selectEpisodeButtonTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(selectEpisodeButtonTypeArr);
    }

    public static SelectEpisodeButtonType valueOf(String str) {
        return (SelectEpisodeButtonType) Enum.valueOf(SelectEpisodeButtonType.class, str);
    }

    public SelectEpisodeButtonType(String str, int i, int i2) {
        this.type = i2;
    }
}
