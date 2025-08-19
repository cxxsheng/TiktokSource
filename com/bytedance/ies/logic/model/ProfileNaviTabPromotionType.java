package com.bytedance.ies.logic.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class ProfileNaviTabPromotionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProfileNaviTabPromotionType[] $VALUES;
    public static final ProfileNaviTabPromotionType DEFAULT;
    public static final ProfileNaviTabPromotionType REDDOT;

    public static EnumEntries<ProfileNaviTabPromotionType> getEntries() {
        return $ENTRIES;
    }

    public static ProfileNaviTabPromotionType[] values() {
        return (ProfileNaviTabPromotionType[]) $VALUES.clone();
    }

    static {
        ProfileNaviTabPromotionType profileNaviTabPromotionType = new ProfileNaviTabPromotionType("DEFAULT", 0);
        DEFAULT = profileNaviTabPromotionType;
        ProfileNaviTabPromotionType profileNaviTabPromotionType2 = new ProfileNaviTabPromotionType("REDDOT", 1);
        REDDOT = profileNaviTabPromotionType2;
        ProfileNaviTabPromotionType[] profileNaviTabPromotionTypeArr = {profileNaviTabPromotionType, profileNaviTabPromotionType2};
        $VALUES = profileNaviTabPromotionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(profileNaviTabPromotionTypeArr);
    }

    public static ProfileNaviTabPromotionType valueOf(String str) {
        return (ProfileNaviTabPromotionType) Enum.valueOf(ProfileNaviTabPromotionType.class, str);
    }

    public ProfileNaviTabPromotionType(String str, int i) {
    }
}
