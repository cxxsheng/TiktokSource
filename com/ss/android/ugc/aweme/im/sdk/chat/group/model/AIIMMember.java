package com.ss.android.ugc.aweme.im.sdk.chat.group.model;

/* loaded from: classes54.dex */
public final class AIIMMember extends IMMember {
    public boolean isMangoAIMention;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember
    public boolean isAI() {
        return true;
    }

    public final boolean isMangoAIMention() {
        return this.isMangoAIMention;
    }

    public final void setMangoAIMention(boolean z) {
        this.isMangoAIMention = z;
    }
}
