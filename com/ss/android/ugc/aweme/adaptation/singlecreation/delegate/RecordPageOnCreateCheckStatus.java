package com.ss.android.ugc.aweme.adaptation.singlecreation.delegate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class RecordPageOnCreateCheckStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecordPageOnCreateCheckStatus[] $VALUES;
    public static final RecordPageOnCreateCheckStatus ERROR_PLUGIN_NOT_LOADED;
    public static final RecordPageOnCreateCheckStatus ERROR_PRIVACY_NOT_PASSED_OR_TEEN_MODE;
    public static final RecordPageOnCreateCheckStatus ERROR_RECORD_ENV_NOT_READY;
    public static final RecordPageOnCreateCheckStatus ERROR_ROUTER_BLOCK;
    public static final RecordPageOnCreateCheckStatus SUCCESS;

    public static EnumEntries<RecordPageOnCreateCheckStatus> getEntries() {
        return $ENTRIES;
    }

    public static RecordPageOnCreateCheckStatus[] values() {
        return (RecordPageOnCreateCheckStatus[]) $VALUES.clone();
    }

    static {
        RecordPageOnCreateCheckStatus recordPageOnCreateCheckStatus = new RecordPageOnCreateCheckStatus("ERROR_PLUGIN_NOT_LOADED", 0);
        ERROR_PLUGIN_NOT_LOADED = recordPageOnCreateCheckStatus;
        RecordPageOnCreateCheckStatus recordPageOnCreateCheckStatus2 = new RecordPageOnCreateCheckStatus("ERROR_PRIVACY_NOT_PASSED_OR_TEEN_MODE", 1);
        ERROR_PRIVACY_NOT_PASSED_OR_TEEN_MODE = recordPageOnCreateCheckStatus2;
        RecordPageOnCreateCheckStatus recordPageOnCreateCheckStatus3 = new RecordPageOnCreateCheckStatus("ERROR_RECORD_ENV_NOT_READY", 2);
        ERROR_RECORD_ENV_NOT_READY = recordPageOnCreateCheckStatus3;
        RecordPageOnCreateCheckStatus recordPageOnCreateCheckStatus4 = new RecordPageOnCreateCheckStatus("ERROR_ROUTER_BLOCK", 3);
        ERROR_ROUTER_BLOCK = recordPageOnCreateCheckStatus4;
        RecordPageOnCreateCheckStatus recordPageOnCreateCheckStatus5 = new RecordPageOnCreateCheckStatus("SUCCESS", 4);
        SUCCESS = recordPageOnCreateCheckStatus5;
        RecordPageOnCreateCheckStatus[] recordPageOnCreateCheckStatusArr = {recordPageOnCreateCheckStatus, recordPageOnCreateCheckStatus2, recordPageOnCreateCheckStatus3, recordPageOnCreateCheckStatus4, recordPageOnCreateCheckStatus5};
        $VALUES = recordPageOnCreateCheckStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recordPageOnCreateCheckStatusArr);
    }

    public static RecordPageOnCreateCheckStatus valueOf(String str) {
        return (RecordPageOnCreateCheckStatus) Enum.valueOf(RecordPageOnCreateCheckStatus.class, str);
    }

    public RecordPageOnCreateCheckStatus(String str, int i) {
    }
}
