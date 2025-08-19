package com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class NoticeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NoticeType[] $VALUES;
    public static final NoticeType Day;
    public static final NoticeType Night;
    public final String type;

    public static EnumEntries<NoticeType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static NoticeType[] values() {
        return (NoticeType[]) $VALUES.clone();
    }

    static {
        NoticeType noticeType = new NoticeType("Day", 0, ProfileManager.VERSION);
        Day = noticeType;
        NoticeType noticeType2 = new NoticeType("Night", 1, "2");
        Night = noticeType2;
        NoticeType[] noticeTypeArr = {noticeType, noticeType2};
        $VALUES = noticeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(noticeTypeArr);
    }

    public static NoticeType valueOf(String str) {
        return (NoticeType) Enum.valueOf(NoticeType.class, str);
    }

    public NoticeType(String str, int i, String str2) {
        this.type = str2;
    }
}
