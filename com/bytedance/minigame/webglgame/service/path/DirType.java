package com.bytedance.minigame.webglgame.service.path;

/* loaded from: classes4.dex */
public enum DirType {
    DIR_TEMP("dirTemp"),
    DIR_USER("dirUser"),
    DIR_PKG("dirPackage");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    DirType(String str) {
        this.value = str;
    }
}
