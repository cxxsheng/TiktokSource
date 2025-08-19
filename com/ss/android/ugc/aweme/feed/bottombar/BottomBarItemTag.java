package com.ss.android.ugc.aweme.feed.bottombar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class BottomBarItemTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BottomBarItemTag[] $VALUES;
    public static final BottomBarItemTag LeftIcon;
    public static final BottomBarItemTag LeftMainText;
    public static final BottomBarItemTag RightCapsuleIcon;
    public static final BottomBarItemTag RightCapsuleText;
    public static final BottomBarItemTag RightIcon;
    public static final BottomBarItemTag RightSubText;

    public static EnumEntries<BottomBarItemTag> getEntries() {
        return $ENTRIES;
    }

    public static BottomBarItemTag[] values() {
        return (BottomBarItemTag[]) $VALUES.clone();
    }

    static {
        BottomBarItemTag bottomBarItemTag = new BottomBarItemTag("LeftIcon", 0);
        LeftIcon = bottomBarItemTag;
        BottomBarItemTag bottomBarItemTag2 = new BottomBarItemTag("LeftMainText", 1);
        LeftMainText = bottomBarItemTag2;
        BottomBarItemTag bottomBarItemTag3 = new BottomBarItemTag("RightSubText", 2);
        RightSubText = bottomBarItemTag3;
        BottomBarItemTag bottomBarItemTag4 = new BottomBarItemTag("RightIcon", 3);
        RightIcon = bottomBarItemTag4;
        BottomBarItemTag bottomBarItemTag5 = new BottomBarItemTag("RightCapsuleIcon", 4);
        RightCapsuleIcon = bottomBarItemTag5;
        BottomBarItemTag bottomBarItemTag6 = new BottomBarItemTag("RightCapsuleText", 5);
        RightCapsuleText = bottomBarItemTag6;
        BottomBarItemTag[] bottomBarItemTagArr = {bottomBarItemTag, bottomBarItemTag2, bottomBarItemTag3, bottomBarItemTag4, bottomBarItemTag5, bottomBarItemTag6};
        $VALUES = bottomBarItemTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bottomBarItemTagArr);
    }

    public static BottomBarItemTag valueOf(String str) {
        return (BottomBarItemTag) Enum.valueOf(BottomBarItemTag.class, str);
    }

    public BottomBarItemTag(String str, int i) {
    }
}
