package com.ss.android.ugc.aweme.im.sdk.relations.core.active.def;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class UserActiveReportScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UserActiveReportScene[] $VALUES;
    public static final UserActiveReportScene COLD_UP;
    public static final UserActiveReportScene FRONT;
    public static final UserActiveReportScene FRONTIER_FAIL;
    public static final UserActiveReportScene HEARTBEAT;
    public static final UserActiveReportScene LOGIN;
    public final String value;

    public static EnumEntries<UserActiveReportScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static UserActiveReportScene[] values() {
        return (UserActiveReportScene[]) $VALUES.clone();
    }

    static {
        UserActiveReportScene userActiveReportScene = new UserActiveReportScene("HEARTBEAT", 0, "heartbeat");
        HEARTBEAT = userActiveReportScene;
        UserActiveReportScene userActiveReportScene2 = new UserActiveReportScene("LOGIN", 1, "login");
        LOGIN = userActiveReportScene2;
        UserActiveReportScene userActiveReportScene3 = new UserActiveReportScene("FRONT", 2, "font");
        FRONT = userActiveReportScene3;
        UserActiveReportScene userActiveReportScene4 = new UserActiveReportScene("COLD_UP", 3, "coldup");
        COLD_UP = userActiveReportScene4;
        UserActiveReportScene userActiveReportScene5 = new UserActiveReportScene("FRONTIER_FAIL", 4, "frontier_fail");
        FRONTIER_FAIL = userActiveReportScene5;
        UserActiveReportScene[] userActiveReportSceneArr = {userActiveReportScene, userActiveReportScene2, userActiveReportScene3, userActiveReportScene4, userActiveReportScene5};
        $VALUES = userActiveReportSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(userActiveReportSceneArr);
    }

    public static UserActiveReportScene valueOf(String str) {
        return (UserActiveReportScene) Enum.valueOf(UserActiveReportScene.class, str);
    }

    public UserActiveReportScene(String str, int i, String str2) {
        this.value = str2;
    }
}
