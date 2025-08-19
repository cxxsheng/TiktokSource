package com.ss.android.ugc.aweme.privacy.permissionpanel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class NearbyPermission {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyPermission[] $VALUES;
    public static final NearbyPermission ALLOW;
    public static final NearbyPermission NOT_ALLOW;
    public static final NearbyPermission PREFER;
    public final int value;

    public static EnumEntries<NearbyPermission> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static NearbyPermission[] values() {
        return (NearbyPermission[]) $VALUES.clone();
    }

    static {
        NearbyPermission nearbyPermission = new NearbyPermission("NOT_ALLOW", 0, 0);
        NOT_ALLOW = nearbyPermission;
        NearbyPermission nearbyPermission2 = new NearbyPermission("ALLOW", 1, 1);
        ALLOW = nearbyPermission2;
        NearbyPermission nearbyPermission3 = new NearbyPermission("PREFER", 2, 2);
        PREFER = nearbyPermission3;
        NearbyPermission[] nearbyPermissionArr = {nearbyPermission, nearbyPermission2, nearbyPermission3};
        $VALUES = nearbyPermissionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyPermissionArr);
    }

    public static NearbyPermission valueOf(String str) {
        return (NearbyPermission) Enum.valueOf(NearbyPermission.class, str);
    }

    public NearbyPermission(String str, int i, int i2) {
        this.value = i2;
    }
}
