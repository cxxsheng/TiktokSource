package com.bytedance.salamander.anniex;

/* loaded from: classes49.dex */
public enum CoreViewType {
    AnnieXCard(0),
    BulletCard(1),
    BDXView(2);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    CoreViewType(long j) {
        this.value = j;
    }
}
