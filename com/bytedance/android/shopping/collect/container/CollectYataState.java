package com.bytedance.android.shopping.collect.container;

import X.C357010DsO;
import X.C357320Dst;
import com.bytedance.android.ec.core.data.Action;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CollectYataState implements State {
    public final C357320Dst collectLoadingStatus;
    public final Action<C357010DsO> refreshProtocolAction;

    public final CollectYataState copy(C357320Dst c357320Dst, Action<C357010DsO> action) {
        return new CollectYataState(c357320Dst, action);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectYataState)) {
            return false;
        }
        CollectYataState collectYataState = (CollectYataState) obj;
        return Intrinsics.areEqual(this.collectLoadingStatus, collectYataState.collectLoadingStatus) && Intrinsics.areEqual(this.refreshProtocolAction, collectYataState.refreshProtocolAction);
    }

    public int hashCode() {
        C357320Dst c357320Dst = this.collectLoadingStatus;
        int iHashCode = (c357320Dst == null ? 0 : c357320Dst.hashCode()) * 31;
        Action<C357010DsO> action = this.refreshProtocolAction;
        return iHashCode + (action != null ? action.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectYataState(collectLoadingStatus=");
        sb.append(this.collectLoadingStatus);
        sb.append(", refreshProtocolAction=");
        sb.append(this.refreshProtocolAction);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C357320Dst getCollectLoadingStatus() {
        return this.collectLoadingStatus;
    }

    public final Action<C357010DsO> getRefreshProtocolAction() {
        return this.refreshProtocolAction;
    }

    public CollectYataState() {
        this(null, null);
    }

    public CollectYataState(C357320Dst c357320Dst, Action<C357010DsO> action) {
        this.collectLoadingStatus = c357320Dst;
        this.refreshProtocolAction = action;
    }
}
