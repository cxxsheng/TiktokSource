package com.ss.android.ugc.aweme.im.format.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class AvatarRoomRole {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AvatarRoomRole[] $VALUES;
    public static final AvatarRoomRole NotUsed;
    public static final AvatarRoomRole RoleAvatar;
    public static final AvatarRoomRole RoleUser;
    public final int code;

    public static EnumEntries<AvatarRoomRole> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static AvatarRoomRole[] values() {
        return (AvatarRoomRole[]) $VALUES.clone();
    }

    static {
        AvatarRoomRole avatarRoomRole = new AvatarRoomRole("NotUsed", 0, 0);
        NotUsed = avatarRoomRole;
        AvatarRoomRole avatarRoomRole2 = new AvatarRoomRole("RoleAvatar", 1, 1);
        RoleAvatar = avatarRoomRole2;
        AvatarRoomRole avatarRoomRole3 = new AvatarRoomRole("RoleUser", 2, 2);
        RoleUser = avatarRoomRole3;
        AvatarRoomRole[] avatarRoomRoleArr = {avatarRoomRole, avatarRoomRole2, avatarRoomRole3};
        $VALUES = avatarRoomRoleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(avatarRoomRoleArr);
    }

    public static AvatarRoomRole valueOf(String str) {
        return (AvatarRoomRole) Enum.valueOf(AvatarRoomRole.class, str);
    }

    public AvatarRoomRole(String str, int i, int i2) {
        this.code = i2;
    }
}
