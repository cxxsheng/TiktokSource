package com.ss.android.ugc.aweme.profile.panda.core;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class ProfileLoadFailedType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProfileLoadFailedType[] $VALUES;
    public static final ProfileLoadFailedType POST;
    public static final ProfileLoadFailedType USER;

    public static EnumEntries<ProfileLoadFailedType> getEntries() {
        return $ENTRIES;
    }

    public static ProfileLoadFailedType[] values() {
        return (ProfileLoadFailedType[]) $VALUES.clone();
    }

    static {
        ProfileLoadFailedType profileLoadFailedType = new ProfileLoadFailedType("USER", 0);
        USER = profileLoadFailedType;
        ProfileLoadFailedType profileLoadFailedType2 = new ProfileLoadFailedType("POST", 1);
        POST = profileLoadFailedType2;
        ProfileLoadFailedType[] profileLoadFailedTypeArr = {profileLoadFailedType, profileLoadFailedType2};
        $VALUES = profileLoadFailedTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(profileLoadFailedTypeArr);
    }

    public static ProfileLoadFailedType valueOf(String str) {
        return (ProfileLoadFailedType) Enum.valueOf(ProfileLoadFailedType.class, str);
    }

    public ProfileLoadFailedType(String str, int i) {
    }
}
