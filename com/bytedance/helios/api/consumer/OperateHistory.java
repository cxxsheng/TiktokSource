package com.bytedance.helios.api.consumer;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class OperateHistory {
    public String operator;
    public List<OperatePairs> pairs;
    public String target;

    private Object[] getObjects() {
        return new Object[]{this.operator, this.target, this.pairs};
    }

    public final OperateHistory copy(String str, String str2, List<OperatePairs> list) {
        return new OperateHistory(str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OperateHistory) {
            return CheckNpe.checkEqual(((OperateHistory) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OperateHistory:%s,%s,%s", getObjects());
    }

    public final String getOperator() {
        return this.operator;
    }

    public final List<OperatePairs> getPairs() {
        return this.pairs;
    }

    public final String getTarget() {
        return this.target;
    }

    public OperateHistory() {
        this("", "", null);
    }

    public final void setOperator(String str) {
        this.operator = str;
    }

    public final void setPairs(List<OperatePairs> list) {
        this.pairs = list;
    }

    public final void setTarget(String str) {
        this.target = str;
    }

    public OperateHistory(String str, String str2, List<OperatePairs> list) {
        this.operator = str;
        this.target = str2;
        this.pairs = list;
    }
}
