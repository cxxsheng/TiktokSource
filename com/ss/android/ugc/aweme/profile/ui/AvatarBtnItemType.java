package com.ss.android.ugc.aweme.profile.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AvatarBtnItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AvatarBtnItemType[] $VALUES;
    public static final AvatarBtnItemType DIGG_BUTTON;
    public static final AvatarBtnItemType DOWNLOAD_BUTTON;
    public static final AvatarBtnItemType FOLLOW_BUTTON;
    public static final AvatarBtnItemType SHARE_BUTTON;
    public final String type;

    public static EnumEntries<AvatarBtnItemType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static AvatarBtnItemType[] values() {
        return (AvatarBtnItemType[]) $VALUES.clone();
    }

    static {
        AvatarBtnItemType avatarBtnItemType = new AvatarBtnItemType("FOLLOW_BUTTON", 0, "follow");
        FOLLOW_BUTTON = avatarBtnItemType;
        AvatarBtnItemType avatarBtnItemType2 = new AvatarBtnItemType("SHARE_BUTTON", 1, "share");
        SHARE_BUTTON = avatarBtnItemType2;
        AvatarBtnItemType avatarBtnItemType3 = new AvatarBtnItemType("DOWNLOAD_BUTTON", 2, "download");
        DOWNLOAD_BUTTON = avatarBtnItemType3;
        AvatarBtnItemType avatarBtnItemType4 = new AvatarBtnItemType("DIGG_BUTTON", 3, "digg");
        DIGG_BUTTON = avatarBtnItemType4;
        AvatarBtnItemType[] avatarBtnItemTypeArr = {avatarBtnItemType, avatarBtnItemType2, avatarBtnItemType3, avatarBtnItemType4};
        $VALUES = avatarBtnItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(avatarBtnItemTypeArr);
    }

    public static AvatarBtnItemType valueOf(String str) {
        return (AvatarBtnItemType) Enum.valueOf(AvatarBtnItemType.class, str);
    }

    public AvatarBtnItemType(String str, int i, String str2) {
        this.type = str2;
    }
}
