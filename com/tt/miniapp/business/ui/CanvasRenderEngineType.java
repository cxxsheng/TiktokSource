package com.tt.miniapp.business.ui;

/* loaded from: classes30.dex */
public enum CanvasRenderEngineType {
    SONIC("sonic"),
    KRYPTON("krypton");

    public final String type;

    public final String getType() {
        return this.type;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.type;
    }

    CanvasRenderEngineType(String str) {
        this.type = str;
    }
}
