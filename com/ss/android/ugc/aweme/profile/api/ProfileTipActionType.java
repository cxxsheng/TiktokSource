package com.ss.android.ugc.aweme.profile.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class ProfileTipActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProfileTipActionType[] $VALUES;
    public static final ProfileTipActionType ACTION_CLICK;
    public static final ProfileTipActionType ACTION_CLOSE;
    public static final ProfileTipActionType ACTION_REFRESH;
    public static final ProfileTipActionType ACTION_SHOW;
    public final int value;

    public static EnumEntries<ProfileTipActionType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ProfileTipActionType[] values() {
        return (ProfileTipActionType[]) $VALUES.clone();
    }

    static {
        ProfileTipActionType profileTipActionType = new ProfileTipActionType("ACTION_SHOW", 0, 0);
        ACTION_SHOW = profileTipActionType;
        ProfileTipActionType profileTipActionType2 = new ProfileTipActionType("ACTION_CLICK", 1, 1);
        ACTION_CLICK = profileTipActionType2;
        ProfileTipActionType profileTipActionType3 = new ProfileTipActionType("ACTION_CLOSE", 2, 2);
        ACTION_CLOSE = profileTipActionType3;
        ProfileTipActionType profileTipActionType4 = new ProfileTipActionType("ACTION_REFRESH", 3, 3);
        ACTION_REFRESH = profileTipActionType4;
        ProfileTipActionType[] profileTipActionTypeArr = {profileTipActionType, profileTipActionType2, profileTipActionType3, profileTipActionType4};
        $VALUES = profileTipActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(profileTipActionTypeArr);
    }

    public static ProfileTipActionType valueOf(String str) {
        return (ProfileTipActionType) Enum.valueOf(ProfileTipActionType.class, str);
    }

    public ProfileTipActionType(String str, int i, int i2) {
        this.value = i2;
    }
}
