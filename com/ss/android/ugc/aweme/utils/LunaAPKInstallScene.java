package com.ss.android.ugc.aweme.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LunaAPKInstallScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LunaAPKInstallScene[] $VALUES;
    public static final LunaAPKInstallScene AUTO_DEFAULT;
    public static final LunaAPKInstallScene RETRY_ON_SESSION_FAIL;
    public static final LunaAPKInstallScene USER_CLICK;
    public static final LunaAPKInstallScene USER_NOTIFICATION_CLICK;
    public final String value;

    public static EnumEntries<LunaAPKInstallScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static LunaAPKInstallScene[] values() {
        return (LunaAPKInstallScene[]) $VALUES.clone();
    }

    static {
        LunaAPKInstallScene lunaAPKInstallScene = new LunaAPKInstallScene("USER_CLICK", 0, "user_click");
        USER_CLICK = lunaAPKInstallScene;
        LunaAPKInstallScene lunaAPKInstallScene2 = new LunaAPKInstallScene("AUTO_DEFAULT", 1, "auto_default");
        AUTO_DEFAULT = lunaAPKInstallScene2;
        LunaAPKInstallScene lunaAPKInstallScene3 = new LunaAPKInstallScene("RETRY_ON_SESSION_FAIL", 2, "retry_on_session_fail");
        RETRY_ON_SESSION_FAIL = lunaAPKInstallScene3;
        LunaAPKInstallScene lunaAPKInstallScene4 = new LunaAPKInstallScene("USER_NOTIFICATION_CLICK", 3, "user_notification_click");
        USER_NOTIFICATION_CLICK = lunaAPKInstallScene4;
        LunaAPKInstallScene[] lunaAPKInstallSceneArr = {lunaAPKInstallScene, lunaAPKInstallScene2, lunaAPKInstallScene3, lunaAPKInstallScene4};
        $VALUES = lunaAPKInstallSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lunaAPKInstallSceneArr);
    }

    public static LunaAPKInstallScene valueOf(String str) {
        return (LunaAPKInstallScene) Enum.valueOf(LunaAPKInstallScene.class, str);
    }

    public LunaAPKInstallScene(String str, int i, String str2) {
        this.value = str2;
    }
}
