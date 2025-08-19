package com.ss.android.ugc.aweme.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class SyncScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SyncScene[] $VALUES;
    public static final SyncScene FOLLOWER_LIST_REFRESH;
    public static final SyncScene FOLLOWING_LIST_REFRESH;
    public final String value;

    public static EnumEntries<SyncScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SyncScene[] values() {
        return (SyncScene[]) $VALUES.clone();
    }

    static {
        SyncScene syncScene = new SyncScene("FOLLOWING_LIST_REFRESH", 0, "following_list_refresh");
        FOLLOWING_LIST_REFRESH = syncScene;
        SyncScene syncScene2 = new SyncScene("FOLLOWER_LIST_REFRESH", 1, "follower_list_refresh");
        FOLLOWER_LIST_REFRESH = syncScene2;
        SyncScene[] syncSceneArr = {syncScene, syncScene2};
        $VALUES = syncSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(syncSceneArr);
    }

    public static SyncScene valueOf(String str) {
        return (SyncScene) Enum.valueOf(SyncScene.class, str);
    }

    public SyncScene(String str, int i, String str2) {
        this.value = str2;
    }
}
