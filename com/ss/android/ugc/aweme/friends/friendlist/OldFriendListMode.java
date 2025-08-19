package com.ss.android.ugc.aweme.friends.friendlist;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class OldFriendListMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OldFriendListMode[] $VALUES;
    public static final OldFriendListMode FriendsPageFriendsData;
    public static final OldFriendListMode MutualPageFriendsData;
    public static final OldFriendListMode MutualPageMutualData;
    public final boolean isMutualData;

    public static EnumEntries<OldFriendListMode> getEntries() {
        return $ENTRIES;
    }

    public final boolean isMutualData() {
        return this.isMutualData;
    }

    public static OldFriendListMode[] values() {
        return (OldFriendListMode[]) $VALUES.clone();
    }

    static {
        OldFriendListMode oldFriendListMode = new OldFriendListMode("FriendsPageFriendsData", 0, false);
        FriendsPageFriendsData = oldFriendListMode;
        OldFriendListMode oldFriendListMode2 = new OldFriendListMode("MutualPageFriendsData", 1, false);
        MutualPageFriendsData = oldFriendListMode2;
        OldFriendListMode oldFriendListMode3 = new OldFriendListMode("MutualPageMutualData", 2, true);
        MutualPageMutualData = oldFriendListMode3;
        OldFriendListMode[] oldFriendListModeArr = {oldFriendListMode, oldFriendListMode2, oldFriendListMode3};
        $VALUES = oldFriendListModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(oldFriendListModeArr);
    }

    public static OldFriendListMode valueOf(String str) {
        return (OldFriendListMode) Enum.valueOf(OldFriendListMode.class, str);
    }

    public OldFriendListMode(String str, int i, boolean z) {
        this.isMutualData = z;
    }
}
