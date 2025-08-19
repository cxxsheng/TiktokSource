package com.ss.android.ugc.aweme.closefriends.other;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CloseFriendsPageStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CloseFriendsPageStage[] $VALUES;
    public static final CloseFriendsPageStage CAMERA;
    public static final CloseFriendsPageStage FEED;
    public static final CloseFriendsPageStage FEED_LIST;

    public static EnumEntries<CloseFriendsPageStage> getEntries() {
        return $ENTRIES;
    }

    public static CloseFriendsPageStage[] values() {
        return (CloseFriendsPageStage[]) $VALUES.clone();
    }

    static {
        CloseFriendsPageStage closeFriendsPageStage = new CloseFriendsPageStage("CAMERA", 0);
        CAMERA = closeFriendsPageStage;
        CloseFriendsPageStage closeFriendsPageStage2 = new CloseFriendsPageStage("FEED", 1);
        FEED = closeFriendsPageStage2;
        CloseFriendsPageStage closeFriendsPageStage3 = new CloseFriendsPageStage("FEED_LIST", 2);
        FEED_LIST = closeFriendsPageStage3;
        CloseFriendsPageStage[] closeFriendsPageStageArr = {closeFriendsPageStage, closeFriendsPageStage2, closeFriendsPageStage3};
        $VALUES = closeFriendsPageStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(closeFriendsPageStageArr);
    }

    public static CloseFriendsPageStage valueOf(String str) {
        return (CloseFriendsPageStage) Enum.valueOf(CloseFriendsPageStage.class, str);
    }

    public CloseFriendsPageStage(String str, int i) {
    }
}
