package com.bytedance.dolphin_api.rerank.model;

/* loaded from: classes36.dex */
public enum FeedStatus {
    NONE(-1),
    ALREADY_SHOW(1),
    CURRENT_SHOW(2),
    NOT_SHOW(3);

    public final int status;

    public final int getStatus() {
        return this.status;
    }

    FeedStatus(int i) {
        this.status = i;
    }
}
