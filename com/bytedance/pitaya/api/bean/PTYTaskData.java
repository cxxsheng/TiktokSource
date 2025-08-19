package com.bytedance.pitaya.api.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class PTYTaskData implements ReflectionCall {
    public DataFetcher dataFetcher;
    public final JSONObject params;

    public final PTYTaskData copy(JSONObject jSONObject) {
        return new PTYTaskData(jSONObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PTYTaskData) && Intrinsics.areEqual(this.params, ((PTYTaskData) obj).params);
    }

    public int hashCode() {
        JSONObject jSONObject = this.params;
        if (jSONObject == null) {
            return 0;
        }
        return jSONObject.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PTYTaskData(params=");
        sb.append(this.params);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final DataFetcher getDataFetcher() {
        return this.dataFetcher;
    }

    public final JSONObject getParams() {
        return this.params;
    }

    public final void setDataFetcher(DataFetcher dataFetcher) {
        this.dataFetcher = dataFetcher;
    }

    public PTYTaskData(JSONObject jSONObject) {
        this.params = jSONObject;
    }
}
