package com.bytedance.iesgurd.core;

/* loaded from: classes26.dex */
public enum BlockType {
    LAZY_UPDATE(1),
    CLEAN_BLOCKLIST(2),
    LOW_STORAGE(3),
    OCCASION_UPDATE(4);

    public final int type;

    public final int getType() {
        return this.type;
    }

    BlockType(int i) {
        this.type = i;
    }
}
