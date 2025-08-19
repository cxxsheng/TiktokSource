package com.bytedance.android.shopping.new_cart.viewmodel;

import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes53.dex */
public final class CartState implements State {
    public int fpsValue;
    public boolean hasMore;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.hasMore), Integer.valueOf(this.fpsValue)};
    }

    public final CartState copy(boolean z, int i) {
        return new CartState(z, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CartState) {
            return CheckNpe.checkEqual(((CartState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CartState:%s,%s", getObjects());
    }

    public final int getFpsValue() {
        return this.fpsValue;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public CartState() {
        this(true, 0);
    }

    public final void setFpsValue(int i) {
        this.fpsValue = i;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public CartState(boolean z, int i) {
        this.hasMore = z;
        this.fpsValue = i;
    }
}
