package com.bytedance.bpea.basics;

/* loaded from: classes14.dex */
public enum EntryCategory {
    BPEA_ENTRY(0),
    DIRECT_AUTH(1);

    public final int type;

    public final int getType() {
        return this.type;
    }

    EntryCategory(int i) {
        this.type = i;
    }
}
