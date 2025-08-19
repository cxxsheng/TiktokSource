package com.ss.ugc.aweme.creation;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class FriendStoryEntranceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FriendStoryEntranceType[] $VALUES;

    @SerializedName("3")
    public static final FriendStoryEntranceType FRIEND_STORY_ENTRANCE_ALBUM;

    @SerializedName("2")
    public static final FriendStoryEntranceType FRIEND_STORY_ENTRANCE_CAMERA;

    @SerializedName(ProfileManager.VERSION)
    public static final FriendStoryEntranceType FRIEND_STORY_ENTRANCE_NONE;
    public final int value;

    public static EnumEntries<FriendStoryEntranceType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static FriendStoryEntranceType[] values() {
        return (FriendStoryEntranceType[]) $VALUES.clone();
    }

    static {
        FriendStoryEntranceType friendStoryEntranceType = new FriendStoryEntranceType("FRIEND_STORY_ENTRANCE_NONE", 0, 1);
        FRIEND_STORY_ENTRANCE_NONE = friendStoryEntranceType;
        FriendStoryEntranceType friendStoryEntranceType2 = new FriendStoryEntranceType("FRIEND_STORY_ENTRANCE_CAMERA", 1, 2);
        FRIEND_STORY_ENTRANCE_CAMERA = friendStoryEntranceType2;
        FriendStoryEntranceType friendStoryEntranceType3 = new FriendStoryEntranceType("FRIEND_STORY_ENTRANCE_ALBUM", 2, 3);
        FRIEND_STORY_ENTRANCE_ALBUM = friendStoryEntranceType3;
        FriendStoryEntranceType[] friendStoryEntranceTypeArr = {friendStoryEntranceType, friendStoryEntranceType2, friendStoryEntranceType3};
        $VALUES = friendStoryEntranceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(friendStoryEntranceTypeArr);
    }

    public static FriendStoryEntranceType valueOf(String str) {
        return (FriendStoryEntranceType) Enum.valueOf(FriendStoryEntranceType.class, str);
    }

    public FriendStoryEntranceType(String str, int i, int i2) {
        this.value = i2;
    }
}
