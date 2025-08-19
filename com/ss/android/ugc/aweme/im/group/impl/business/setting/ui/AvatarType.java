package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class AvatarType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AvatarType[] $VALUES;
    public static final AvatarType PICTURE;
    public static final AvatarType TEXT;
    public final int type;

    public static EnumEntries<AvatarType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static AvatarType[] values() {
        return (AvatarType[]) $VALUES.clone();
    }

    static {
        AvatarType avatarType = new AvatarType("TEXT", 0, 1);
        TEXT = avatarType;
        AvatarType avatarType2 = new AvatarType("PICTURE", 1, 2);
        PICTURE = avatarType2;
        AvatarType[] avatarTypeArr = {avatarType, avatarType2};
        $VALUES = avatarTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(avatarTypeArr);
    }

    public static AvatarType valueOf(String str) {
        return (AvatarType) Enum.valueOf(AvatarType.class, str);
    }

    public AvatarType(String str, int i, int i2) {
        this.type = i2;
    }
}
