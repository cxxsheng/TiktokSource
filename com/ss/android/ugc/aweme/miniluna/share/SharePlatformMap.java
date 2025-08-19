package com.ss.android.ugc.aweme.miniluna.share;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class SharePlatformMap {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SharePlatformMap[] $VALUES;
    public static final SharePlatformMap CopyLink;
    public static final SharePlatformMap IM;
    public static final SharePlatformMap ShareDaily;
    public final String id;

    public static EnumEntries<SharePlatformMap> getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }

    public static SharePlatformMap[] values() {
        return (SharePlatformMap[]) $VALUES.clone();
    }

    static {
        SharePlatformMap sharePlatformMap = new SharePlatformMap("ShareDaily", 0, "aweme_publish");
        ShareDaily = sharePlatformMap;
        SharePlatformMap sharePlatformMap2 = new SharePlatformMap("CopyLink", 1, "link");
        CopyLink = sharePlatformMap2;
        SharePlatformMap sharePlatformMap3 = new SharePlatformMap("IM", 2, "aweme");
        IM = sharePlatformMap3;
        SharePlatformMap[] sharePlatformMapArr = {sharePlatformMap, sharePlatformMap2, sharePlatformMap3};
        $VALUES = sharePlatformMapArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sharePlatformMapArr);
    }

    public static SharePlatformMap valueOf(String str) {
        return (SharePlatformMap) Enum.valueOf(SharePlatformMap.class, str);
    }

    public SharePlatformMap(String str, int i, String str2) {
        this.id = str2;
    }
}
