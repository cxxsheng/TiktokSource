package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class AvatarAttachedType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AvatarAttachedType[] $VALUES;
    public static final AvatarAttachedType ONLINE;
    public static final AvatarAttachedType VERIFY;
    public final int type;

    public static EnumEntries<AvatarAttachedType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static AvatarAttachedType[] values() {
        return (AvatarAttachedType[]) $VALUES.clone();
    }

    static {
        AvatarAttachedType avatarAttachedType = new AvatarAttachedType("ONLINE", 0, 1);
        ONLINE = avatarAttachedType;
        AvatarAttachedType avatarAttachedType2 = new AvatarAttachedType("VERIFY", 1, 2);
        VERIFY = avatarAttachedType2;
        AvatarAttachedType[] avatarAttachedTypeArr = {avatarAttachedType, avatarAttachedType2};
        $VALUES = avatarAttachedTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(avatarAttachedTypeArr);
    }

    public static AvatarAttachedType valueOf(String str) {
        return (AvatarAttachedType) Enum.valueOf(AvatarAttachedType.class, str);
    }

    public AvatarAttachedType(String str, int i, int i2) {
        this.type = i2;
    }
}
