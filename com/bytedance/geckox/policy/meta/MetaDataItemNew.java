package com.bytedance.geckox.policy.meta;

import X.C1560860qbx;
import java.io.Serializable;

/* loaded from: classes26.dex */
public final class MetaDataItemNew implements Serializable {
    public static final C1560860qbx Companion = new Object() { // from class: X.0qbx
    };
    public static final long serialVersionUID = 2;
    public boolean allowUpdate;
    public long lastCleanTimeStamp;
    public long lastReadTimeStamp;

    public final boolean getAllowUpdate() {
        return this.allowUpdate;
    }

    public final long getLastCleanTimeStamp() {
        return this.lastCleanTimeStamp;
    }

    public final long getLastReadTimeStamp() {
        return this.lastReadTimeStamp;
    }

    public final void setAllowUpdate(boolean z) {
        this.allowUpdate = z;
    }

    public final void setLastCleanTimeStamp(long j) {
        this.lastCleanTimeStamp = j;
    }

    public final void setLastReadTimeStamp(long j) {
        this.lastReadTimeStamp = j;
    }

    public MetaDataItemNew(long j, boolean z, long j2) {
        this.lastReadTimeStamp = j;
        this.allowUpdate = z;
        this.lastCleanTimeStamp = j2;
    }
}
