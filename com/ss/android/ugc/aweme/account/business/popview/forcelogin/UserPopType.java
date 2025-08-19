package com.ss.android.ugc.aweme.account.business.popview.forcelogin;

import X.C803140VVt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UserPopType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UserPopType[] $VALUES;
    public static final C803140VVt Companion;
    public static final UserPopType DEFAULT;
    public static final UserPopType NEW_USER_POP;
    public static final UserPopType OLD_USER_POP;
    public static final Map<String, UserPopType> map;
    public final String value;

    public static EnumEntries<UserPopType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static UserPopType[] values() {
        return (UserPopType[]) $VALUES.clone();
    }

    static {
        UserPopType userPopType = new UserPopType("DEFAULT", 0, "");
        DEFAULT = userPopType;
        UserPopType userPopType2 = new UserPopType("NEW_USER_POP", 1, "new_user");
        NEW_USER_POP = userPopType2;
        UserPopType userPopType3 = new UserPopType("OLD_USER_POP", 2, "old_user");
        OLD_USER_POP = userPopType3;
        UserPopType[] userPopTypeArr = {userPopType, userPopType2, userPopType3};
        $VALUES = userPopTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(userPopTypeArr);
        Companion = new C803140VVt();
        UserPopType[] userPopTypeArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(userPopTypeArrValues.length), 16));
        for (UserPopType userPopType4 : userPopTypeArrValues) {
            linkedHashMap.put(userPopType4.value, userPopType4);
        }
        map = linkedHashMap;
    }

    public static UserPopType valueOf(String str) {
        return (UserPopType) Enum.valueOf(UserPopType.class, str);
    }

    public UserPopType(String str, int i, String str2) {
        this.value = str2;
    }
}
