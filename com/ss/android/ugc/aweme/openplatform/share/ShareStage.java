package com.ss.android.ugc.aweme.openplatform.share;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class ShareStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShareStage[] $VALUES;
    public static final ShareStage CHECKOUT_URI;
    public static final ShareStage CHECK_ENV;
    public static final ShareStage CHECK_MEDIA;
    public static final ShareStage CHECK_SHARE;
    public static final ShareStage HANDLE_SHARE_PARAM;
    public static final ShareStage RESOLVE_INTENT;
    public static final ShareStage SHARE_FINISH;
    public static final ShareStage SHARE_SCOPE;
    public final int end;
    public final String stage;
    public final int start;

    public static EnumEntries<ShareStage> getEntries() {
        return $ENTRIES;
    }

    public final int getEnd() {
        return this.end;
    }

    public final String getStage() {
        return this.stage;
    }

    public final int getStart() {
        return this.start;
    }

    public static ShareStage[] values() {
        return (ShareStage[]) $VALUES.clone();
    }

    static {
        ShareStage shareStage = new ShareStage(0, 0, 2, "RESOLVE_INTENT", "ResolveIntent");
        RESOLVE_INTENT = shareStage;
        ShareStage shareStage2 = new ShareStage(1, 2, 5, "CHECK_ENV", "CheckEnv");
        CHECK_ENV = shareStage2;
        ShareStage shareStage3 = new ShareStage(2, 5, 10, "SHARE_SCOPE", "RequestShareScope");
        SHARE_SCOPE = shareStage3;
        ShareStage shareStage4 = new ShareStage(3, 10, 70, "CHECKOUT_URI", "CheckoutUri");
        CHECKOUT_URI = shareStage4;
        ShareStage shareStage5 = new ShareStage(4, 70, 80, "CHECK_MEDIA", "CheckMedia");
        CHECK_MEDIA = shareStage5;
        ShareStage shareStage6 = new ShareStage(5, 80, 90, "HANDLE_SHARE_PARAM", "HandleShareParam");
        HANDLE_SHARE_PARAM = shareStage6;
        ShareStage shareStage7 = new ShareStage(6, 90, 100, "CHECK_SHARE", "CheckShare");
        CHECK_SHARE = shareStage7;
        ShareStage shareStage8 = new ShareStage(7, 100, 100, "SHARE_FINISH", "ShareFinish");
        SHARE_FINISH = shareStage8;
        ShareStage[] shareStageArr = {shareStage, shareStage2, shareStage3, shareStage4, shareStage5, shareStage6, shareStage7, shareStage8};
        $VALUES = shareStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shareStageArr);
    }

    public static ShareStage valueOf(String str) {
        return (ShareStage) Enum.valueOf(ShareStage.class, str);
    }

    public ShareStage(int i, int i2, int i3, String str, String str2) {
        this.stage = str2;
        this.start = i2;
        this.end = i3;
    }
}
