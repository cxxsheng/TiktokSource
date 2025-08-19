package com.bytedance.android.shopping.sku.inner.container;

import X.C351400DjL;
import X.C351520DjX;
import com.bytedance.android.ec.core.data.Action;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuYataState implements State {
    public final Action<C351400DjL> refreshProtocolAction;
    public final C351520DjX skuLoadingStatus;

    public final SkuYataState copy(C351520DjX c351520DjX, Action<C351400DjL> action) {
        return new SkuYataState(c351520DjX, action);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuYataState)) {
            return false;
        }
        SkuYataState skuYataState = (SkuYataState) obj;
        return Intrinsics.areEqual(this.skuLoadingStatus, skuYataState.skuLoadingStatus) && Intrinsics.areEqual(this.refreshProtocolAction, skuYataState.refreshProtocolAction);
    }

    public int hashCode() {
        C351520DjX c351520DjX = this.skuLoadingStatus;
        int iHashCode = (c351520DjX == null ? 0 : c351520DjX.hashCode()) * 31;
        Action<C351400DjL> action = this.refreshProtocolAction;
        return iHashCode + (action != null ? action.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuYataState(skuLoadingStatus=");
        sb.append(this.skuLoadingStatus);
        sb.append(", refreshProtocolAction=");
        sb.append(this.refreshProtocolAction);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Action<C351400DjL> getRefreshProtocolAction() {
        return this.refreshProtocolAction;
    }

    public final C351520DjX getSkuLoadingStatus() {
        return this.skuLoadingStatus;
    }

    public SkuYataState() {
        this(null, null);
    }

    public SkuYataState(C351520DjX c351520DjX, Action<C351400DjL> action) {
        this.skuLoadingStatus = c351520DjX;
        this.refreshProtocolAction = action;
    }
}
