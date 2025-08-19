package com.ss.android.ugc.aweme.im.sdk.group.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class AtCollectionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AtCollectionType[] $VALUES;
    public static final AtCollectionType MentionFansGroupMileBirthDay;
    public static final AtCollectionType MentionFansGroupMileFansCount;
    public static final AtCollectionType MentionLabelAll;
    public static final AtCollectionType MentionLabelUrgeLive;
    public static final AtCollectionType MentionLabelUrgeUpdate;
    public static final AtCollectionType MentionTypeMilestoneIdentityManage;
    public static final AtCollectionType MentionTypeMilestoneIdentitySingle;
    public static final AtCollectionType MentionTypeMilestoneLiveAnniversary;
    public final String title;
    public final int type;

    public static EnumEntries<AtCollectionType> getEntries() {
        return $ENTRIES;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public static AtCollectionType[] values() {
        return (AtCollectionType[]) $VALUES.clone();
    }

    static {
        AtCollectionType atCollectionType = new AtCollectionType("MentionLabelAll", 0, 1, "所有人");
        MentionLabelAll = atCollectionType;
        AtCollectionType atCollectionType2 = new AtCollectionType("MentionLabelUrgeUpdate", 1, 2, "求更新粉丝们");
        MentionLabelUrgeUpdate = atCollectionType2;
        AtCollectionType atCollectionType3 = new AtCollectionType("MentionFansGroupMileBirthDay", 2, 3, "发祝福的粉丝们");
        MentionFansGroupMileBirthDay = atCollectionType3;
        AtCollectionType atCollectionType4 = new AtCollectionType("MentionFansGroupMileFansCount", 3, 4, "发祝福的粉丝们");
        MentionFansGroupMileFansCount = atCollectionType4;
        AtCollectionType atCollectionType5 = new AtCollectionType("MentionLabelUrgeLive", 4, 5, "等待开播的粉丝们");
        MentionLabelUrgeLive = atCollectionType5;
        AtCollectionType atCollectionType6 = new AtCollectionType("MentionTypeMilestoneLiveAnniversary", 5, 6, "发祝福的粉丝们");
        MentionTypeMilestoneLiveAnniversary = atCollectionType6;
        AtCollectionType atCollectionType7 = new AtCollectionType("MentionTypeMilestoneIdentitySingle", 6, 7, "发祝福的粉丝们");
        MentionTypeMilestoneIdentitySingle = atCollectionType7;
        AtCollectionType atCollectionType8 = new AtCollectionType("MentionTypeMilestoneIdentityManage", 7, 8, "发祝福的粉丝们");
        MentionTypeMilestoneIdentityManage = atCollectionType8;
        AtCollectionType[] atCollectionTypeArr = {atCollectionType, atCollectionType2, atCollectionType3, atCollectionType4, atCollectionType5, atCollectionType6, atCollectionType7, atCollectionType8};
        $VALUES = atCollectionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(atCollectionTypeArr);
    }

    public static AtCollectionType valueOf(String str) {
        return (AtCollectionType) Enum.valueOf(AtCollectionType.class, str);
    }

    public AtCollectionType(String str, int i, int i2, String str2) {
        this.type = i2;
        this.title = str2;
    }
}
