package com.bytedance.locallife.poi.newdetail.task;

/* loaded from: classes32.dex */
public enum TaskStatus {
    FAIL(-1),
    NOT_KNOWN(0),
    SUCCESS(1);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    TaskStatus(int i) {
        this.value = i;
    }
}
