package com.ss.android.ugc.aweme.im.streak.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class StreakDataSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StreakDataSource[] $VALUES;
    public static final StreakDataSource FAKE_EXT_SOURCE;
    public static final StreakDataSource SERVER_EXT_SOURCE;
    public final String source;

    public static EnumEntries<StreakDataSource> getEntries() {
        return $ENTRIES;
    }

    public final String getSource() {
        return this.source;
    }

    public static StreakDataSource[] values() {
        return (StreakDataSource[]) $VALUES.clone();
    }

    static {
        StreakDataSource streakDataSource = new StreakDataSource("SERVER_EXT_SOURCE", 0, "server_ext_source");
        SERVER_EXT_SOURCE = streakDataSource;
        StreakDataSource streakDataSource2 = new StreakDataSource("FAKE_EXT_SOURCE", 1, "fake_ext_source");
        FAKE_EXT_SOURCE = streakDataSource2;
        StreakDataSource[] streakDataSourceArr = {streakDataSource, streakDataSource2};
        $VALUES = streakDataSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(streakDataSourceArr);
    }

    public static StreakDataSource valueOf(String str) {
        return (StreakDataSource) Enum.valueOf(StreakDataSource.class, str);
    }

    public StreakDataSource(String str, int i, String str2) {
        this.source = str2;
    }
}
