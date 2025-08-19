package com.ss.android.ugc.aweme.familiar.tab.framework.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class SocialTabLoadMoreStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SocialTabLoadMoreStatus[] $VALUES;
    public static final SocialTabLoadMoreStatus LOADING_FINISH;
    public static final SocialTabLoadMoreStatus LOADING_MORE;
    public static final SocialTabLoadMoreStatus LOADING_MORE_ERROR;
    public static final SocialTabLoadMoreStatus NORMAL;

    public static EnumEntries<SocialTabLoadMoreStatus> getEntries() {
        return $ENTRIES;
    }

    public static SocialTabLoadMoreStatus[] values() {
        return (SocialTabLoadMoreStatus[]) $VALUES.clone();
    }

    static {
        SocialTabLoadMoreStatus socialTabLoadMoreStatus = new SocialTabLoadMoreStatus("NORMAL", 0);
        NORMAL = socialTabLoadMoreStatus;
        SocialTabLoadMoreStatus socialTabLoadMoreStatus2 = new SocialTabLoadMoreStatus("LOADING_MORE", 1);
        LOADING_MORE = socialTabLoadMoreStatus2;
        SocialTabLoadMoreStatus socialTabLoadMoreStatus3 = new SocialTabLoadMoreStatus("LOADING_FINISH", 2);
        LOADING_FINISH = socialTabLoadMoreStatus3;
        SocialTabLoadMoreStatus socialTabLoadMoreStatus4 = new SocialTabLoadMoreStatus("LOADING_MORE_ERROR", 3);
        LOADING_MORE_ERROR = socialTabLoadMoreStatus4;
        SocialTabLoadMoreStatus[] socialTabLoadMoreStatusArr = {socialTabLoadMoreStatus, socialTabLoadMoreStatus2, socialTabLoadMoreStatus3, socialTabLoadMoreStatus4};
        $VALUES = socialTabLoadMoreStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(socialTabLoadMoreStatusArr);
    }

    public static SocialTabLoadMoreStatus valueOf(String str) {
        return (SocialTabLoadMoreStatus) Enum.valueOf(SocialTabLoadMoreStatus.class, str);
    }

    public SocialTabLoadMoreStatus(String str, int i) {
    }
}
