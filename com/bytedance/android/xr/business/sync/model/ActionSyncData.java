package com.bytedance.android.xr.business.sync.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ActionSyncData {
    public final int action;
    public final Object ext;

    public final ActionSyncData copy(int i, Object obj) {
        return new ActionSyncData(i, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActionSyncData)) {
            return false;
        }
        ActionSyncData actionSyncData = (ActionSyncData) obj;
        return this.action == actionSyncData.action && Intrinsics.areEqual(this.ext, actionSyncData.ext);
    }

    public int hashCode() {
        int i = this.action * 31;
        Object obj = this.ext;
        return i + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionSyncData(action=");
        sb.append(this.action);
        sb.append(", ext=");
        sb.append(this.ext);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAction() {
        return this.action;
    }

    public final Object getExt() {
        return this.ext;
    }

    public ActionSyncData(int i, Object obj) {
        this.action = i;
        this.ext = obj;
    }
}
