package com.ss.android.ugc.aweme.im.sdk.share.panel.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SocialStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SocialStatus[] $VALUES;
    public static final SocialStatus INIT;
    public static final SocialStatus LONG_PRESS_NO_SELECTED;
    public static final SocialStatus LONG_PRESS_SELECTED;
    public static final SocialStatus LONG_PRESS_SEND_NO_SELECTED;
    public static final SocialStatus LONG_PRESS_SEND_SELECTED;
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
        SocialStatus socialStatus5 = new SocialStatus("LONG_PRESS_SELECTED", 4);
        LONG_PRESS_SELECTED = socialStatus5;
        SocialStatus socialStatus6 = new SocialStatus("LONG_PRESS_SEND_SELECTED", 5);
        LONG_PRESS_SEND_SELECTED = socialStatus6;
        SocialStatus socialStatus7 = new SocialStatus("LONG_PRESS_NO_SELECTED", 6);
        LONG_PRESS_NO_SELECTED = socialStatus7;
        SocialStatus socialStatus8 = new SocialStatus("LONG_PRESS_SEND_NO_SELECTED", 7);
        LONG_PRESS_SEND_NO_SELECTED = socialStatus8;
        SocialStatus[] socialStatusArr = {socialStatus, socialStatus2, socialStatus3, socialStatus4, socialStatus5, socialStatus6, socialStatus7, socialStatus8};
        $VALUES = socialStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(socialStatusArr);
    }

    public static SocialStatus valueOf(String str) {
        return (SocialStatus) Enum.valueOf(SocialStatus.class, str);
    }

    public SocialStatus(String str, int i) {
    }
}
