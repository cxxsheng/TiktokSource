package com.bytedance.helios.api.consumer;

import X.C2043707sm;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class ReportParam {
    public static final C2043707sm Companion = new Object() { // from class: X.07sm
    };
    public String key;
    public String type;
    public Object value;

    private Object[] getObjects() {
        return new Object[]{this.key, this.value, this.type};
    }

    public final ReportParam copy(String str, Object obj, String str2) {
        return new ReportParam(str, obj, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ReportParam) {
            return CheckNpe.checkEqual(((ReportParam) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ReportParam:%s,%s,%s", getObjects());
    }

    public final String getKey() {
        return this.key;
    }

    public final String getType() {
        return this.type;
    }

    public final Object getValue() {
        return this.value;
    }

    public final void setKey(String str) {
        this.key = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setValue(Object obj) {
        this.value = obj;
    }

    public ReportParam(String str, Object obj, String str2) {
        this.key = str;
        this.value = obj;
        this.type = str2;
    }
}
