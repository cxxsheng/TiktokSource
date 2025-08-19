package com.bytedance.ies.ugc.aweme.cube.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class CubeEvent {
    public final String name;
    public final JSONObject params;
    public final int priority;

    private Object[] getObjects() {
        return new Object[]{this.name, this.params, Integer.valueOf(this.priority)};
    }

    public final CubeEvent copy(String name, JSONObject jSONObject, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new CubeEvent(name, jSONObject, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CubeEvent) {
            return CheckNpe.checkEqual(((CubeEvent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CubeEvent:%s,%s,%s", getObjects());
    }

    public final String getName() {
        return this.name;
    }

    public final JSONObject getParams() {
        return this.params;
    }

    public final int getPriority() {
        return this.priority;
    }

    public CubeEvent(String name, JSONObject jSONObject, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.params = jSONObject;
        this.priority = i;
    }
}
