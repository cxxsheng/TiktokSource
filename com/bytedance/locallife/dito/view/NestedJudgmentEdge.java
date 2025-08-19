package com.bytedance.locallife.dito.view;

/* loaded from: classes32.dex */
public enum NestedJudgmentEdge {
    Top("top"),
    Bottom("bottom"),
    Both("both");

    public final String edge;

    public final String getEdge() {
        return this.edge;
    }

    NestedJudgmentEdge(String str) {
        this.edge = str;
    }
}
