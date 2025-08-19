package com.bytedance.ies.nle.editor_jni;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public enum PlayerScene {
    DEFAULT(0),
    MV(1),
    ALGORITHM(2),
    CANVAS(3),
    ALGORTHM_WITH_CANVAS(4),
    UNKNOWN(5);

    public final int swigValue;

    public static class SwigNext {
        public static int LIZ;
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public static PlayerScene swigToEnum(int i) {
        PlayerScene[] playerSceneArr = (PlayerScene[]) PlayerScene.class.getEnumConstants();
        if (i < playerSceneArr.length && i >= 0) {
            PlayerScene playerScene = playerSceneArr[i];
            if (playerScene.swigValue == i) {
                return playerScene;
            }
        }
        for (PlayerScene playerScene2 : playerSceneArr) {
            if (playerScene2.swigValue == i) {
                return playerScene2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum ");
        sb.append(PlayerScene.class);
        sb.append(" with value ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    PlayerScene() {
        int i = SwigNext.LIZ;
        SwigNext.LIZ = i + 1;
        this.swigValue = i;
    }

    PlayerScene(PlayerScene playerScene) {
        int i = playerScene.swigValue;
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }

    PlayerScene(int i) {
        this.swigValue = i;
        SwigNext.LIZ = i + 1;
    }
}
