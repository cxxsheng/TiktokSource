package com.ss.android.ugc.aweme.backflow.command.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class RecordStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecordStage[] $VALUES;
    public static final RecordStage BEFORE_READ_ALBUM;
    public static final RecordStage BEF_PATTERN;
    public static final RecordStage BEF_READ;
    public static final RecordStage EXTRA;
    public static final RecordStage FEED_LOAD;
    public static final RecordStage READ;
    public static final RecordStage SHOW;
    public static final RecordStage START_INIT;
    public static final RecordStage TRANS;
    public final String value;

    public static EnumEntries<RecordStage> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static RecordStage[] values() {
        return (RecordStage[]) $VALUES.clone();
    }

    static {
        RecordStage recordStage = new RecordStage("FEED_LOAD", 0, "feed_load");
        FEED_LOAD = recordStage;
        RecordStage recordStage2 = new RecordStage("START_INIT", 1, "start_init");
        START_INIT = recordStage2;
        RecordStage recordStage3 = new RecordStage("BEF_PATTERN", 2, "before_pattern");
        BEF_PATTERN = recordStage3;
        RecordStage recordStage4 = new RecordStage("BEF_READ", 3, "before_read");
        BEF_READ = recordStage4;
        RecordStage recordStage5 = new RecordStage("READ", 4, "read");
        READ = recordStage5;
        RecordStage recordStage6 = new RecordStage("EXTRA", 5, "extracted");
        EXTRA = recordStage6;
        RecordStage recordStage7 = new RecordStage("BEFORE_READ_ALBUM", 6, "before_album");
        BEFORE_READ_ALBUM = recordStage7;
        RecordStage recordStage8 = new RecordStage("TRANS", 7, "trans");
        TRANS = recordStage8;
        RecordStage recordStage9 = new RecordStage("SHOW", 8, "transferred");
        SHOW = recordStage9;
        RecordStage[] recordStageArr = {recordStage, recordStage2, recordStage3, recordStage4, recordStage5, recordStage6, recordStage7, recordStage8, recordStage9};
        $VALUES = recordStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recordStageArr);
    }

    public static RecordStage valueOf(String str) {
        return (RecordStage) Enum.valueOf(RecordStage.class, str);
    }

    public RecordStage(String str, int i, String str2) {
        this.value = str2;
    }
}
