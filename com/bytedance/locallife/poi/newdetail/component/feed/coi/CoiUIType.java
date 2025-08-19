package com.bytedance.locallife.poi.newdetail.component.feed.coi;

/* loaded from: classes13.dex */
public enum CoiUIType {
    TEXT("text"),
    ICON("icon"),
    RANK("rank");

    public final String type;

    public final String getType() {
        return this.type;
    }

    CoiUIType(String str) {
        this.type = str;
    }
}
