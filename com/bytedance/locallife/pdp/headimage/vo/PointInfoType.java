package com.bytedance.locallife.pdp.headimage.vo;

/* loaded from: classes13.dex */
public enum PointInfoType {
    MARQUEE(1),
    BUYER_SHOW(2),
    REC_DISH(3),
    RATE(4),
    SUPER_DISCOUNT(5);

    public final int type;

    public final int getType() {
        return this.type;
    }

    PointInfoType(int i) {
        this.type = i;
    }
}
