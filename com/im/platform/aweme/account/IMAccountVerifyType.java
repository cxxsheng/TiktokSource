package com.im.platform.aweme.account;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class IMAccountVerifyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IMAccountVerifyType[] $VALUES;
    public static final IMAccountVerifyType BLUE_V;
    public static final IMAccountVerifyType YELLOW_V;

    public static EnumEntries<IMAccountVerifyType> getEntries() {
        return $ENTRIES;
    }

    public static IMAccountVerifyType[] values() {
        return (IMAccountVerifyType[]) $VALUES.clone();
    }

    static {
        IMAccountVerifyType iMAccountVerifyType = new IMAccountVerifyType("YELLOW_V", 0);
        YELLOW_V = iMAccountVerifyType;
        IMAccountVerifyType iMAccountVerifyType2 = new IMAccountVerifyType("BLUE_V", 1);
        BLUE_V = iMAccountVerifyType2;
        IMAccountVerifyType[] iMAccountVerifyTypeArr = {iMAccountVerifyType, iMAccountVerifyType2};
        $VALUES = iMAccountVerifyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iMAccountVerifyTypeArr);
    }

    public static IMAccountVerifyType valueOf(String str) {
        return (IMAccountVerifyType) Enum.valueOf(IMAccountVerifyType.class, str);
    }

    public IMAccountVerifyType(String str, int i) {
    }
}
