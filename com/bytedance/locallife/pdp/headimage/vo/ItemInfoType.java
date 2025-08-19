package com.bytedance.locallife.pdp.headimage.vo;

/* loaded from: classes13.dex */
public enum ItemInfoType {
    PIC(1),
    VIDEO(2),
    RATE(3);

    public final int type;

    public final int getType() {
        return this.type;
    }

    ItemInfoType(int i) {
        this.type = i;
    }
}
