package com.ss.android.ugc.aweme.feed.utils.task;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LiveExternalTaskScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveExternalTaskScene[] $VALUES;
    public static final LiveExternalTaskScene START_LIVE;
    public static final LiveExternalTaskScene STOP_LIVE;

    public static EnumEntries<LiveExternalTaskScene> getEntries() {
        return $ENTRIES;
    }

    public static LiveExternalTaskScene[] values() {
        return (LiveExternalTaskScene[]) $VALUES.clone();
    }

    static {
        LiveExternalTaskScene liveExternalTaskScene = new LiveExternalTaskScene("START_LIVE", 0);
        START_LIVE = liveExternalTaskScene;
        LiveExternalTaskScene liveExternalTaskScene2 = new LiveExternalTaskScene("STOP_LIVE", 1);
        STOP_LIVE = liveExternalTaskScene2;
        LiveExternalTaskScene[] liveExternalTaskSceneArr = {liveExternalTaskScene, liveExternalTaskScene2};
        $VALUES = liveExternalTaskSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveExternalTaskSceneArr);
    }

    public static LiveExternalTaskScene valueOf(String str) {
        return (LiveExternalTaskScene) Enum.valueOf(LiveExternalTaskScene.class, str);
    }

    public LiveExternalTaskScene(String str, int i) {
    }
}
