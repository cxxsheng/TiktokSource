package com.bytedance.locallife.ability.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class AbilityInfo {
    public final int support;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.support)};
    }

    public final AbilityInfo copy(int i) {
        return new AbilityInfo(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AbilityInfo) {
            return CheckNpe.checkEqual(((AbilityInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AbilityInfo:%s", getObjects());
    }

    public final int getSupport() {
        return this.support;
    }

    public AbilityInfo(int i) {
        this.support = i;
    }
}
