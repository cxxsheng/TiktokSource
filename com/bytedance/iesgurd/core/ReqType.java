package com.bytedance.iesgurd.core;

/* loaded from: classes26.dex */
public enum ReqType {
    NONE(-1),
    REGISTER_LATE(0),
    NORMAL(1),
    POLLING(3),
    BYTESYNC(4),
    LAZY(5),
    QUEUE(6),
    CUSTOM_REQUEST(7),
    UPDATE_BY_ACCESS(8),
    UPDATE_BY_PRE_ACCESS(9),
    PROBE(10);

    public final int type;

    public final int getType() {
        return this.type;
    }

    ReqType(int i) {
        this.type = i;
    }
}
