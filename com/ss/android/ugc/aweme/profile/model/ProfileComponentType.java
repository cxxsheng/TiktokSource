package com.ss.android.ugc.aweme.profile.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ProfileComponentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProfileComponentType[] $VALUES;
    public static final ProfileComponentType FOLLOW_BUTTON;
    public final int type = 1;

    public static EnumEntries<ProfileComponentType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ProfileComponentType[] values() {
        return (ProfileComponentType[]) $VALUES.clone();
    }

    static {
        ProfileComponentType profileComponentType = new ProfileComponentType();
        FOLLOW_BUTTON = profileComponentType;
        ProfileComponentType[] profileComponentTypeArr = {profileComponentType};
        $VALUES = profileComponentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(profileComponentTypeArr);
    }

    public static ProfileComponentType valueOf(String str) {
        return (ProfileComponentType) Enum.valueOf(ProfileComponentType.class, str);
    }
}
