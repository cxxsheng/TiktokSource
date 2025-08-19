package com.bytedance.ies.bullet.service.base;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class PrefetchV2Data {
    public final JSONObject body;
    public final String globalPropsName;

    public final PrefetchV2Data copy(String str, JSONObject jSONObject) {
        return new PrefetchV2Data(str, jSONObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrefetchV2Data)) {
            return false;
        }
        PrefetchV2Data prefetchV2Data = (PrefetchV2Data) obj;
        return Intrinsics.areEqual(this.globalPropsName, prefetchV2Data.globalPropsName) && Intrinsics.areEqual(this.body, prefetchV2Data.body);
    }

    public int hashCode() {
        String str = this.globalPropsName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        JSONObject jSONObject = this.body;
        return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrefetchV2Data(globalPropsName=");
        sb.append(this.globalPropsName);
        sb.append(", body=");
        sb.append(this.body);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JSONObject getBody() {
        return this.body;
    }

    public final String getGlobalPropsName() {
        return this.globalPropsName;
    }

    public PrefetchV2Data(String str, JSONObject jSONObject) {
        this.globalPropsName = str;
        this.body = jSONObject;
    }
}
