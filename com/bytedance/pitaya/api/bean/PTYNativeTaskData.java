package com.bytedance.pitaya.api.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class PTYNativeTaskData implements ReflectionCall {
    public final Object data;
    public final JSONObject extra;

    public final PTYNativeTaskData copy(Object obj, JSONObject jSONObject) {
        return new PTYNativeTaskData(obj, jSONObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PTYNativeTaskData)) {
            return false;
        }
        PTYNativeTaskData pTYNativeTaskData = (PTYNativeTaskData) obj;
        return Intrinsics.areEqual(this.data, pTYNativeTaskData.data) && Intrinsics.areEqual(this.extra, pTYNativeTaskData.extra);
    }

    public int hashCode() {
        Object obj = this.data;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        JSONObject jSONObject = this.extra;
        return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PTYNativeTaskData(data=");
        sb.append(this.data);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Object getData() {
        return this.data;
    }

    public final JSONObject getExtra() {
        return this.extra;
    }

    public PTYNativeTaskData() {
        this(null, null);
    }

    public PTYNativeTaskData(Object obj, JSONObject jSONObject) {
        this.data = obj;
        this.extra = jSONObject;
    }
}
