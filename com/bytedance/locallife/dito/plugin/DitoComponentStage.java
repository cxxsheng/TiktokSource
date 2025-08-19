package com.bytedance.locallife.dito.plugin;

/* loaded from: classes32.dex */
public enum DitoComponentStage {
    UNKNOWN("unknown"),
    PARSE("parse"),
    BIND_DATA("bindData"),
    WILL_SHOW("willShow"),
    COMPLETE_SHOW("completeShow");

    public final String stageStr;

    public final String getStageStr() {
        return this.stageStr;
    }

    DitoComponentStage(String str) {
        this.stageStr = str;
    }
}
