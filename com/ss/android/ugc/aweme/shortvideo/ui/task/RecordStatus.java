package com.ss.android.ugc.aweme.shortvideo.ui.task;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class RecordStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecordStatus[] $VALUES;
    public static final RecordStatus RECORD_ON_CREATE;
    public static final RecordStatus RECORD_ON_DESTROY;
    public static final RecordStatus RECORD_ON_FIRST_FRAME;
    public static final RecordStatus RECORD_ON_NONE;
    public static final RecordStatus RECORD_ON_RESUME;
    public static final RecordStatus RECORD_ON_UI_SHOW;

    public static EnumEntries<RecordStatus> getEntries() {
        return $ENTRIES;
    }

    public static RecordStatus[] values() {
        return (RecordStatus[]) $VALUES.clone();
    }

    static {
        RecordStatus recordStatus = new RecordStatus("RECORD_ON_NONE", 0);
        RECORD_ON_NONE = recordStatus;
        RecordStatus recordStatus2 = new RecordStatus("RECORD_ON_CREATE", 1);
        RECORD_ON_CREATE = recordStatus2;
        RecordStatus recordStatus3 = new RecordStatus("RECORD_ON_RESUME", 2);
        RECORD_ON_RESUME = recordStatus3;
        RecordStatus recordStatus4 = new RecordStatus("RECORD_ON_FIRST_FRAME", 3);
        RECORD_ON_FIRST_FRAME = recordStatus4;
        RecordStatus recordStatus5 = new RecordStatus("RECORD_ON_UI_SHOW", 4);
        RECORD_ON_UI_SHOW = recordStatus5;
        RecordStatus recordStatus6 = new RecordStatus("RECORD_ON_DESTROY", 5);
        RECORD_ON_DESTROY = recordStatus6;
        RecordStatus[] recordStatusArr = {recordStatus, recordStatus2, recordStatus3, recordStatus4, recordStatus5, recordStatus6};
        $VALUES = recordStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recordStatusArr);
    }

    public static RecordStatus valueOf(String str) {
        return (RecordStatus) Enum.valueOf(RecordStatus.class, str);
    }

    public RecordStatus(String str, int i) {
    }
}
