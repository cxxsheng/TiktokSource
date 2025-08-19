package com.bytedance.android.shopping.inflow.common.viewmodel;

import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class UselessState implements State {
    public final boolean placeholder;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.placeholder)};
    }

    public final UselessState copy(boolean z) {
        return new UselessState(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UselessState) {
            return CheckNpe.checkEqual(((UselessState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UselessState:%s", getObjects());
    }

    public final boolean getPlaceholder() {
        return this.placeholder;
    }

    public UselessState(boolean z) {
        this.placeholder = z;
    }
}
