package com.bytedance.ies.ugc.aweme.classroom.homework.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes31.dex */
public abstract class UploadStatus {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FailReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FailReason[] $VALUES;
        public static final FailReason FILE_NOT_EXISTS;
        public static final FailReason INIT;
        public static final FailReason OVER_AUDIO_SIZE;
        public static final FailReason OVER_IMAGE_SIZE;
        public static final FailReason OVER_VIDEO_SIZE;
        public static final FailReason UPLOAD_FAIL;

        public static EnumEntries<FailReason> getEntries() {
            return $ENTRIES;
        }

        public static FailReason[] values() {
            return (FailReason[]) $VALUES.clone();
        }

        static {
            FailReason failReason = new FailReason("INIT", 0);
            INIT = failReason;
            FailReason failReason2 = new FailReason("FILE_NOT_EXISTS", 1);
            FILE_NOT_EXISTS = failReason2;
            FailReason failReason3 = new FailReason("OVER_IMAGE_SIZE", 2);
            OVER_IMAGE_SIZE = failReason3;
            FailReason failReason4 = new FailReason("OVER_VIDEO_SIZE", 3);
            OVER_VIDEO_SIZE = failReason4;
            FailReason failReason5 = new FailReason("OVER_AUDIO_SIZE", 4);
            OVER_AUDIO_SIZE = failReason5;
            FailReason failReason6 = new FailReason("UPLOAD_FAIL", 5);
            UPLOAD_FAIL = failReason6;
            FailReason[] failReasonArr = {failReason, failReason2, failReason3, failReason4, failReason5, failReason6};
            $VALUES = failReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(failReasonArr);
        }

        public static FailReason valueOf(String str) {
            return (FailReason) Enum.valueOf(FailReason.class, str);
        }

        public FailReason(String str, int i) {
        }
    }
}
