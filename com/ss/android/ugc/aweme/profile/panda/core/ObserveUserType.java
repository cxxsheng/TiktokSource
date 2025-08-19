package com.ss.android.ugc.aweme.profile.panda.core;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class ObserveUserType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ObserveUserType[] $VALUES;
    public static final ObserveUserType ALL;
    public static final ObserveUserType FULL_USER;
    public static final ObserveUserType SIMPLE_USER;

    public static EnumEntries<ObserveUserType> getEntries() {
        return $ENTRIES;
    }

    public static ObserveUserType[] values() {
        return (ObserveUserType[]) $VALUES.clone();
    }

    static {
        ObserveUserType observeUserType = new ObserveUserType("SIMPLE_USER", 0);
        SIMPLE_USER = observeUserType;
        ObserveUserType observeUserType2 = new ObserveUserType("FULL_USER", 1);
        FULL_USER = observeUserType2;
        ObserveUserType observeUserType3 = new ObserveUserType("ALL", 2);
        ALL = observeUserType3;
        ObserveUserType[] observeUserTypeArr = {observeUserType, observeUserType2, observeUserType3};
        $VALUES = observeUserTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(observeUserTypeArr);
    }

    public static ObserveUserType valueOf(String str) {
        return (ObserveUserType) Enum.valueOf(ObserveUserType.class, str);
    }

    public ObserveUserType(String str, int i) {
    }
}
