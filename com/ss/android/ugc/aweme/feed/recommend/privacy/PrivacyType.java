package com.ss.android.ugc.aweme.feed.recommend.privacy;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PrivacyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PrivacyType[] $VALUES;
    public static final PrivacyType CLOSE_PERSONAL_RECOMMEND;
    public static final PrivacyType DIGG_RECOMMEND;
    public static final PrivacyType FROM_GOVERNMENT_ACCOUNT;
    public static final PrivacyType IS_GOVERNMENT_ACCOUNT;
    public static final PrivacyType OPEN_TEEN_MODE;
    public static final PrivacyType REVERSE;
    public static final PrivacyType REVERSE_PRODUCE;
    public static final PrivacyType USER_NOT_FRIEND;
    public final int value;

    public static EnumEntries<PrivacyType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PrivacyType[] values() {
        return (PrivacyType[]) $VALUES.clone();
    }

    static {
        PrivacyType privacyType = new PrivacyType("REVERSE", 0, 3);
        REVERSE = privacyType;
        PrivacyType privacyType2 = new PrivacyType("REVERSE_PRODUCE", 1, 4);
        REVERSE_PRODUCE = privacyType2;
        PrivacyType privacyType3 = new PrivacyType("DIGG_RECOMMEND", 2, 5);
        DIGG_RECOMMEND = privacyType3;
        PrivacyType privacyType4 = new PrivacyType("CLOSE_PERSONAL_RECOMMEND", 3, 6);
        CLOSE_PERSONAL_RECOMMEND = privacyType4;
        PrivacyType privacyType5 = new PrivacyType("OPEN_TEEN_MODE", 4, 7);
        OPEN_TEEN_MODE = privacyType5;
        PrivacyType privacyType6 = new PrivacyType("IS_GOVERNMENT_ACCOUNT", 5, 12);
        IS_GOVERNMENT_ACCOUNT = privacyType6;
        PrivacyType privacyType7 = new PrivacyType("FROM_GOVERNMENT_ACCOUNT", 6, 13);
        FROM_GOVERNMENT_ACCOUNT = privacyType7;
        PrivacyType privacyType8 = new PrivacyType("USER_NOT_FRIEND", 7, 18);
        USER_NOT_FRIEND = privacyType8;
        PrivacyType[] privacyTypeArr = {privacyType, privacyType2, privacyType3, privacyType4, privacyType5, privacyType6, privacyType7, privacyType8};
        $VALUES = privacyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(privacyTypeArr);
    }

    public static PrivacyType valueOf(String str) {
        return (PrivacyType) Enum.valueOf(PrivacyType.class, str);
    }

    public PrivacyType(String str, int i, int i2) {
        this.value = i2;
    }
}
