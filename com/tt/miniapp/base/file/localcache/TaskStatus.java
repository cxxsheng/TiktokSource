package com.tt.miniapp.base.file.localcache;

/* loaded from: classes4.dex */
public enum TaskStatus {
    IDLE("idle"),
    EXECUTING("executing"),
    DONE("done"),
    FAIL("fail"),
    ABORT("abort");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    TaskStatus(String str) {
        this.value = str;
    }
}
