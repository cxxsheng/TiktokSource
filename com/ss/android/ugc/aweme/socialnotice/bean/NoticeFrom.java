package com.ss.android.ugc.aweme.socialnotice.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class NoticeFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NoticeFrom[] $VALUES;
    public static final NoticeFrom FROM_CACHE;
    public static final NoticeFrom FROM_NET;
    public static final NoticeFrom FROM_PRELOAD;
    public final int from;

    public static EnumEntries<NoticeFrom> getEntries() {
        return $ENTRIES;
    }

    public final int getFrom() {
        return this.from;
    }

    public static NoticeFrom[] values() {
        return (NoticeFrom[]) $VALUES.clone();
    }

    static {
        NoticeFrom noticeFrom = new NoticeFrom("FROM_CACHE", 0, 1);
        FROM_CACHE = noticeFrom;
        NoticeFrom noticeFrom2 = new NoticeFrom("FROM_PRELOAD", 1, 2);
        FROM_PRELOAD = noticeFrom2;
        NoticeFrom noticeFrom3 = new NoticeFrom("FROM_NET", 2, 3);
        FROM_NET = noticeFrom3;
        NoticeFrom[] noticeFromArr = {noticeFrom, noticeFrom2, noticeFrom3};
        $VALUES = noticeFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(noticeFromArr);
    }

    public static NoticeFrom valueOf(String str) {
        return (NoticeFrom) Enum.valueOf(NoticeFrom.class, str);
    }

    public NoticeFrom(String str, int i, int i2) {
        this.from = i2;
    }
}
