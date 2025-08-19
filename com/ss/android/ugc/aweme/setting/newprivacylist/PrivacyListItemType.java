package com.ss.android.ugc.aweme.setting.newprivacylist;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class PrivacyListItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PrivacyListItemType[] $VALUES;
    public static final PrivacyListItemType NORMAL;
    public static final PrivacyListItemType PAGE_HEADER;

    public static EnumEntries<PrivacyListItemType> getEntries() {
        return $ENTRIES;
    }

    public static PrivacyListItemType[] values() {
        return (PrivacyListItemType[]) $VALUES.clone();
    }

    static {
        PrivacyListItemType privacyListItemType = new PrivacyListItemType("NORMAL", 0);
        NORMAL = privacyListItemType;
        PrivacyListItemType privacyListItemType2 = new PrivacyListItemType("PAGE_HEADER", 1);
        PAGE_HEADER = privacyListItemType2;
        PrivacyListItemType[] privacyListItemTypeArr = {privacyListItemType, privacyListItemType2};
        $VALUES = privacyListItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(privacyListItemTypeArr);
    }

    public static PrivacyListItemType valueOf(String str) {
        return (PrivacyListItemType) Enum.valueOf(PrivacyListItemType.class, str);
    }

    public PrivacyListItemType(String str, int i) {
    }
}
