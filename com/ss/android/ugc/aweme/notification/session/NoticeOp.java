package com.ss.android.ugc.aweme.notification.session;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class NoticeOp {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NoticeOp[] $VALUES;
    public static final NoticeOp DELETE;
    public static final NoticeOp UPDATE;

    public static EnumEntries<NoticeOp> getEntries() {
        return $ENTRIES;
    }

    public static NoticeOp[] values() {
        return (NoticeOp[]) $VALUES.clone();
    }

    static {
        NoticeOp noticeOp = new NoticeOp("UPDATE", 0);
        UPDATE = noticeOp;
        NoticeOp noticeOp2 = new NoticeOp("DELETE", 1);
        DELETE = noticeOp2;
        NoticeOp[] noticeOpArr = {noticeOp, noticeOp2};
        $VALUES = noticeOpArr;
        $ENTRIES = EnumEntriesKt.enumEntries(noticeOpArr);
    }

    public static NoticeOp valueOf(String str) {
        return (NoticeOp) Enum.valueOf(NoticeOp.class, str);
    }

    public NoticeOp(String str, int i) {
    }
}
