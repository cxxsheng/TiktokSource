package com.ss.android.ugc.aweme.feed.fakeicon;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class AppIconLocation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AppIconLocation[] $VALUES;
    public static final AppIconLocation DEFAULT;
    public static final AppIconLocation DESKTOP;
    public static final AppIconLocation FOLDER;
    public static final AppIconLocation UNKNOWN;

    public static EnumEntries<AppIconLocation> getEntries() {
        return $ENTRIES;
    }

    public static AppIconLocation[] values() {
        return (AppIconLocation[]) $VALUES.clone();
    }

    static {
        AppIconLocation appIconLocation = new AppIconLocation("DESKTOP", 0);
        DESKTOP = appIconLocation;
        AppIconLocation appIconLocation2 = new AppIconLocation("FOLDER", 1);
        FOLDER = appIconLocation2;
        AppIconLocation appIconLocation3 = new AppIconLocation("UNKNOWN", 2);
        UNKNOWN = appIconLocation3;
        AppIconLocation appIconLocation4 = new AppIconLocation("DEFAULT", 3);
        DEFAULT = appIconLocation4;
        AppIconLocation[] appIconLocationArr = {appIconLocation, appIconLocation2, appIconLocation3, appIconLocation4};
        $VALUES = appIconLocationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(appIconLocationArr);
    }

    public static AppIconLocation valueOf(String str) {
        return (AppIconLocation) Enum.valueOf(AppIconLocation.class, str);
    }

    public AppIconLocation(String str, int i) {
    }
}
