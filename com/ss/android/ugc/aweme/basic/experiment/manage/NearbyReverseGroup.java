package com.ss.android.ugc.aweme.basic.experiment.manage;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class NearbyReverseGroup {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyReverseGroup[] $VALUES;
    public static final NearbyReverseGroup nearby_container_reverse;
    public static final NearbyReverseGroup nearby_remove_reverse;
    public static final NearbyReverseGroup nearby_tab_reverse;

    public static EnumEntries<NearbyReverseGroup> getEntries() {
        return $ENTRIES;
    }

    public static NearbyReverseGroup[] values() {
        return (NearbyReverseGroup[]) $VALUES.clone();
    }

    static {
        NearbyReverseGroup nearbyReverseGroup = new NearbyReverseGroup("nearby_container_reverse", 0);
        nearby_container_reverse = nearbyReverseGroup;
        NearbyReverseGroup nearbyReverseGroup2 = new NearbyReverseGroup("nearby_tab_reverse", 1);
        nearby_tab_reverse = nearbyReverseGroup2;
        NearbyReverseGroup nearbyReverseGroup3 = new NearbyReverseGroup("nearby_remove_reverse", 2);
        nearby_remove_reverse = nearbyReverseGroup3;
        NearbyReverseGroup[] nearbyReverseGroupArr = {nearbyReverseGroup, nearbyReverseGroup2, nearbyReverseGroup3};
        $VALUES = nearbyReverseGroupArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyReverseGroupArr);
    }

    public static NearbyReverseGroup valueOf(String str) {
        return (NearbyReverseGroup) Enum.valueOf(NearbyReverseGroup.class, str);
    }

    public NearbyReverseGroup(String str, int i) {
    }
}
