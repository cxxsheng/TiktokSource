package com.ss.android.ugc.aweme.familiar.tab.framework.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class SocialTabHolderType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SocialTabHolderType[] $VALUES;
    public static final SocialTabHolderType DEMO_HOLDER;
    public static final SocialTabHolderType HEADER_HOLDER;
    public static final SocialTabHolderType STATUS_HOLDER;

    public static EnumEntries<SocialTabHolderType> getEntries() {
        return $ENTRIES;
    }

    public static SocialTabHolderType[] values() {
        return (SocialTabHolderType[]) $VALUES.clone();
    }

    static {
        SocialTabHolderType socialTabHolderType = new SocialTabHolderType("DEMO_HOLDER", 0);
        DEMO_HOLDER = socialTabHolderType;
        SocialTabHolderType socialTabHolderType2 = new SocialTabHolderType("HEADER_HOLDER", 1);
        HEADER_HOLDER = socialTabHolderType2;
        SocialTabHolderType socialTabHolderType3 = new SocialTabHolderType("STATUS_HOLDER", 2);
        STATUS_HOLDER = socialTabHolderType3;
        SocialTabHolderType[] socialTabHolderTypeArr = {socialTabHolderType, socialTabHolderType2, socialTabHolderType3};
        $VALUES = socialTabHolderTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(socialTabHolderTypeArr);
    }

    public static SocialTabHolderType valueOf(String str) {
        return (SocialTabHolderType) Enum.valueOf(SocialTabHolderType.class, str);
    }

    public SocialTabHolderType(String str, int i) {
    }
}
