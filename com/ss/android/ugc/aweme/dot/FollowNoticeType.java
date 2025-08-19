package com.ss.android.ugc.aweme.dot;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class FollowNoticeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FollowNoticeType[] $VALUES;
    public static final FollowNoticeType DOT;
    public static final FollowNoticeType DOT_COUNT;
    public static final FollowNoticeType HIGH_VALUE_BUBBLE;
    public static final FollowNoticeType INTEREST_GROUP;
    public static final FollowNoticeType LIVE;
    public static final FollowNoticeType OFTEN_WATCH;
    public static final FollowNoticeType SPECIAL_UPDATE_DOUBLE_AVATAR_BUBBLE;
    public static final FollowNoticeType SPECIAL_UPDATE_SINGLE_AVATAR_BUBBLE;
    public final String componentId;
    public final int group;

    public static EnumEntries<FollowNoticeType> getEntries() {
        return $ENTRIES;
    }

    public final String getComponentId() {
        return this.componentId;
    }

    public final int getGroup() {
        return this.group;
    }

    public static FollowNoticeType[] values() {
        return (FollowNoticeType[]) $VALUES.clone();
    }

    static {
        FollowNoticeType followNoticeType = new FollowNoticeType("LIVE", 0, 38, "follow_live_text_dot");
        LIVE = followNoticeType;
        FollowNoticeType followNoticeType2 = new FollowNoticeType("DOT", 1, 40, "follow_content_update");
        DOT = followNoticeType2;
        FollowNoticeType followNoticeType3 = new FollowNoticeType("DOT_COUNT", 2, 41, "");
        DOT_COUNT = followNoticeType3;
        FollowNoticeType followNoticeType4 = new FollowNoticeType("OFTEN_WATCH", 3, 152, "follow_special_text_dot");
        OFTEN_WATCH = followNoticeType4;
        FollowNoticeType followNoticeType5 = new FollowNoticeType("INTEREST_GROUP", 4, 153, "");
        INTEREST_GROUP = followNoticeType5;
        FollowNoticeType followNoticeType6 = new FollowNoticeType("SPECIAL_UPDATE_SINGLE_AVATAR_BUBBLE", 5, 154, "special_update_single_avatar");
        SPECIAL_UPDATE_SINGLE_AVATAR_BUBBLE = followNoticeType6;
        FollowNoticeType followNoticeType7 = new FollowNoticeType("SPECIAL_UPDATE_DOUBLE_AVATAR_BUBBLE", 6, 154, "special_update_double_avatar");
        SPECIAL_UPDATE_DOUBLE_AVATAR_BUBBLE = followNoticeType7;
        FollowNoticeType followNoticeType8 = new FollowNoticeType("HIGH_VALUE_BUBBLE", 7, 155, "high_value_update_single_avatar");
        HIGH_VALUE_BUBBLE = followNoticeType8;
        FollowNoticeType[] followNoticeTypeArr = {followNoticeType, followNoticeType2, followNoticeType3, followNoticeType4, followNoticeType5, followNoticeType6, followNoticeType7, followNoticeType8};
        $VALUES = followNoticeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(followNoticeTypeArr);
    }

    public static FollowNoticeType valueOf(String str) {
        return (FollowNoticeType) Enum.valueOf(FollowNoticeType.class, str);
    }

    public FollowNoticeType(String str, int i, int i2, String str2) {
        this.group = i2;
        this.componentId = str2;
    }
}
