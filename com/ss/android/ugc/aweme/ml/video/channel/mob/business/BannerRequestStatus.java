package com.ss.android.ugc.aweme.ml.video.channel.mob.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class BannerRequestStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BannerRequestStatus[] $VALUES;
    public static final BannerRequestStatus NOT_REQUEST;
    public static final BannerRequestStatus REQUEST;

    public static EnumEntries<BannerRequestStatus> getEntries() {
        return $ENTRIES;
    }

    public static BannerRequestStatus[] values() {
        return (BannerRequestStatus[]) $VALUES.clone();
    }

    static {
        BannerRequestStatus bannerRequestStatus = new BannerRequestStatus("REQUEST", 0);
        REQUEST = bannerRequestStatus;
        BannerRequestStatus bannerRequestStatus2 = new BannerRequestStatus("NOT_REQUEST", 1);
        NOT_REQUEST = bannerRequestStatus2;
        BannerRequestStatus[] bannerRequestStatusArr = {bannerRequestStatus, bannerRequestStatus2};
        $VALUES = bannerRequestStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bannerRequestStatusArr);
    }

    public static BannerRequestStatus valueOf(String str) {
        return (BannerRequestStatus) Enum.valueOf(BannerRequestStatus.class, str);
    }

    public BannerRequestStatus(String str, int i) {
    }
}
