package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ConcurrentUploadConstants$GetHeaderSizeStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConcurrentUploadConstants$GetHeaderSizeStatus[] $VALUES;
    public static final ConcurrentUploadConstants$GetHeaderSizeStatus GET_HEADER_SIZE_DONE;
    public static final ConcurrentUploadConstants$GetHeaderSizeStatus GET_HEADER_SIZE_WAIT;

    public static EnumEntries<ConcurrentUploadConstants$GetHeaderSizeStatus> getEntries() {
        return $ENTRIES;
    }

    public static ConcurrentUploadConstants$GetHeaderSizeStatus[] values() {
        return (ConcurrentUploadConstants$GetHeaderSizeStatus[]) $VALUES.clone();
    }

    static {
        ConcurrentUploadConstants$GetHeaderSizeStatus concurrentUploadConstants$GetHeaderSizeStatus = new ConcurrentUploadConstants$GetHeaderSizeStatus("GET_HEADER_SIZE_WAIT", 0);
        GET_HEADER_SIZE_WAIT = concurrentUploadConstants$GetHeaderSizeStatus;
        ConcurrentUploadConstants$GetHeaderSizeStatus concurrentUploadConstants$GetHeaderSizeStatus2 = new ConcurrentUploadConstants$GetHeaderSizeStatus("GET_HEADER_SIZE_DONE", 1);
        GET_HEADER_SIZE_DONE = concurrentUploadConstants$GetHeaderSizeStatus2;
        ConcurrentUploadConstants$GetHeaderSizeStatus[] concurrentUploadConstants$GetHeaderSizeStatusArr = {concurrentUploadConstants$GetHeaderSizeStatus, concurrentUploadConstants$GetHeaderSizeStatus2};
        $VALUES = concurrentUploadConstants$GetHeaderSizeStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(concurrentUploadConstants$GetHeaderSizeStatusArr);
    }

    public static ConcurrentUploadConstants$GetHeaderSizeStatus valueOf(String str) {
        return (ConcurrentUploadConstants$GetHeaderSizeStatus) Enum.valueOf(ConcurrentUploadConstants$GetHeaderSizeStatus.class, str);
    }

    public ConcurrentUploadConstants$GetHeaderSizeStatus(String str, int i) {
    }
}
