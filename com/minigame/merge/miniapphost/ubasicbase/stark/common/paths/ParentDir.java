package com.minigame.merge.miniapphost.ubasicbase.stark.common.paths;

/* loaded from: classes4.dex */
public enum ParentDir {
    LIBRARY(0, "内部lib目录"),
    PACKAGE(1, "游戏apk目录"),
    EXTERNAL_FILES(2, "外部files目录"),
    EXTERNAL_CACHE(3, "外部cache目录"),
    INTERNAL_FILES(4, "内部files目录"),
    INTERNAL_CACHE(5, "内部cache目录");

    public final String desc;
    public final int value;

    public final String getDesc() {
        return this.desc;
    }

    public final int getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return String.valueOf(this.value);
    }

    ParentDir(int i, String str) {
        this.value = i;
        this.desc = str;
    }
}
