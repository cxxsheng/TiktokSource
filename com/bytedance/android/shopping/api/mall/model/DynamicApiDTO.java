package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DynamicApiDTO {

    @SerializedName("bff_data")
    public final DynamicApiParamDTO bffDynamicStruct;

    public final DynamicApiDTO copy(DynamicApiParamDTO dynamicApiParamDTO) {
        return new DynamicApiDTO(dynamicApiParamDTO);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DynamicApiDTO) && Intrinsics.areEqual(this.bffDynamicStruct, ((DynamicApiDTO) obj).bffDynamicStruct);
    }

    public int hashCode() {
        DynamicApiParamDTO dynamicApiParamDTO = this.bffDynamicStruct;
        if (dynamicApiParamDTO == null) {
            return 0;
        }
        return dynamicApiParamDTO.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicApiDTO(bffDynamicStruct=");
        sb.append(this.bffDynamicStruct);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final DynamicApiParamDTO getBffDynamicStruct() {
        return this.bffDynamicStruct;
    }

    public DynamicApiDTO() {
        this(null);
    }

    public DynamicApiDTO(DynamicApiParamDTO dynamicApiParamDTO) {
        this.bffDynamicStruct = dynamicApiParamDTO;
    }
}
