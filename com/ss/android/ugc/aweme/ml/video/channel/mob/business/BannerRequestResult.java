package com.ss.android.ugc.aweme.ml.video.channel.mob.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class BannerRequestResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BannerRequestResult[] $VALUES;
    public static final BannerRequestResult FAIL;
    public static final BannerRequestResult OUT_TIME;
    public static final BannerRequestResult SUCCESS;

    public static EnumEntries<BannerRequestResult> getEntries() {
        return $ENTRIES;
    }

    public static BannerRequestResult[] values() {
        return (BannerRequestResult[]) $VALUES.clone();
    }

    static {
        BannerRequestResult bannerRequestResult = new BannerRequestResult("SUCCESS", 0);
        SUCCESS = bannerRequestResult;
        BannerRequestResult bannerRequestResult2 = new BannerRequestResult("FAIL", 1);
        FAIL = bannerRequestResult2;
        BannerRequestResult bannerRequestResult3 = new BannerRequestResult("OUT_TIME", 2);
        OUT_TIME = bannerRequestResult3;
        BannerRequestResult[] bannerRequestResultArr = {bannerRequestResult, bannerRequestResult2, bannerRequestResult3};
        $VALUES = bannerRequestResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bannerRequestResultArr);
    }

    public static BannerRequestResult valueOf(String str) {
        return (BannerRequestResult) Enum.valueOf(BannerRequestResult.class, str);
    }

    public BannerRequestResult(String str, int i) {
    }
}
