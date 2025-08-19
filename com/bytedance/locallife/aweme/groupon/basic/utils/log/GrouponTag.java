package com.bytedance.locallife.aweme.groupon.basic.utils.log;

import X.C0UMF;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class GrouponTag implements C0UMF {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GrouponTag[] $VALUES;
    public static final GrouponTag ERROR;
    public static final GrouponTag GROUPON_NITA;
    public static final GrouponTag HOMEPAGE_REFRESH;
    public final String tag;

    public static EnumEntries<GrouponTag> getEntries() {
        return $ENTRIES;
    }

    @Override // X.C0UMF
    public String getTag() {
        return this.tag;
    }

    public static GrouponTag[] values() {
        return (GrouponTag[]) $VALUES.clone();
    }

    static {
        GrouponTag grouponTag = new GrouponTag("ERROR", 0, "Groupon_Error");
        ERROR = grouponTag;
        GrouponTag grouponTag2 = new GrouponTag("HOMEPAGE_REFRESH", 1, "Homepage_Refresh");
        HOMEPAGE_REFRESH = grouponTag2;
        GrouponTag grouponTag3 = new GrouponTag("GROUPON_NITA", 2, "Groupon_Nita");
        GROUPON_NITA = grouponTag3;
        GrouponTag[] grouponTagArr = {grouponTag, grouponTag2, grouponTag3};
        $VALUES = grouponTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(grouponTagArr);
    }

    public static GrouponTag valueOf(String str) {
        return (GrouponTag) Enum.valueOf(GrouponTag.class, str);
    }

    public GrouponTag(String str, int i, String str2) {
        this.tag = str2;
    }
}
