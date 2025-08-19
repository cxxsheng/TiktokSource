package com.ss.android.ugc.aweme.familiar.tab.framework.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class SocialTabStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SocialTabStatus[] $VALUES;
    public static final SocialTabStatus CUSTOM_STATUS;
    public static final SocialTabStatus CUSTOM_STATUS2;
    public static final SocialTabStatus EMPTY;
    public static final SocialTabStatus ERROR;
    public static final SocialTabStatus LOADING;
    public static final SocialTabStatus NONE;
    public static final SocialTabStatus NORMAL;

    public static EnumEntries<SocialTabStatus> getEntries() {
        return $ENTRIES;
    }

    public static SocialTabStatus[] values() {
        return (SocialTabStatus[]) $VALUES.clone();
    }

    static {
        SocialTabStatus socialTabStatus = new SocialTabStatus("NONE", 0);
        NONE = socialTabStatus;
        SocialTabStatus socialTabStatus2 = new SocialTabStatus("LOADING", 1);
        LOADING = socialTabStatus2;
        SocialTabStatus socialTabStatus3 = new SocialTabStatus("EMPTY", 2);
        EMPTY = socialTabStatus3;
        SocialTabStatus socialTabStatus4 = new SocialTabStatus("NORMAL", 3);
        NORMAL = socialTabStatus4;
        SocialTabStatus socialTabStatus5 = new SocialTabStatus("ERROR", 4);
        ERROR = socialTabStatus5;
        SocialTabStatus socialTabStatus6 = new SocialTabStatus("CUSTOM_STATUS", 5);
        CUSTOM_STATUS = socialTabStatus6;
        SocialTabStatus socialTabStatus7 = new SocialTabStatus("CUSTOM_STATUS2", 6);
        CUSTOM_STATUS2 = socialTabStatus7;
        SocialTabStatus[] socialTabStatusArr = {socialTabStatus, socialTabStatus2, socialTabStatus3, socialTabStatus4, socialTabStatus5, socialTabStatus6, socialTabStatus7};
        $VALUES = socialTabStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(socialTabStatusArr);
    }

    public static SocialTabStatus valueOf(String str) {
        return (SocialTabStatus) Enum.valueOf(SocialTabStatus.class, str);
    }

    public SocialTabStatus(String str, int i) {
    }
}
