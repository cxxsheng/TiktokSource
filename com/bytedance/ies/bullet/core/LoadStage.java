package com.bytedance.ies.bullet.core;

/* loaded from: classes26.dex */
public enum LoadStage {
    BEGIN("begin"),
    START_LOAD("start_load"),
    DOWNLOAD_TEMPLATE("download_template"),
    END("end"),
    UPDATE("update");

    public final String stage;

    public final String getStage() {
        return this.stage;
    }

    LoadStage(String str) {
        this.stage = str;
    }
}
