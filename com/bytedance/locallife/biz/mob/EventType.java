package com.bytedance.locallife.biz.mob;

/* loaded from: classes17.dex */
public enum EventType {
    PAGE(2001),
    CLICK(3001),
    VIEW(2002);

    public final int type;

    public final int getType() {
        return this.type;
    }

    EventType(int i) {
        this.type = i;
    }
}
