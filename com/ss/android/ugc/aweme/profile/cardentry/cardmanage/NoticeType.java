package com.ss.android.ugc.aweme.profile.cardentry.cardmanage;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class NoticeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NoticeType[] $VALUES;
    public static final NoticeType BUBBLE;
    public static final NoticeType DYNAMIC;
    public static final NoticeType DYNAMIC_REAL_TIME;
    public static final NoticeType ICON;

    public static EnumEntries<NoticeType> getEntries() {
        return $ENTRIES;
    }

    public static NoticeType[] values() {
        return (NoticeType[]) $VALUES.clone();
    }

    static {
        NoticeType noticeType = new NoticeType("BUBBLE", 0);
        BUBBLE = noticeType;
        NoticeType noticeType2 = new NoticeType("DYNAMIC", 1);
        DYNAMIC = noticeType2;
        NoticeType noticeType3 = new NoticeType("DYNAMIC_REAL_TIME", 2);
        DYNAMIC_REAL_TIME = noticeType3;
        NoticeType noticeType4 = new NoticeType("ICON", 3);
        ICON = noticeType4;
        NoticeType[] noticeTypeArr = {noticeType, noticeType2, noticeType3, noticeType4};
        $VALUES = noticeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(noticeTypeArr);
    }

    public static NoticeType valueOf(String str) {
        return (NoticeType) Enum.valueOf(NoticeType.class, str);
    }

    public NoticeType(String str, int i) {
    }
}
