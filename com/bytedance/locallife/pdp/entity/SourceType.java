package com.bytedance.locallife.pdp.entity;

/* loaded from: classes13.dex */
public enum SourceType {
    LIVE_ROOM(1),
    LIVE_ANCHOR(2);

    public final int type;

    public final int getType() {
        return this.type;
    }

    SourceType(int i) {
        this.type = i;
    }
}
