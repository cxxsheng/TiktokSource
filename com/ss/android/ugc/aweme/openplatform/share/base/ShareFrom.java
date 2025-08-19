package com.ss.android.ugc.aweme.openplatform.share.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class ShareFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShareFrom[] $VALUES;
    public static final ShareFrom H5;
    public static final ShareFrom JSB;
    public static final ShareFrom NATIVE;
    public static final ShareFrom SDK;
    public static final ShareFrom SYSTEM;

    public static EnumEntries<ShareFrom> getEntries() {
        return $ENTRIES;
    }

    public static ShareFrom[] values() {
        return (ShareFrom[]) $VALUES.clone();
    }

    static {
        ShareFrom shareFrom = new ShareFrom("SDK", 0);
        SDK = shareFrom;
        ShareFrom shareFrom2 = new ShareFrom("H5", 1);
        H5 = shareFrom2;
        ShareFrom shareFrom3 = new ShareFrom("SYSTEM", 2);
        SYSTEM = shareFrom3;
        ShareFrom shareFrom4 = new ShareFrom("JSB", 3);
        JSB = shareFrom4;
        ShareFrom shareFrom5 = new ShareFrom("NATIVE", 4);
        NATIVE = shareFrom5;
        ShareFrom[] shareFromArr = {shareFrom, shareFrom2, shareFrom3, shareFrom4, shareFrom5};
        $VALUES = shareFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shareFromArr);
    }

    public static ShareFrom valueOf(String str) {
        return (ShareFrom) Enum.valueOf(ShareFrom.class, str);
    }

    public ShareFrom(String str, int i) {
    }
}
