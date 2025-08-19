package com.ss.android.ugc.aweme.ml.video.channel.mob.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class BannerDataError {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BannerDataError[] $VALUES;
    public static final BannerDataError BIG_BANNER_NOT_FIRST;
    public static final BannerDataError BIG_BANNER_NOT_FIRST_SCREEN;
    public static final BannerDataError DEFAULT;
    public static final BannerDataError MULTI_SAME_TYPE_BANNER;
    public static final BannerDataError UNSUPPORT_MULTI_BANNER;

    public static EnumEntries<BannerDataError> getEntries() {
        return $ENTRIES;
    }

    public static BannerDataError[] values() {
        return (BannerDataError[]) $VALUES.clone();
    }

    static {
        BannerDataError bannerDataError = new BannerDataError("DEFAULT", 0);
        DEFAULT = bannerDataError;
        BannerDataError bannerDataError2 = new BannerDataError("BIG_BANNER_NOT_FIRST", 1);
        BIG_BANNER_NOT_FIRST = bannerDataError2;
        BannerDataError bannerDataError3 = new BannerDataError("UNSUPPORT_MULTI_BANNER", 2);
        UNSUPPORT_MULTI_BANNER = bannerDataError3;
        BannerDataError bannerDataError4 = new BannerDataError("MULTI_SAME_TYPE_BANNER", 3);
        MULTI_SAME_TYPE_BANNER = bannerDataError4;
        BannerDataError bannerDataError5 = new BannerDataError("BIG_BANNER_NOT_FIRST_SCREEN", 4);
        BIG_BANNER_NOT_FIRST_SCREEN = bannerDataError5;
        BannerDataError[] bannerDataErrorArr = {bannerDataError, bannerDataError2, bannerDataError3, bannerDataError4, bannerDataError5};
        $VALUES = bannerDataErrorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bannerDataErrorArr);
    }

    public static BannerDataError valueOf(String str) {
        return (BannerDataError) Enum.valueOf(BannerDataError.class, str);
    }

    public BannerDataError(String str, int i) {
    }
}
