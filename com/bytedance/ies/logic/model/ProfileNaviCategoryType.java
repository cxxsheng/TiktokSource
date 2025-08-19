package com.bytedance.ies.logic.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class ProfileNaviCategoryType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProfileNaviCategoryType[] $VALUES;
    public static final ProfileNaviCategoryType COLLECTION;
    public static final ProfileNaviCategoryType COLOR_PICKER;
    public static final ProfileNaviCategoryType GRID;

    public static EnumEntries<ProfileNaviCategoryType> getEntries() {
        return $ENTRIES;
    }

    public static ProfileNaviCategoryType[] values() {
        return (ProfileNaviCategoryType[]) $VALUES.clone();
    }

    static {
        ProfileNaviCategoryType profileNaviCategoryType = new ProfileNaviCategoryType("COLOR_PICKER", 0);
        COLOR_PICKER = profileNaviCategoryType;
        ProfileNaviCategoryType profileNaviCategoryType2 = new ProfileNaviCategoryType("GRID", 1);
        GRID = profileNaviCategoryType2;
        ProfileNaviCategoryType profileNaviCategoryType3 = new ProfileNaviCategoryType("COLLECTION", 2);
        COLLECTION = profileNaviCategoryType3;
        ProfileNaviCategoryType[] profileNaviCategoryTypeArr = {profileNaviCategoryType, profileNaviCategoryType2, profileNaviCategoryType3};
        $VALUES = profileNaviCategoryTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(profileNaviCategoryTypeArr);
    }

    public static ProfileNaviCategoryType valueOf(String str) {
        return (ProfileNaviCategoryType) Enum.valueOf(ProfileNaviCategoryType.class, str);
    }

    public ProfileNaviCategoryType(String str, int i) {
    }
}
