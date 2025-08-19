package com.bytedance.android.livesdkapi.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class UserType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UserType[] $VALUES;
    public static final UserType ALL;
    public static final UserType ANCHOR;
    public static final UserType AUDIENCE;
    public static final UserType UNKNOWN;
    public final String value;

    public static EnumEntries<UserType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static UserType[] values() {
        return (UserType[]) $VALUES.clone();
    }

    static {
        UserType userType = new UserType("ANCHOR", 0, "anchor");
        ANCHOR = userType;
        UserType userType2 = new UserType("AUDIENCE", 1, "audience");
        AUDIENCE = userType2;
        UserType userType3 = new UserType("ALL", 2, "all");
        ALL = userType3;
        UserType userType4 = new UserType("UNKNOWN", 3, "");
        UNKNOWN = userType4;
        UserType[] userTypeArr = {userType, userType2, userType3, userType4};
        $VALUES = userTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(userTypeArr);
    }

    public static UserType valueOf(String str) {
        return (UserType) Enum.valueOf(UserType.class, str);
    }

    public UserType(String str, int i, String str2) {
        this.value = str2;
    }
}
