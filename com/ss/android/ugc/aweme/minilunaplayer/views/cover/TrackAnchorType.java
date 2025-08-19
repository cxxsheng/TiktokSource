package com.ss.android.ugc.aweme.minilunaplayer.views.cover;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class TrackAnchorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TrackAnchorType[] $VALUES;
    public static final TrackAnchorType BI_RELATION_FOLLOW_LIKE;
    public static final TrackAnchorType HIGHVALUE_FOLLOW_LIKE;
    public static final TrackAnchorType MINI_ANNUAL_ACTIVITY;
    public static final TrackAnchorType MINI_IM_SHARE;
    public static final TrackAnchorType MINI_LUNA_DIVERSION;
    public static final TrackAnchorType MINI_LUNA_IS_NOT_VIP;
    public static final TrackAnchorType MINI_LUNA_IS_VIP;
    public static final TrackAnchorType MINI_LUNA_PUSH;
    public final String type;

    public static EnumEntries<TrackAnchorType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static TrackAnchorType[] values() {
        return (TrackAnchorType[]) $VALUES.clone();
    }

    static {
        TrackAnchorType trackAnchorType = new TrackAnchorType("MINI_LUNA_IS_VIP", 0, "mini_luna_is_vip");
        MINI_LUNA_IS_VIP = trackAnchorType;
        TrackAnchorType trackAnchorType2 = new TrackAnchorType("MINI_LUNA_IS_NOT_VIP", 1, "mini_luna_is_not_vip");
        MINI_LUNA_IS_NOT_VIP = trackAnchorType2;
        TrackAnchorType trackAnchorType3 = new TrackAnchorType("MINI_LUNA_DIVERSION", 2, "mini_luna_diversion");
        MINI_LUNA_DIVERSION = trackAnchorType3;
        TrackAnchorType trackAnchorType4 = new TrackAnchorType("MINI_LUNA_PUSH", 3, "mini_luna_push");
        MINI_LUNA_PUSH = trackAnchorType4;
        TrackAnchorType trackAnchorType5 = new TrackAnchorType("MINI_ANNUAL_ACTIVITY", 4, "year_end_2024");
        MINI_ANNUAL_ACTIVITY = trackAnchorType5;
        TrackAnchorType trackAnchorType6 = new TrackAnchorType("BI_RELATION_FOLLOW_LIKE", 5, "bi_relation_follow_like");
        BI_RELATION_FOLLOW_LIKE = trackAnchorType6;
        TrackAnchorType trackAnchorType7 = new TrackAnchorType("HIGHVALUE_FOLLOW_LIKE", 6, "highvalue_follow_like");
        HIGHVALUE_FOLLOW_LIKE = trackAnchorType7;
        TrackAnchorType trackAnchorType8 = new TrackAnchorType("MINI_IM_SHARE", 7, "im_share");
        MINI_IM_SHARE = trackAnchorType8;
        TrackAnchorType[] trackAnchorTypeArr = {trackAnchorType, trackAnchorType2, trackAnchorType3, trackAnchorType4, trackAnchorType5, trackAnchorType6, trackAnchorType7, trackAnchorType8};
        $VALUES = trackAnchorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(trackAnchorTypeArr);
    }

    public static TrackAnchorType valueOf(String str) {
        return (TrackAnchorType) Enum.valueOf(TrackAnchorType.class, str);
    }

    public TrackAnchorType(String str, int i, String str2) {
        this.type = str2;
    }
}
