package com.ss.android.ugc.aweme.feed.plato.business.experience.restore.bean;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes21.dex */
public final class RestoreScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RestoreScene[] $VALUES;
    public static final RestoreScene SCENE_BACK_SELF_KILL;
    public static final RestoreScene SCENE_CHOOSE_FIRST_FEED;
    public static final RestoreScene SCENE_CHOOSE_FIRST_FEED_REMOTE;
    public static final RestoreScene SCENE_CRASH_OR_ANR;
    public static final RestoreScene SCENE_LAGGING_RESTART;
    public static final RestoreScene SCENE_PREPARING_ANR;
    public static final RestoreScene SCENE_SYSTEM_NOTIFY;
    public static final RestoreScene SCENE_UPDATE_APK;
    public final int priority;
    public final String scene;

    public static EnumEntries<RestoreScene> getEntries() {
        return $ENTRIES;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getScene() {
        return this.scene;
    }

    public static RestoreScene[] values() {
        return (RestoreScene[]) $VALUES.clone();
    }

    static {
        RestoreScene restoreScene = new RestoreScene("SCENE_BACK_SELF_KILL", 0, CameraPositionSearchWaitTime.DEFAULT, "back_self_kill");
        SCENE_BACK_SELF_KILL = restoreScene;
        RestoreScene restoreScene2 = new RestoreScene("SCENE_LAGGING_RESTART", 1, CameraPositionSearchWaitTime.DEFAULT, "lagging_restart");
        SCENE_LAGGING_RESTART = restoreScene2;
        RestoreScene restoreScene3 = new RestoreScene("SCENE_CRASH_OR_ANR", 2, CameraPositionSearchWaitTime.DEFAULT, "crash_or_and");
        SCENE_CRASH_OR_ANR = restoreScene3;
        RestoreScene restoreScene4 = new RestoreScene("SCENE_CHOOSE_FIRST_FEED", 3, 100, "choose_first_feed");
        SCENE_CHOOSE_FIRST_FEED = restoreScene4;
        RestoreScene restoreScene5 = new RestoreScene("SCENE_CHOOSE_FIRST_FEED_REMOTE", 4, 100, "choose_first_feed_remote");
        SCENE_CHOOSE_FIRST_FEED_REMOTE = restoreScene5;
        RestoreScene restoreScene6 = new RestoreScene("SCENE_PREPARING_ANR", 5, CameraPositionSearchWaitTime.DEFAULT, "preparing_anr");
        SCENE_PREPARING_ANR = restoreScene6;
        RestoreScene restoreScene7 = new RestoreScene("SCENE_SYSTEM_NOTIFY", 6, CameraPositionSearchWaitTime.DEFAULT, "system_notify");
        SCENE_SYSTEM_NOTIFY = restoreScene7;
        RestoreScene restoreScene8 = new RestoreScene("SCENE_UPDATE_APK", 7, 150, "update_apk");
        SCENE_UPDATE_APK = restoreScene8;
        RestoreScene[] restoreSceneArr = {restoreScene, restoreScene2, restoreScene3, restoreScene4, restoreScene5, restoreScene6, restoreScene7, restoreScene8};
        $VALUES = restoreSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(restoreSceneArr);
    }

    public static RestoreScene valueOf(String str) {
        return (RestoreScene) Enum.valueOf(RestoreScene.class, str);
    }

    public RestoreScene(String str, int i, int i2, String str2) {
        this.priority = i2;
        this.scene = str2;
    }
}
