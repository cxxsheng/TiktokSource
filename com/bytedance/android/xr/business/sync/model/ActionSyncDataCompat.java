package com.bytedance.android.xr.business.sync.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ActionSyncDataCompat {
    public final ActionType action;
    public final Object ext;

    public final ActionSyncDataCompat copy(ActionType action, Object obj) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new ActionSyncDataCompat(action, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActionSyncDataCompat)) {
            return false;
        }
        ActionSyncDataCompat actionSyncDataCompat = (ActionSyncDataCompat) obj;
        return this.action == actionSyncDataCompat.action && Intrinsics.areEqual(this.ext, actionSyncDataCompat.ext);
    }

    public int hashCode() {
        int iHashCode = this.action.hashCode() * 31;
        Object obj = this.ext;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionSyncDataCompat(action=");
        sb.append(this.action);
        sb.append(", ext=");
        sb.append(this.ext);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ActionType getAction() {
        return this.action;
    }

    public final Object getExt() {
        return this.ext;
    }

    public ActionSyncDataCompat(ActionType action, Object obj) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.action = action;
        this.ext = obj;
    }
}
