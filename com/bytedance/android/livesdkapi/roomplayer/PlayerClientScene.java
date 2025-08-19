package com.bytedance.android.livesdkapi.roomplayer;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Deprecated(message = "向前兼容暴露, 后续使用 LivePlayerScene")
/* loaded from: classes9.dex */
public final class PlayerClientScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayerClientScene[] $VALUES;
    public static final PlayerClientScene PREVIEW;
    public static final PlayerClientScene REWARD_AD_PREVIEW;
    public final String scene;

    public static EnumEntries<PlayerClientScene> getEntries() {
        return $ENTRIES;
    }

    public final String getScene() {
        return this.scene;
    }

    public static PlayerClientScene[] values() {
        return (PlayerClientScene[]) $VALUES.clone();
    }

    static {
        PlayerClientScene playerClientScene = new PlayerClientScene("PREVIEW", 0, "preview");
        PREVIEW = playerClientScene;
        PlayerClientScene playerClientScene2 = new PlayerClientScene("REWARD_AD_PREVIEW", 1, "reward_ad_preview");
        REWARD_AD_PREVIEW = playerClientScene2;
        PlayerClientScene[] playerClientSceneArr = {playerClientScene, playerClientScene2};
        $VALUES = playerClientSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playerClientSceneArr);
    }

    public static PlayerClientScene valueOf(String str) {
        return (PlayerClientScene) Enum.valueOf(PlayerClientScene.class, str);
    }

    public PlayerClientScene(String str, int i, String str2) {
        this.scene = str2;
    }
}
