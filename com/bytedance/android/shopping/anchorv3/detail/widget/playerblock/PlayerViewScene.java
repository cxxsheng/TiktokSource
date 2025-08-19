package com.bytedance.android.shopping.anchorv3.detail.widget.playerblock;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class PlayerViewScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayerViewScene[] $VALUES;
    public static final PlayerViewScene SCENE_COMMENT_VIDEO;
    public static final PlayerViewScene SCENE_FLOAT_WINDOW_VIDEO;
    public static final PlayerViewScene SCENE_HEAD_GALLERY_VIDEO;
    public static final PlayerViewScene SCENE_HEAD_MORE_VIDEO;
    public static final PlayerViewScene SCENE_OTHERS;
    public static final PlayerViewScene SCENE_PLAY_BACK_VIDEO;
    public static final PlayerViewScene SCENE_PRODUCT_VIDEO;
    public final int type;

    public static EnumEntries<PlayerViewScene> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static PlayerViewScene[] values() {
        return (PlayerViewScene[]) $VALUES.clone();
    }

    static {
        PlayerViewScene playerViewScene = new PlayerViewScene("SCENE_PRODUCT_VIDEO", 0, 0);
        SCENE_PRODUCT_VIDEO = playerViewScene;
        PlayerViewScene playerViewScene2 = new PlayerViewScene("SCENE_COMMENT_VIDEO", 1, 1);
        SCENE_COMMENT_VIDEO = playerViewScene2;
        PlayerViewScene playerViewScene3 = new PlayerViewScene("SCENE_PLAY_BACK_VIDEO", 2, 2);
        SCENE_PLAY_BACK_VIDEO = playerViewScene3;
        PlayerViewScene playerViewScene4 = new PlayerViewScene("SCENE_FLOAT_WINDOW_VIDEO", 3, 3);
        SCENE_FLOAT_WINDOW_VIDEO = playerViewScene4;
        PlayerViewScene playerViewScene5 = new PlayerViewScene("SCENE_HEAD_MORE_VIDEO", 4, 4);
        SCENE_HEAD_MORE_VIDEO = playerViewScene5;
        PlayerViewScene playerViewScene6 = new PlayerViewScene("SCENE_HEAD_GALLERY_VIDEO", 5, 5);
        SCENE_HEAD_GALLERY_VIDEO = playerViewScene6;
        PlayerViewScene playerViewScene7 = new PlayerViewScene("SCENE_OTHERS", 6, 6);
        SCENE_OTHERS = playerViewScene7;
        PlayerViewScene[] playerViewSceneArr = {playerViewScene, playerViewScene2, playerViewScene3, playerViewScene4, playerViewScene5, playerViewScene6, playerViewScene7};
        $VALUES = playerViewSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playerViewSceneArr);
    }

    public static PlayerViewScene valueOf(String str) {
        return (PlayerViewScene) Enum.valueOf(PlayerViewScene.class, str);
    }

    public PlayerViewScene(String str, int i, int i2) {
        this.type = i2;
    }
}
