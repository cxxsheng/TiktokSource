package com.ss.android.ugc.aweme.im.sdk.share.panel.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SocialStatusNew {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SocialStatusNew[] $VALUES;
    public static final SocialStatusNew SEND_MSG_STATE;
    public static final SocialStatusNew SEND_STATE;

    public static EnumEntries<SocialStatusNew> getEntries() {
        return $ENTRIES;
    }

    public static SocialStatusNew[] values() {
        return (SocialStatusNew[]) $VALUES.clone();
    }

    static {
        SocialStatusNew socialStatusNew = new SocialStatusNew("SEND_STATE", 0);
        SEND_STATE = socialStatusNew;
        SocialStatusNew socialStatusNew2 = new SocialStatusNew("SEND_MSG_STATE", 1);
        SEND_MSG_STATE = socialStatusNew2;
        SocialStatusNew[] socialStatusNewArr = {socialStatusNew, socialStatusNew2};
        $VALUES = socialStatusNewArr;
        $ENTRIES = EnumEntriesKt.enumEntries(socialStatusNewArr);
    }

    public static SocialStatusNew valueOf(String str) {
        return (SocialStatusNew) Enum.valueOf(SocialStatusNew.class, str);
    }

    public SocialStatusNew(String str, int i) {
    }
}
