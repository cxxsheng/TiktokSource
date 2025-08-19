package com.ss.android.ugc.aweme.ml.video.channel.mob.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class BannerRequestErrorReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BannerRequestErrorReason[] $VALUES;
    public static final BannerRequestErrorReason BANNER_CACHE_STRATEGY;
    public static final BannerRequestErrorReason CHANNELED_INSERT;
    public static final BannerRequestErrorReason DEFAULT;
    public static final BannerRequestErrorReason NOT_MATCH_ARCH;
    public static final BannerRequestErrorReason NOT_MATCH_CACHE_MODE;
    public static final BannerRequestErrorReason NOT_MATCH_PULL_TYPE;
    public static final BannerRequestErrorReason NOT_SUPPORT_BANNER;
    public static final BannerRequestErrorReason UG_INSERT;

    public static EnumEntries<BannerRequestErrorReason> getEntries() {
        return $ENTRIES;
    }

    public static BannerRequestErrorReason[] values() {
        return (BannerRequestErrorReason[]) $VALUES.clone();
    }

    static {
        BannerRequestErrorReason bannerRequestErrorReason = new BannerRequestErrorReason("DEFAULT", 0);
        DEFAULT = bannerRequestErrorReason;
        BannerRequestErrorReason bannerRequestErrorReason2 = new BannerRequestErrorReason("NOT_MATCH_ARCH", 1);
        NOT_MATCH_ARCH = bannerRequestErrorReason2;
        BannerRequestErrorReason bannerRequestErrorReason3 = new BannerRequestErrorReason("CHANNELED_INSERT", 2);
        CHANNELED_INSERT = bannerRequestErrorReason3;
        BannerRequestErrorReason bannerRequestErrorReason4 = new BannerRequestErrorReason("UG_INSERT", 3);
        UG_INSERT = bannerRequestErrorReason4;
        BannerRequestErrorReason bannerRequestErrorReason5 = new BannerRequestErrorReason("NOT_MATCH_CACHE_MODE", 4);
        NOT_MATCH_CACHE_MODE = bannerRequestErrorReason5;
        BannerRequestErrorReason bannerRequestErrorReason6 = new BannerRequestErrorReason("NOT_MATCH_PULL_TYPE", 5);
        NOT_MATCH_PULL_TYPE = bannerRequestErrorReason6;
        BannerRequestErrorReason bannerRequestErrorReason7 = new BannerRequestErrorReason("BANNER_CACHE_STRATEGY", 6);
        BANNER_CACHE_STRATEGY = bannerRequestErrorReason7;
        BannerRequestErrorReason bannerRequestErrorReason8 = new BannerRequestErrorReason("NOT_SUPPORT_BANNER", 7);
        NOT_SUPPORT_BANNER = bannerRequestErrorReason8;
        BannerRequestErrorReason[] bannerRequestErrorReasonArr = {bannerRequestErrorReason, bannerRequestErrorReason2, bannerRequestErrorReason3, bannerRequestErrorReason4, bannerRequestErrorReason5, bannerRequestErrorReason6, bannerRequestErrorReason7, bannerRequestErrorReason8};
        $VALUES = bannerRequestErrorReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bannerRequestErrorReasonArr);
    }

    public static BannerRequestErrorReason valueOf(String str) {
        return (BannerRequestErrorReason) Enum.valueOf(BannerRequestErrorReason.class, str);
    }

    public BannerRequestErrorReason(String str, int i) {
    }
}
