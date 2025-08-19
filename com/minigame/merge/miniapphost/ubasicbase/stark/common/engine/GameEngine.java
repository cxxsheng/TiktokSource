package com.minigame.merge.miniapphost.ubasicbase.stark.common.engine;

/* loaded from: classes4.dex */
public enum GameEngine {
    None(0, "空引擎"),
    Unity(1, "Unity引擎"),
    UnityInstantGame(2, "Unity InstantGame"),
    UnityWebGL(3, "Unity WebGL"),
    Unreal4(4, "Unreal Engine 4"),
    GodotWebGL(5, "Godot WebGL");

    public final String desc;
    public final int engineMajorCode;

    public final String getDesc() {
        return this.desc;
    }

    public final int getEngineMajorCode() {
        return this.engineMajorCode;
    }

    GameEngine(int i, String str) {
        this.engineMajorCode = i;
        this.desc = str;
    }
}
