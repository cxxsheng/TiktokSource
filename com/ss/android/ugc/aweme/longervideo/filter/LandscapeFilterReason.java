package com.ss.android.ugc.aweme.longervideo.filter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class LandscapeFilterReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LandscapeFilterReason[] $VALUES;
    public static final LandscapeFilterReason AWEME_NULL;
    public static final LandscapeFilterReason AWEME_TYPE_AD;
    public static final LandscapeFilterReason AWEME_TYPE_COPY_RIGHT;
    public static final LandscapeFilterReason AWEME_TYPE_LIVE;
    public static final LandscapeFilterReason AWEME_TYPE_PHOTO;
    public static final LandscapeFilterReason AWEME_TYPE_VR;
    public static final LandscapeFilterReason PASSED;
    public static final LandscapeFilterReason VIDEO_RATIO_PORTRAIT;
    public final String msg;

    public static EnumEntries<LandscapeFilterReason> getEntries() {
        return $ENTRIES;
    }

    public final String getMsg() {
        return this.msg;
    }

    public static LandscapeFilterReason[] values() {
        return (LandscapeFilterReason[]) $VALUES.clone();
    }

    static {
        LandscapeFilterReason landscapeFilterReason = new LandscapeFilterReason("PASSED", 0, "passed");
        PASSED = landscapeFilterReason;
        LandscapeFilterReason landscapeFilterReason2 = new LandscapeFilterReason("AWEME_NULL", 1, "aweme_null");
        AWEME_NULL = landscapeFilterReason2;
        LandscapeFilterReason landscapeFilterReason3 = new LandscapeFilterReason("AWEME_TYPE_VR", 2, "aweme_type_vr_video");
        AWEME_TYPE_VR = landscapeFilterReason3;
        LandscapeFilterReason landscapeFilterReason4 = new LandscapeFilterReason("AWEME_TYPE_PHOTO", 3, "aweme_type_photo");
        AWEME_TYPE_PHOTO = landscapeFilterReason4;
        LandscapeFilterReason landscapeFilterReason5 = new LandscapeFilterReason("AWEME_TYPE_AD", 4, "aweme_type_ad");
        AWEME_TYPE_AD = landscapeFilterReason5;
        LandscapeFilterReason landscapeFilterReason6 = new LandscapeFilterReason("AWEME_TYPE_LIVE", 5, "aweme_type_live");
        AWEME_TYPE_LIVE = landscapeFilterReason6;
        LandscapeFilterReason landscapeFilterReason7 = new LandscapeFilterReason("AWEME_TYPE_COPY_RIGHT", 6, "aweme_type_copy_right");
        AWEME_TYPE_COPY_RIGHT = landscapeFilterReason7;
        LandscapeFilterReason landscapeFilterReason8 = new LandscapeFilterReason("VIDEO_RATIO_PORTRAIT", 7, "video_ratio_portrait");
        VIDEO_RATIO_PORTRAIT = landscapeFilterReason8;
        LandscapeFilterReason[] landscapeFilterReasonArr = {landscapeFilterReason, landscapeFilterReason2, landscapeFilterReason3, landscapeFilterReason4, landscapeFilterReason5, landscapeFilterReason6, landscapeFilterReason7, landscapeFilterReason8};
        $VALUES = landscapeFilterReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(landscapeFilterReasonArr);
    }

    public static LandscapeFilterReason valueOf(String str) {
        return (LandscapeFilterReason) Enum.valueOf(LandscapeFilterReason.class, str);
    }

    public LandscapeFilterReason(String str, int i, String str2) {
        this.msg = str2;
    }
}
