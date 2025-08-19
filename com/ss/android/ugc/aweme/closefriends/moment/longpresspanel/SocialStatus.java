package com.ss.android.ugc.aweme.closefriends.moment.longpresspanel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SocialStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SocialStatus[] $VALUES;
    public static final SocialStatus INIT;
    public static final SocialStatus PREPARE;
    public static final SocialStatus SELECTED;
    public static final SocialStatus SEND_MSG;

    public static EnumEntries<SocialStatus> getEntries() {
        return $ENTRIES;
    }

    public static SocialStatus[] values() {
        return (SocialStatus[]) $VALUES.clone();
    }

    static {
        SocialStatus socialStatus = new SocialStatus("INIT", 0);
        INIT = socialStatus;
        SocialStatus socialStatus2 = new SocialStatus("PREPARE", 1);
        PREPARE = socialStatus2;
        SocialStatus socialStatus3 = new SocialStatus("SELECTED", 2);
        SELECTED = socialStatus3;
        SocialStatus socialStatus4 = new SocialStatus("SEND_MSG", 3);
        SEND_MSG = socialStatus4;
        SocialStatus[] socialStatusArr = {socialStatus, socialStatus2, socialStatus3, socialStatus4};
        $VALUES = socialStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(socialStatusArr);
    }

    public static SocialStatus valueOf(String str) {
        return (SocialStatus) Enum.valueOf(SocialStatus.class, str);
    }

    public SocialStatus(String str, int i) {
    }
}
