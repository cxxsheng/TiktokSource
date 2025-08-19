package com.bytedance.android.shopping.orderlist.search.viewmodel;

import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class OrderSearchResultState implements State {
    public final boolean none;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.none)};
    }

    public final OrderSearchResultState copy(boolean z) {
        return new OrderSearchResultState(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OrderSearchResultState) {
            return CheckNpe.checkEqual(((OrderSearchResultState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OrderSearchResultState:%s", getObjects());
    }

    public final boolean getNone() {
        return this.none;
    }

    public OrderSearchResultState() {
        this(true);
    }

    public OrderSearchResultState(boolean z) {
        this.none = z;
    }
}
