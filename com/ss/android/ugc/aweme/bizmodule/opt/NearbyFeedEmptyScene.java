package com.ss.android.ugc.aweme.bizmodule.opt;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class NearbyFeedEmptyScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyFeedEmptyScene[] $VALUES;
    public static final NearbyFeedEmptyScene BOTTOM_DISPLAY;
    public static final NearbyFeedEmptyScene FULL_DISPLAY;
    public final String showPosition;

    public static EnumEntries<NearbyFeedEmptyScene> getEntries() {
        return $ENTRIES;
    }

    public final String getShowPosition() {
        return this.showPosition;
    }

    public static NearbyFeedEmptyScene[] values() {
        return (NearbyFeedEmptyScene[]) $VALUES.clone();
    }

    static {
        NearbyFeedEmptyScene nearbyFeedEmptyScene = new NearbyFeedEmptyScene("FULL_DISPLAY", 0, "full_display");
        FULL_DISPLAY = nearbyFeedEmptyScene;
        NearbyFeedEmptyScene nearbyFeedEmptyScene2 = new NearbyFeedEmptyScene("BOTTOM_DISPLAY", 1, "bottom_display");
        BOTTOM_DISPLAY = nearbyFeedEmptyScene2;
        NearbyFeedEmptyScene[] nearbyFeedEmptySceneArr = {nearbyFeedEmptyScene, nearbyFeedEmptyScene2};
        $VALUES = nearbyFeedEmptySceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyFeedEmptySceneArr);
    }

    public static NearbyFeedEmptyScene valueOf(String str) {
        return (NearbyFeedEmptyScene) Enum.valueOf(NearbyFeedEmptyScene.class, str);
    }

    public NearbyFeedEmptyScene(String str, int i, String str2) {
        this.showPosition = str2;
    }
}
