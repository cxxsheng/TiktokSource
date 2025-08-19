package com.ss.android.ugc.aweme.miniluna.idl.userartist;

import X.C2198351Au6;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class UserArtistType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UserArtistType[] $VALUES;
    public static final UserArtistType ARTIST;
    public static final C2198351Au6 Companion;
    public static final UserArtistType USER;
    public static final UserArtistType USER_ARTIST;
    public final int type;

    public static EnumEntries<UserArtistType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static UserArtistType[] values() {
        return (UserArtistType[]) $VALUES.clone();
    }

    public final boolean isArtist() {
        if (this != ARTIST && this != USER_ARTIST) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1Au6] */
    static {
        UserArtistType userArtistType = new UserArtistType("USER", 0, 0);
        USER = userArtistType;
        UserArtistType userArtistType2 = new UserArtistType("ARTIST", 1, 1);
        ARTIST = userArtistType2;
        UserArtistType userArtistType3 = new UserArtistType("USER_ARTIST", 2, 2);
        USER_ARTIST = userArtistType3;
        UserArtistType[] userArtistTypeArr = {userArtistType, userArtistType2, userArtistType3};
        $VALUES = userArtistTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(userArtistTypeArr);
        Companion = new Object() { // from class: X.1Au6
        };
    }

    public static UserArtistType valueOf(String str) {
        return (UserArtistType) Enum.valueOf(UserArtistType.class, str);
    }

    public UserArtistType(String str, int i, int i2) {
        this.type = i2;
    }
}
