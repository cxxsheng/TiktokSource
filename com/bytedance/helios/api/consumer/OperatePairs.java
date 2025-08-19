package com.bytedance.helios.api.consumer;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class OperatePairs {
    public final String changedKey;
    public final String changedValue;
    public final String originKey;
    public final String originValue;

    private Object[] getObjects() {
        return new Object[]{this.originKey, this.originValue, this.changedKey, this.changedValue};
    }

    public final OperatePairs copy(String str, String str2, String str3, String str4) {
        return new OperatePairs(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OperatePairs) {
            return CheckNpe.checkEqual(((OperatePairs) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OperatePairs:%s,%s,%s,%s", getObjects());
    }

    public final String getChangedKey() {
        return this.changedKey;
    }

    public final String getChangedValue() {
        return this.changedValue;
    }

    public final String getOriginKey() {
        return this.originKey;
    }

    public final String getOriginValue() {
        return this.originValue;
    }

    public OperatePairs() {
        this(null, null, null, null);
    }

    public OperatePairs(String str, String str2, String str3, String str4) {
        this.originKey = str;
        this.originValue = str2;
        this.changedKey = str3;
        this.changedValue = str4;
    }
}
