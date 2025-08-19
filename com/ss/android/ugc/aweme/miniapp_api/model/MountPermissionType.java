package com.ss.android.ugc.aweme.miniapp_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class MountPermissionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MountPermissionType[] $VALUES;
    public static final MountPermissionType MicroAppMountPermissionAllMount = new MountPermissionType("MicroAppMountPermissionAllMount", 0, 1);
    public static final MountPermissionType MicroAppMountPermissionSelfMount = new MountPermissionType("MicroAppMountPermissionSelfMount", 1, 2);
    public static final MountPermissionType MicroAppMountPermissionTalentMount = new MountPermissionType("MicroAppMountPermissionTalentMount", 2, 4);
    public final int value;

    public static final /* synthetic */ MountPermissionType[] $values() {
        return new MountPermissionType[]{MicroAppMountPermissionAllMount, MicroAppMountPermissionSelfMount, MicroAppMountPermissionTalentMount};
    }

    public static EnumEntries<MountPermissionType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MountPermissionType[] values() {
        return (MountPermissionType[]) $VALUES.clone();
    }

    static {
        MountPermissionType[] mountPermissionTypeArr$values = $values();
        $VALUES = mountPermissionTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(mountPermissionTypeArr$values);
    }

    public static MountPermissionType valueOf(String str) {
        return (MountPermissionType) Enum.valueOf(MountPermissionType.class, str);
    }

    public MountPermissionType(String str, int i, int i2) {
        this.value = i2;
    }
}
