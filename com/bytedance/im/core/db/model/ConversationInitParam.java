package com.bytedance.im.core.db.model;

/* loaded from: classes37.dex */
public final class ConversationInitParam {
    public final boolean LIZ;
    public final ConversationLoadMetrics LIZIZ;
    public final int LIZJ;

    public static final class Companion {
    }

    public final int getLimit() {
        return this.LIZJ;
    }

    public final ConversationLoadMetrics getMetrics() {
        return this.LIZIZ;
    }

    static {
        new Companion();
    }

    public ConversationInitParam(boolean z, ConversationLoadMetrics conversationLoadMetrics, int i) {
        this.LIZ = z;
        this.LIZIZ = conversationLoadMetrics;
        this.LIZJ = i;
    }
}
