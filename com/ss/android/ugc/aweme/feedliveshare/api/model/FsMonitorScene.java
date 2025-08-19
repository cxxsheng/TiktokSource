package com.ss.android.ugc.aweme.feedliveshare.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FsMonitorScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FsMonitorScene[] $VALUES;
    public static final FsMonitorScene LIVE;
    public static final FsMonitorScene VOIP;
    public final String prefix;

    public static EnumEntries<FsMonitorScene> getEntries() {
        return $ENTRIES;
    }

    public final String getPrefix() {
        return this.prefix;
    }

    public static FsMonitorScene[] values() {
        return (FsMonitorScene[]) $VALUES.clone();
    }

    static {
        FsMonitorScene fsMonitorScene = new FsMonitorScene("LIVE", 0, "ttlive_");
        LIVE = fsMonitorScene;
        FsMonitorScene fsMonitorScene2 = new FsMonitorScene("VOIP", 1, "voip_");
        VOIP = fsMonitorScene2;
        FsMonitorScene[] fsMonitorSceneArr = {fsMonitorScene, fsMonitorScene2};
        $VALUES = fsMonitorSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fsMonitorSceneArr);
    }

    public static FsMonitorScene valueOf(String str) {
        return (FsMonitorScene) Enum.valueOf(FsMonitorScene.class, str);
    }

    public FsMonitorScene(String str, int i, String str2) {
        this.prefix = str2;
    }
}
