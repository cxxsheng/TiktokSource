package com.ss.android.ugc.aweme.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class RelationMob$TrackingOptions {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RelationMob$TrackingOptions[] $VALUES;
    public static final RelationMob$TrackingOptions IS_FRIENDS;
    public static final RelationMob$TrackingOptions IS_REAL_RELATION;
    public static final RelationMob$TrackingOptions RELATION_TAG;

    public static EnumEntries<RelationMob$TrackingOptions> getEntries() {
        return $ENTRIES;
    }

    public static RelationMob$TrackingOptions[] values() {
        return (RelationMob$TrackingOptions[]) $VALUES.clone();
    }

    static {
        RelationMob$TrackingOptions relationMob$TrackingOptions = new RelationMob$TrackingOptions("IS_FRIENDS", 0);
        IS_FRIENDS = relationMob$TrackingOptions;
        RelationMob$TrackingOptions relationMob$TrackingOptions2 = new RelationMob$TrackingOptions("RELATION_TAG", 1);
        RELATION_TAG = relationMob$TrackingOptions2;
        RelationMob$TrackingOptions relationMob$TrackingOptions3 = new RelationMob$TrackingOptions("IS_REAL_RELATION", 2);
        IS_REAL_RELATION = relationMob$TrackingOptions3;
        RelationMob$TrackingOptions[] relationMob$TrackingOptionsArr = {relationMob$TrackingOptions, relationMob$TrackingOptions2, relationMob$TrackingOptions3};
        $VALUES = relationMob$TrackingOptionsArr;
        $ENTRIES = EnumEntriesKt.enumEntries(relationMob$TrackingOptionsArr);
    }

    public static RelationMob$TrackingOptions valueOf(String str) {
        return (RelationMob$TrackingOptions) Enum.valueOf(RelationMob$TrackingOptions.class, str);
    }

    public RelationMob$TrackingOptions(String str, int i) {
    }
}
