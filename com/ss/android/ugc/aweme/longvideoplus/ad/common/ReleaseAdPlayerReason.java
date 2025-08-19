package com.ss.android.ugc.aweme.longvideoplus.ad.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class ReleaseAdPlayerReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReleaseAdPlayerReason[] $VALUES;
    public static final ReleaseAdPlayerReason DISLIKE_AD;
    public static final ReleaseAdPlayerReason ENTER_INTERSTITIAL_AD_FREE_SCENE;
    public static final ReleaseAdPlayerReason ON_PLAY_FAILED;

    public static EnumEntries<ReleaseAdPlayerReason> getEntries() {
        return $ENTRIES;
    }

    public static ReleaseAdPlayerReason[] values() {
        return (ReleaseAdPlayerReason[]) $VALUES.clone();
    }

    static {
        ReleaseAdPlayerReason releaseAdPlayerReason = new ReleaseAdPlayerReason("ENTER_INTERSTITIAL_AD_FREE_SCENE", 0);
        ENTER_INTERSTITIAL_AD_FREE_SCENE = releaseAdPlayerReason;
        ReleaseAdPlayerReason releaseAdPlayerReason2 = new ReleaseAdPlayerReason("DISLIKE_AD", 1);
        DISLIKE_AD = releaseAdPlayerReason2;
        ReleaseAdPlayerReason releaseAdPlayerReason3 = new ReleaseAdPlayerReason("ON_PLAY_FAILED", 2);
        ON_PLAY_FAILED = releaseAdPlayerReason3;
        ReleaseAdPlayerReason[] releaseAdPlayerReasonArr = {releaseAdPlayerReason, releaseAdPlayerReason2, releaseAdPlayerReason3};
        $VALUES = releaseAdPlayerReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(releaseAdPlayerReasonArr);
    }

    public static ReleaseAdPlayerReason valueOf(String str) {
        return (ReleaseAdPlayerReason) Enum.valueOf(ReleaseAdPlayerReason.class, str);
    }

    public ReleaseAdPlayerReason(String str, int i) {
    }
}
