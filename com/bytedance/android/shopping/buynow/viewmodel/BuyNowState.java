package com.bytedance.android.shopping.buynow.viewmodel;

import com.bytedance.android.ec.core.data.Action;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BuyNowState implements State {
    public final Action<String> openSchemaAction;
    public final String queryLogID;

    public final BuyNowState copy(Action<String> action, String str) {
        return new BuyNowState(action, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BuyNowState)) {
            return false;
        }
        BuyNowState buyNowState = (BuyNowState) obj;
        return Intrinsics.areEqual(this.openSchemaAction, buyNowState.openSchemaAction) && Intrinsics.areEqual(this.queryLogID, buyNowState.queryLogID);
    }

    public int hashCode() {
        Action<String> action = this.openSchemaAction;
        int iHashCode = (action == null ? 0 : action.hashCode()) * 31;
        String str = this.queryLogID;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BuyNowState(openSchemaAction=");
        sb.append(this.openSchemaAction);
        sb.append(", queryLogID=");
        sb.append(this.queryLogID);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Action<String> getOpenSchemaAction() {
        return this.openSchemaAction;
    }

    public final String getQueryLogID() {
        return this.queryLogID;
    }

    public BuyNowState() {
        this(null, null);
    }

    public BuyNowState(Action<String> action, String str) {
        this.openSchemaAction = action;
        this.queryLogID = str;
    }
}
