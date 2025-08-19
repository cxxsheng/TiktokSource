package com.ss.android.ugc.aweme.services.binding;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MaterialBindingResponse extends BaseResponse implements Serializable {

    @SerializedName("source_data_list")
    public final List<MaterialBindingData> sourceDataList;

    @SerializedName("target_data_list")
    public final List<MaterialBindingData> targetDataList;

    public final MaterialBindingResponse copy(List<MaterialBindingData> list, List<MaterialBindingData> list2) {
        return new MaterialBindingResponse(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaterialBindingResponse)) {
            return false;
        }
        MaterialBindingResponse materialBindingResponse = (MaterialBindingResponse) obj;
        return Intrinsics.areEqual(this.sourceDataList, materialBindingResponse.sourceDataList) && Intrinsics.areEqual(this.targetDataList, materialBindingResponse.targetDataList);
    }

    public int hashCode() {
        List<MaterialBindingData> list = this.sourceDataList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<MaterialBindingData> list2 = this.targetDataList;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaterialBindingResponse(sourceDataList=");
        sb.append(this.sourceDataList);
        sb.append(", targetDataList=");
        sb.append(this.targetDataList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<MaterialBindingData> getSourceDataList() {
        return this.sourceDataList;
    }

    public final List<MaterialBindingData> getTargetDataList() {
        return this.targetDataList;
    }

    public MaterialBindingResponse() {
        this(null, null);
    }

    public MaterialBindingResponse(List<MaterialBindingData> list, List<MaterialBindingData> list2) {
        this.sourceDataList = list;
        this.targetDataList = list2;
    }
}
