package com.bytedance.gamecp.cloudgame_impl.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class ProgressDataSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProgressDataSource[] $VALUES;
    public static final ProgressDataSource DEFAULT;
    public static final ProgressDataSource DOWNLOADED;
    public static final ProgressDataSource INSTALLED;
    public static final ProgressDataSource PAUSE;
    public final int value;

    public static EnumEntries<ProgressDataSource> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ProgressDataSource[] values() {
        return (ProgressDataSource[]) $VALUES.clone();
    }

    static {
        ProgressDataSource progressDataSource = new ProgressDataSource("DEFAULT", 0, 0);
        DEFAULT = progressDataSource;
        ProgressDataSource progressDataSource2 = new ProgressDataSource("PAUSE", 1, 1);
        PAUSE = progressDataSource2;
        ProgressDataSource progressDataSource3 = new ProgressDataSource("DOWNLOADED", 2, 2);
        DOWNLOADED = progressDataSource3;
        ProgressDataSource progressDataSource4 = new ProgressDataSource("INSTALLED", 3, 3);
        INSTALLED = progressDataSource4;
        ProgressDataSource[] progressDataSourceArr = {progressDataSource, progressDataSource2, progressDataSource3, progressDataSource4};
        $VALUES = progressDataSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(progressDataSourceArr);
    }

    public static ProgressDataSource valueOf(String str) {
        return (ProgressDataSource) Enum.valueOf(ProgressDataSource.class, str);
    }

    public ProgressDataSource(String str, int i, int i2) {
        this.value = i2;
    }
}
