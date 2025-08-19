package com.ss.android.deviceregister.dtrait.model;

/* loaded from: classes3.dex */
public enum DTraitLogLevel {
    DEBUG("DEBUG"),
    WARN("warn"),
    ERROR("ERROR");

    public final String level;

    public String getLevel() {
        return this.level;
    }

    DTraitLogLevel(String str) {
        this.level = str;
    }
}
