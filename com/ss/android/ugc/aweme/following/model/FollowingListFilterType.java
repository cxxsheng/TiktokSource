package com.ss.android.ugc.aweme.following.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class FollowingListFilterType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FollowingListFilterType[] $VALUES;
    public static final FollowingListFilterType Default;
    public static final FollowingListFilterType Ecom;
    public static final FollowingListFilterType FollowTogether;
    public final int id;

    public static EnumEntries<FollowingListFilterType> getEntries() {
        return $ENTRIES;
    }

    public final int getId() {
        return this.id;
    }

    public static FollowingListFilterType[] values() {
        return (FollowingListFilterType[]) $VALUES.clone();
    }

    static {
        FollowingListFilterType followingListFilterType = new FollowingListFilterType("Default", 0, 0);
        Default = followingListFilterType;
        FollowingListFilterType followingListFilterType2 = new FollowingListFilterType("Ecom", 1, 1);
        Ecom = followingListFilterType2;
        FollowingListFilterType followingListFilterType3 = new FollowingListFilterType("FollowTogether", 2, 2);
        FollowTogether = followingListFilterType3;
        FollowingListFilterType[] followingListFilterTypeArr = {followingListFilterType, followingListFilterType2, followingListFilterType3};
        $VALUES = followingListFilterTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(followingListFilterTypeArr);
    }

    public static FollowingListFilterType valueOf(String str) {
        return (FollowingListFilterType) Enum.valueOf(FollowingListFilterType.class, str);
    }

    public FollowingListFilterType(String str, int i, int i2) {
        this.id = i2;
    }
}
