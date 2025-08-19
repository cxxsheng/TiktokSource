package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class ConcurrentUploadConstants$UploadStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConcurrentUploadConstants$UploadStatus[] $VALUES;
    public static final ConcurrentUploadConstants$UploadStatus UNKNOW;
    public static final ConcurrentUploadConstants$UploadStatus UPLOADING;
    public static final ConcurrentUploadConstants$UploadStatus UPLOAD_CANCEL;
    public static final ConcurrentUploadConstants$UploadStatus UPLOAD_FINISH;
    public static final ConcurrentUploadConstants$UploadStatus UPLOAD_STOP;

    public static EnumEntries<ConcurrentUploadConstants$UploadStatus> getEntries() {
        return $ENTRIES;
    }

    public static ConcurrentUploadConstants$UploadStatus[] values() {
        return (ConcurrentUploadConstants$UploadStatus[]) $VALUES.clone();
    }

    static {
        ConcurrentUploadConstants$UploadStatus concurrentUploadConstants$UploadStatus = new ConcurrentUploadConstants$UploadStatus("UPLOAD_FINISH", 0);
        UPLOAD_FINISH = concurrentUploadConstants$UploadStatus;
        ConcurrentUploadConstants$UploadStatus concurrentUploadConstants$UploadStatus2 = new ConcurrentUploadConstants$UploadStatus("UPLOAD_STOP", 1);
        UPLOAD_STOP = concurrentUploadConstants$UploadStatus2;
        ConcurrentUploadConstants$UploadStatus concurrentUploadConstants$UploadStatus3 = new ConcurrentUploadConstants$UploadStatus("UPLOAD_CANCEL", 2);
        UPLOAD_CANCEL = concurrentUploadConstants$UploadStatus3;
        ConcurrentUploadConstants$UploadStatus concurrentUploadConstants$UploadStatus4 = new ConcurrentUploadConstants$UploadStatus("UPLOADING", 3);
        UPLOADING = concurrentUploadConstants$UploadStatus4;
        ConcurrentUploadConstants$UploadStatus concurrentUploadConstants$UploadStatus5 = new ConcurrentUploadConstants$UploadStatus("UNKNOW", 4);
        UNKNOW = concurrentUploadConstants$UploadStatus5;
        ConcurrentUploadConstants$UploadStatus[] concurrentUploadConstants$UploadStatusArr = {concurrentUploadConstants$UploadStatus, concurrentUploadConstants$UploadStatus2, concurrentUploadConstants$UploadStatus3, concurrentUploadConstants$UploadStatus4, concurrentUploadConstants$UploadStatus5};
        $VALUES = concurrentUploadConstants$UploadStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(concurrentUploadConstants$UploadStatusArr);
    }

    public static ConcurrentUploadConstants$UploadStatus valueOf(String str) {
        return (ConcurrentUploadConstants$UploadStatus) Enum.valueOf(ConcurrentUploadConstants$UploadStatus.class, str);
    }

    public ConcurrentUploadConstants$UploadStatus(String str, int i) {
    }
}
