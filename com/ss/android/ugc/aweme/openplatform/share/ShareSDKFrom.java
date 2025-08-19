package com.ss.android.ugc.aweme.openplatform.share;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class ShareSDKFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShareSDKFrom[] $VALUES;
    public static final ShareSDKFrom OPEN_RECORD;
    public static final ShareSDKFrom OPEN_SHARE;
    public static final ShareSDKFrom OPEN_SYSTEM_IM;
    public final String type;

    public static EnumEntries<ShareSDKFrom> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static ShareSDKFrom[] values() {
        return (ShareSDKFrom[]) $VALUES.clone();
    }

    static {
        ShareSDKFrom shareSDKFrom = new ShareSDKFrom("OPEN_RECORD", 0, "open_record");
        OPEN_RECORD = shareSDKFrom;
        ShareSDKFrom shareSDKFrom2 = new ShareSDKFrom("OPEN_SHARE", 1, "open_share");
        OPEN_SHARE = shareSDKFrom2;
        ShareSDKFrom shareSDKFrom3 = new ShareSDKFrom("OPEN_SYSTEM_IM", 2, "open_system_im");
        OPEN_SYSTEM_IM = shareSDKFrom3;
        ShareSDKFrom[] shareSDKFromArr = {shareSDKFrom, shareSDKFrom2, shareSDKFrom3};
        $VALUES = shareSDKFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shareSDKFromArr);
    }

    public static ShareSDKFrom valueOf(String str) {
        return (ShareSDKFrom) Enum.valueOf(ShareSDKFrom.class, str);
    }

    public ShareSDKFrom(String str, int i, String str2) {
        this.type = str2;
    }
}
