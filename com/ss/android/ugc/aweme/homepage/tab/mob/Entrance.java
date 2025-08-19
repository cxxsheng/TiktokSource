package com.ss.android.ugc.aweme.homepage.tab.mob;

import com.ss.android.ugc.aweme.homepage.config.HomePageLeftEntranceList;
import com.ss.android.ugc.aweme.homepage.config.HomePageRightEntranceList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class Entrance {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Entrance[] $VALUES;
    public static final Entrance HOMEPAGE_LEFT_SIDEBAR;
    public static final Entrance HOMEPAGE_PUBLISH;
    public static final Entrance HOMEPAGE_RIGHT_SEARCH;
    public final boolean isMPFResumeMeansEntranceLeave;
    public final String mobString;

    public static EnumEntries<Entrance> getEntries() {
        return $ENTRIES;
    }

    public final String getMobString() {
        return this.mobString;
    }

    public final boolean isMPFResumeMeansEntranceLeave() {
        return this.isMPFResumeMeansEntranceLeave;
    }

    public static Entrance[] values() {
        return (Entrance[]) $VALUES.clone();
    }

    static {
        Entrance entrance = new Entrance("HOMEPAGE_LEFT_SIDEBAR", 0, HomePageLeftEntranceList.HOMEPAGE_LEFT_SIDEBAR.getId(), false);
        HOMEPAGE_LEFT_SIDEBAR = entrance;
        Entrance entrance2 = new Entrance("HOMEPAGE_RIGHT_SEARCH", 1, HomePageRightEntranceList.HOMEPAGE_RIGHT_SEARCH.getId(), true);
        HOMEPAGE_RIGHT_SEARCH = entrance2;
        Entrance entrance3 = new Entrance("HOMEPAGE_PUBLISH", 2, "homepage_publish", true);
        HOMEPAGE_PUBLISH = entrance3;
        Entrance[] entranceArr = {entrance, entrance2, entrance3};
        $VALUES = entranceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entranceArr);
    }

    public static Entrance valueOf(String str) {
        return (Entrance) Enum.valueOf(Entrance.class, str);
    }

    public Entrance(String str, int i, String str2, boolean z) {
        this.mobString = str2;
        this.isMPFResumeMeansEntranceLeave = z;
    }
}
