package com.ss.android.ugc.aweme.performance;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class PreloadSceneConfigId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreloadSceneConfigId[] $VALUES;
    public static final PreloadSceneConfigId ADV_CONSOLE_AREA;
    public static final PreloadSceneConfigId ADV_PREVIEW_AREA;
    public static final PreloadSceneConfigId ADV_TOP_AREA;
    public static final PreloadSceneConfigId ADV_TRACK_CONTAINER;

    public static EnumEntries<PreloadSceneConfigId> getEntries() {
        return $ENTRIES;
    }

    public static PreloadSceneConfigId[] values() {
        return (PreloadSceneConfigId[]) $VALUES.clone();
    }

    static {
        PreloadSceneConfigId preloadSceneConfigId = new PreloadSceneConfigId("ADV_TOP_AREA", 0);
        ADV_TOP_AREA = preloadSceneConfigId;
        PreloadSceneConfigId preloadSceneConfigId2 = new PreloadSceneConfigId("ADV_PREVIEW_AREA", 1);
        ADV_PREVIEW_AREA = preloadSceneConfigId2;
        PreloadSceneConfigId preloadSceneConfigId3 = new PreloadSceneConfigId("ADV_CONSOLE_AREA", 2);
        ADV_CONSOLE_AREA = preloadSceneConfigId3;
        PreloadSceneConfigId preloadSceneConfigId4 = new PreloadSceneConfigId("ADV_TRACK_CONTAINER", 3);
        ADV_TRACK_CONTAINER = preloadSceneConfigId4;
        PreloadSceneConfigId[] preloadSceneConfigIdArr = {preloadSceneConfigId, preloadSceneConfigId2, preloadSceneConfigId3, preloadSceneConfigId4};
        $VALUES = preloadSceneConfigIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preloadSceneConfigIdArr);
    }

    public static PreloadSceneConfigId valueOf(String str) {
        return (PreloadSceneConfigId) Enum.valueOf(PreloadSceneConfigId.class, str);
    }

    public PreloadSceneConfigId(String str, int i) {
    }
}
