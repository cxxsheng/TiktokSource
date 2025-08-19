package com.bytedance.android.shopping.api.video;

import com.xiaomi.push.BuildConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class PlayerActionFactory$ACTION {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayerActionFactory$ACTION[] $VALUES;
    public static final PlayerActionFactory$ACTION BIND_DATA;
    public static final PlayerActionFactory$ACTION CREATE;
    public static final PlayerActionFactory$ACTION FINISH;
    public static final PlayerActionFactory$ACTION MUTE;
    public static final PlayerActionFactory$ACTION ON_FAILED;
    public static final PlayerActionFactory$ACTION ON_RENDER_FIRST_FRAME;
    public static final PlayerActionFactory$ACTION PAUSE;
    public static final PlayerActionFactory$ACTION PLAY_NEW_SESSION;
    public static final PlayerActionFactory$ACTION RELEASE;
    public static final PlayerActionFactory$ACTION RESUME;
    public static final PlayerActionFactory$ACTION STOP;
    public final String actionName;

    public static EnumEntries<PlayerActionFactory$ACTION> getEntries() {
        return $ENTRIES;
    }

    public final String getActionName() {
        return this.actionName;
    }

    public static PlayerActionFactory$ACTION[] values() {
        return (PlayerActionFactory$ACTION[]) $VALUES.clone();
    }

    static {
        PlayerActionFactory$ACTION playerActionFactory$ACTION = new PlayerActionFactory$ACTION("CREATE", 0, "create");
        CREATE = playerActionFactory$ACTION;
        PlayerActionFactory$ACTION playerActionFactory$ACTION2 = new PlayerActionFactory$ACTION("BIND_DATA", 1, "bindData");
        BIND_DATA = playerActionFactory$ACTION2;
        PlayerActionFactory$ACTION playerActionFactory$ACTION3 = new PlayerActionFactory$ACTION("PLAY_NEW_SESSION", 2, "playNewSession");
        PLAY_NEW_SESSION = playerActionFactory$ACTION3;
        PlayerActionFactory$ACTION playerActionFactory$ACTION4 = new PlayerActionFactory$ACTION("PAUSE", 3, "pause");
        PAUSE = playerActionFactory$ACTION4;
        PlayerActionFactory$ACTION playerActionFactory$ACTION5 = new PlayerActionFactory$ACTION("RESUME", 4, "resume");
        RESUME = playerActionFactory$ACTION5;
        PlayerActionFactory$ACTION playerActionFactory$ACTION6 = new PlayerActionFactory$ACTION("STOP", 5, "stop");
        STOP = playerActionFactory$ACTION6;
        PlayerActionFactory$ACTION playerActionFactory$ACTION7 = new PlayerActionFactory$ACTION("FINISH", 6, "finish");
        FINISH = playerActionFactory$ACTION7;
        PlayerActionFactory$ACTION playerActionFactory$ACTION8 = new PlayerActionFactory$ACTION("RELEASE", 7, BuildConfig.BUILD_TYPE);
        RELEASE = playerActionFactory$ACTION8;
        PlayerActionFactory$ACTION playerActionFactory$ACTION9 = new PlayerActionFactory$ACTION("MUTE", 8, "mute");
        MUTE = playerActionFactory$ACTION9;
        PlayerActionFactory$ACTION playerActionFactory$ACTION10 = new PlayerActionFactory$ACTION("ON_RENDER_FIRST_FRAME", 9, "onRenderFirstFrame");
        ON_RENDER_FIRST_FRAME = playerActionFactory$ACTION10;
        PlayerActionFactory$ACTION playerActionFactory$ACTION11 = new PlayerActionFactory$ACTION("ON_FAILED", 10, "on_failed");
        ON_FAILED = playerActionFactory$ACTION11;
        PlayerActionFactory$ACTION[] playerActionFactory$ACTIONArr = {playerActionFactory$ACTION, playerActionFactory$ACTION2, playerActionFactory$ACTION3, playerActionFactory$ACTION4, playerActionFactory$ACTION5, playerActionFactory$ACTION6, playerActionFactory$ACTION7, playerActionFactory$ACTION8, playerActionFactory$ACTION9, playerActionFactory$ACTION10, playerActionFactory$ACTION11};
        $VALUES = playerActionFactory$ACTIONArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playerActionFactory$ACTIONArr);
    }

    public static PlayerActionFactory$ACTION valueOf(String str) {
        return (PlayerActionFactory$ACTION) Enum.valueOf(PlayerActionFactory$ACTION.class, str);
    }

    public PlayerActionFactory$ACTION(String str, int i, String str2) {
        this.actionName = str2;
    }
}
