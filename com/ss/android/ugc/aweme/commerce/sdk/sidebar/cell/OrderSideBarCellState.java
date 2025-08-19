package com.ss.android.ugc.aweme.commerce.sdk.sidebar.cell;

import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class OrderSideBarCellState implements State {
    public final String schema;
    public final boolean showRedDot;
    public final String subtitle;

    public final OrderSideBarCellState copy(boolean z, String str, String str2) {
        return new OrderSideBarCellState(z, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderSideBarCellState)) {
            return false;
        }
        OrderSideBarCellState orderSideBarCellState = (OrderSideBarCellState) obj;
        return this.showRedDot == orderSideBarCellState.showRedDot && Intrinsics.areEqual(this.subtitle, orderSideBarCellState.subtitle) && Intrinsics.areEqual(this.schema, orderSideBarCellState.schema);
    }

    public int hashCode() {
        int i = (this.showRedDot ? 1231 : 1237) * 31;
        String str = this.subtitle;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.schema;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderSideBarCellState(showRedDot=");
        sb.append(this.showRedDot);
        sb.append(", subtitle=");
        sb.append(this.subtitle);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSchema() {
        return this.schema;
    }

    public final boolean getShowRedDot() {
        return this.showRedDot;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public OrderSideBarCellState(boolean z, String str, String str2) {
        this.showRedDot = z;
        this.subtitle = str;
        this.schema = str2;
    }
}
