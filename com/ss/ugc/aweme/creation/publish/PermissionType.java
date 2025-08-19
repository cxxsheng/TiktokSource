package com.ss.ugc.aweme.creation.publish;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class PermissionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PermissionType[] $VALUES;

    @SerializedName("5")
    public static final PermissionType CloseFriends;

    @SerializedName("3")
    public static final PermissionType Excluded;

    @SerializedName("2")
    public static final PermissionType Friends;

    @SerializedName("163")
    public static final PermissionType Mate;

    @SerializedName("4")
    public static final PermissionType PartSee;

    @SerializedName(ProfileManager.VERSION)
    public static final PermissionType Private;

    @SerializedName("0")
    public static final PermissionType Public;
    public final int value;

    public static EnumEntries<PermissionType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PermissionType[] values() {
        return (PermissionType[]) $VALUES.clone();
    }

    static {
        PermissionType permissionType = new PermissionType("Public", 0, 0);
        Public = permissionType;
        PermissionType permissionType2 = new PermissionType("Private", 1, 1);
        Private = permissionType2;
        PermissionType permissionType3 = new PermissionType("Friends", 2, 2);
        Friends = permissionType3;
        PermissionType permissionType4 = new PermissionType("Excluded", 3, 3);
        Excluded = permissionType4;
        PermissionType permissionType5 = new PermissionType("PartSee", 4, 4);
        PartSee = permissionType5;
        PermissionType permissionType6 = new PermissionType("CloseFriends", 5, 5);
        CloseFriends = permissionType6;
        PermissionType permissionType7 = new PermissionType("Mate", 6, 163);
        Mate = permissionType7;
        PermissionType[] permissionTypeArr = {permissionType, permissionType2, permissionType3, permissionType4, permissionType5, permissionType6, permissionType7};
        $VALUES = permissionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(permissionTypeArr);
    }

    public static PermissionType valueOf(String str) {
        return (PermissionType) Enum.valueOf(PermissionType.class, str);
    }

    public PermissionType(String str, int i, int i2) {
        this.value = i2;
    }
}
