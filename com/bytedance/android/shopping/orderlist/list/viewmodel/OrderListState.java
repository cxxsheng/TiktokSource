package com.bytedance.android.shopping.orderlist.list.viewmodel;

import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class OrderListState implements State {
    public final boolean none;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.none)};
    }

    public final OrderListState copy(boolean z) {
        return new OrderListState(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OrderListState) {
            return CheckNpe.checkEqual(((OrderListState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OrderListState:%s", getObjects());
    }

    public final boolean getNone() {
        return this.none;
    }

    public OrderListState() {
        this(true);
    }

    public OrderListState(boolean z) {
        this.none = z;
    }
}
