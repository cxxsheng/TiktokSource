package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class ConcurrentUploadConstants$ConsumeStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConcurrentUploadConstants$ConsumeStatus[] $VALUES;
    public static final ConcurrentUploadConstants$ConsumeStatus CONSUME_DONE;
    public static final ConcurrentUploadConstants$ConsumeStatus CONSUME_END;
    public static final ConcurrentUploadConstants$ConsumeStatus CONSUME_FAIL;
    public static final ConcurrentUploadConstants$ConsumeStatus CONSUME_WAIT_DATA;

    public static EnumEntries<ConcurrentUploadConstants$ConsumeStatus> getEntries() {
        return $ENTRIES;
    }

    public static ConcurrentUploadConstants$ConsumeStatus[] values() {
        return (ConcurrentUploadConstants$ConsumeStatus[]) $VALUES.clone();
    }

    static {
        ConcurrentUploadConstants$ConsumeStatus concurrentUploadConstants$ConsumeStatus = new ConcurrentUploadConstants$ConsumeStatus("CONSUME_DONE", 0);
        CONSUME_DONE = concurrentUploadConstants$ConsumeStatus;
        ConcurrentUploadConstants$ConsumeStatus concurrentUploadConstants$ConsumeStatus2 = new ConcurrentUploadConstants$ConsumeStatus("CONSUME_WAIT_DATA", 1);
        CONSUME_WAIT_DATA = concurrentUploadConstants$ConsumeStatus2;
        ConcurrentUploadConstants$ConsumeStatus concurrentUploadConstants$ConsumeStatus3 = new ConcurrentUploadConstants$ConsumeStatus("CONSUME_FAIL", 2);
        CONSUME_FAIL = concurrentUploadConstants$ConsumeStatus3;
        ConcurrentUploadConstants$ConsumeStatus concurrentUploadConstants$ConsumeStatus4 = new ConcurrentUploadConstants$ConsumeStatus("CONSUME_END", 3);
        CONSUME_END = concurrentUploadConstants$ConsumeStatus4;
        ConcurrentUploadConstants$ConsumeStatus[] concurrentUploadConstants$ConsumeStatusArr = {concurrentUploadConstants$ConsumeStatus, concurrentUploadConstants$ConsumeStatus2, concurrentUploadConstants$ConsumeStatus3, concurrentUploadConstants$ConsumeStatus4};
        $VALUES = concurrentUploadConstants$ConsumeStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(concurrentUploadConstants$ConsumeStatusArr);
    }

    public static ConcurrentUploadConstants$ConsumeStatus valueOf(String str) {
        return (ConcurrentUploadConstants$ConsumeStatus) Enum.valueOf(ConcurrentUploadConstants$ConsumeStatus.class, str);
    }

    public ConcurrentUploadConstants$ConsumeStatus(String str, int i) {
    }
}
