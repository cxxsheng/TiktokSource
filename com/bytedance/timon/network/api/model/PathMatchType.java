package com.bytedance.timon.network.api.model;

/* loaded from: classes21.dex */
public enum PathMatchType {
    PathMatchTypeAllEqual(0),
    PathMatchTypePathReg(1),
    PathMatchTypeHostReg(2),
    PathMatchTypeHostPathReg(3);

    public final int matchType;

    public final int getMatchType() {
        return this.matchType;
    }

    PathMatchType(int i) {
        this.matchType = i;
    }
}
