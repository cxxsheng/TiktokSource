package com.bytedance.ies.ugc.aweme.classroom.homework.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes31.dex */
public abstract class SubmitStatus {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FailReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FailReason[] $VALUES;
        public static final FailReason CONTENT_EMPTY;
        public static final FailReason MEDIA_UPLOADING;
        public static final FailReason MEDIA_UPLOAD_FAILED;
        public static final FailReason OVERED_CHAR_LIMIT;
        public static final FailReason REQUEST_FAILED;

        public static EnumEntries<FailReason> getEntries() {
            return $ENTRIES;
        }

        public static FailReason[] values() {
            return (FailReason[]) $VALUES.clone();
        }

        static {
            FailReason failReason = new FailReason("CONTENT_EMPTY", 0);
            CONTENT_EMPTY = failReason;
            FailReason failReason2 = new FailReason("MEDIA_UPLOADING", 1);
            MEDIA_UPLOADING = failReason2;
            FailReason failReason3 = new FailReason("MEDIA_UPLOAD_FAILED", 2);
            MEDIA_UPLOAD_FAILED = failReason3;
            FailReason failReason4 = new FailReason("OVERED_CHAR_LIMIT", 3);
            OVERED_CHAR_LIMIT = failReason4;
            FailReason failReason5 = new FailReason("REQUEST_FAILED", 4);
            REQUEST_FAILED = failReason5;
            FailReason[] failReasonArr = {failReason, failReason2, failReason3, failReason4, failReason5};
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
