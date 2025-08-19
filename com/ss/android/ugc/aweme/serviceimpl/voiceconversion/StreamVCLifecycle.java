package com.ss.android.ugc.aweme.serviceimpl.voiceconversion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes13.dex */
public interface StreamVCLifecycle {
    void LIZ(StreamVCStatus streamVCStatus);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StreamVCStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StreamVCStatus[] $VALUES;
        public static final StreamVCStatus CANCEL;
        public static final StreamVCStatus DESTROY;
        public static final StreamVCStatus INIT;
        public static final StreamVCStatus START;

        public static EnumEntries<StreamVCStatus> getEntries() {
            return $ENTRIES;
        }

        public static StreamVCStatus[] values() {
            return (StreamVCStatus[]) $VALUES.clone();
        }

        static {
            StreamVCStatus streamVCStatus = new StreamVCStatus("INIT", 0);
            INIT = streamVCStatus;
            StreamVCStatus streamVCStatus2 = new StreamVCStatus("START", 1);
            START = streamVCStatus2;
            StreamVCStatus streamVCStatus3 = new StreamVCStatus("CANCEL", 2);
            CANCEL = streamVCStatus3;
            StreamVCStatus streamVCStatus4 = new StreamVCStatus("DESTROY", 3);
            DESTROY = streamVCStatus4;
            StreamVCStatus[] streamVCStatusArr = {streamVCStatus, streamVCStatus2, streamVCStatus3, streamVCStatus4};
            $VALUES = streamVCStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(streamVCStatusArr);
        }

        public static StreamVCStatus valueOf(String str) {
            return (StreamVCStatus) Enum.valueOf(StreamVCStatus.class, str);
        }

        public StreamVCStatus(String str, int i) {
        }
    }
}
