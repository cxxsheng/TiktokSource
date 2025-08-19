package com.bytedance.bdp.appbase.meta.impl.pkg;

/* loaded from: classes4.dex */
public enum RequestType {
    normal(0),
    async(1),
    preload(2),
    silence(3);

    public final int intType;

    public final int getIntType() {
        return this.intType;
    }

    RequestType(int i) {
        this.intType = i;
    }
}
