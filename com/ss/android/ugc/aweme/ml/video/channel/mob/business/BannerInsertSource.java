package com.ss.android.ugc.aweme.ml.video.channel.mob.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class BannerInsertSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BannerInsertSource[] $VALUES;
    public static final BannerInsertSource CACHE;
    public static final BannerInsertSource DEFAULT;
    public static final BannerInsertSource REQUEST;

    public static EnumEntries<BannerInsertSource> getEntries() {
        return $ENTRIES;
    }

    public static BannerInsertSource[] values() {
        return (BannerInsertSource[]) $VALUES.clone();
    }

    static {
        BannerInsertSource bannerInsertSource = new BannerInsertSource("DEFAULT", 0);
        DEFAULT = bannerInsertSource;
        BannerInsertSource bannerInsertSource2 = new BannerInsertSource("CACHE", 1);
        CACHE = bannerInsertSource2;
        BannerInsertSource bannerInsertSource3 = new BannerInsertSource("REQUEST", 2);
        REQUEST = bannerInsertSource3;
        BannerInsertSource[] bannerInsertSourceArr = {bannerInsertSource, bannerInsertSource2, bannerInsertSource3};
        $VALUES = bannerInsertSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bannerInsertSourceArr);
    }

    public static BannerInsertSource valueOf(String str) {
        return (BannerInsertSource) Enum.valueOf(BannerInsertSource.class, str);
    }

    public BannerInsertSource(String str, int i) {
    }
}
