package com.bytedance.minigame.merge.appbase.service.protocol.engine;

/* loaded from: classes4.dex */
public enum GameEngineType {
    HELIUM("helium"),
    SONIC("sonic"),
    LYNX_KRYPTON("lynx_krypton");

    public final String type;

    public final String getType() {
        return this.type;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.type;
    }

    GameEngineType(String str) {
        this.type = str;
    }
}
