package com.bytedance.android.livesdk.revenue.service.datacenter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UserProfileReportType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UserProfileReportType[] $VALUES;
    public static final UserProfileReportType DATA_TYPE_CARD_LINKED_ANCHOR;
    public static final UserProfileReportType DATA_TYPE_CARD_PK_ANCHOR;

    public static EnumEntries<UserProfileReportType> getEntries() {
        return $ENTRIES;
    }

    public static UserProfileReportType[] values() {
        return (UserProfileReportType[]) $VALUES.clone();
    }

    static {
        UserProfileReportType userProfileReportType = new UserProfileReportType("DATA_TYPE_CARD_LINKED_ANCHOR", 0);
        DATA_TYPE_CARD_LINKED_ANCHOR = userProfileReportType;
        UserProfileReportType userProfileReportType2 = new UserProfileReportType("DATA_TYPE_CARD_PK_ANCHOR", 1);
        DATA_TYPE_CARD_PK_ANCHOR = userProfileReportType2;
        UserProfileReportType[] userProfileReportTypeArr = {userProfileReportType, userProfileReportType2};
        $VALUES = userProfileReportTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(userProfileReportTypeArr);
    }

    public static UserProfileReportType valueOf(String str) {
        return (UserProfileReportType) Enum.valueOf(UserProfileReportType.class, str);
    }

    public UserProfileReportType(String str, int i) {
    }
}
