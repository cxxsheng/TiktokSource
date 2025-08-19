package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DynamicApiParamDTO {

    @SerializedName("dynamic_params")
    public final Map<String, Object> dynamicParams;

    public final DynamicApiParamDTO copy(Map<String, ? extends Object> map) {
        return new DynamicApiParamDTO(map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DynamicApiParamDTO) && Intrinsics.areEqual(this.dynamicParams, ((DynamicApiParamDTO) obj).dynamicParams);
    }

    public int hashCode() {
        Map<String, Object> map = this.dynamicParams;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicApiParamDTO(dynamicParams=");
        sb.append(this.dynamicParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> getDynamicParams() {
        return this.dynamicParams;
    }

    public DynamicApiParamDTO() {
        this(null);
    }

    public DynamicApiParamDTO(Map<String, ? extends Object> map) {
        this.dynamicParams = map;
    }
}
