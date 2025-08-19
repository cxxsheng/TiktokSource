package com.bytedance.ies.popviewmanager.persistence;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class LastLaunchMobScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LastLaunchMobScene[] $VALUES;
    public static final LastLaunchMobScene FirstStore;
    public static final LastLaunchMobScene FirstTrigger;
    public static final LastLaunchMobScene RefreshProactively;
    public final String value;

    public static EnumEntries<LastLaunchMobScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static LastLaunchMobScene[] values() {
        return (LastLaunchMobScene[]) $VALUES.clone();
    }

    static {
        LastLaunchMobScene lastLaunchMobScene = new LastLaunchMobScene("FirstStore", 0, "firstStore");
        FirstStore = lastLaunchMobScene;
        LastLaunchMobScene lastLaunchMobScene2 = new LastLaunchMobScene("FirstTrigger", 1, "firstTrigger");
        FirstTrigger = lastLaunchMobScene2;
        LastLaunchMobScene lastLaunchMobScene3 = new LastLaunchMobScene("RefreshProactively", 2, "refreshProactively");
        RefreshProactively = lastLaunchMobScene3;
        LastLaunchMobScene[] lastLaunchMobSceneArr = {lastLaunchMobScene, lastLaunchMobScene2, lastLaunchMobScene3};
        $VALUES = lastLaunchMobSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lastLaunchMobSceneArr);
    }

    public static LastLaunchMobScene valueOf(String str) {
        return (LastLaunchMobScene) Enum.valueOf(LastLaunchMobScene.class, str);
    }

    public LastLaunchMobScene(String str, int i, String str2) {
        this.value = str2;
    }
}
