package com.minigame.merge.miniapphost.ubasicbase.stark.common.engine;

/* loaded from: classes4.dex */
public enum GameEngineVersion {
    None(0, "None"),
    Unity2019_4_4_LTS(1001, "Unity引擎"),
    Unity2019_4_4_LTS_Multipack(1002, "Unity引擎，分包下载"),
    UnityInstantGame_0_1_5a(2001, "Unity InstantGame"),
    UnityWebGL_Unity2019_4_4_LTS(3001, "Unity引擎，WebGL"),
    Unreal_4_26(4001, "Unreal engine 4.26"),
    GodotWebGL_3_x(5001, "godot WebGL 3.x");

    public final String desc;
    public final int engineCode;

    public final String getDesc() {
        return this.desc;
    }

    public final int getEngineCode() {
        return this.engineCode;
    }

    GameEngineVersion(int i, String str) {
        this.engineCode = i;
        this.desc = str;
    }
}
