package com.ss.android.ugc.aweme.services.binding;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MaterialBindingRequestParam {

    @SerializedName("id")
    public final String id;

    @SerializedName("need_source_data")
    public final Boolean needSourceData;

    @SerializedName("source_type")
    public final Integer sourceType;

    @SerializedName("target_type_list")
    public final List<Integer> targetTypeList;

    public final MaterialBindingRequestParam copy(String str, Integer num, List<Integer> list, Boolean bool) {
        return new MaterialBindingRequestParam(str, num, list, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaterialBindingRequestParam)) {
            return false;
        }
        MaterialBindingRequestParam materialBindingRequestParam = (MaterialBindingRequestParam) obj;
        return Intrinsics.areEqual(this.id, materialBindingRequestParam.id) && Intrinsics.areEqual(this.sourceType, materialBindingRequestParam.sourceType) && Intrinsics.areEqual(this.targetTypeList, materialBindingRequestParam.targetTypeList) && Intrinsics.areEqual(this.needSourceData, materialBindingRequestParam.needSourceData);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.sourceType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<Integer> list = this.targetTypeList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.needSourceData;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaterialBindingRequestParam(id=");
        sb.append(this.id);
        sb.append(", sourceType=");
        sb.append(this.sourceType);
        sb.append(", targetTypeList=");
        sb.append(this.targetTypeList);
        sb.append(", needSourceData=");
        sb.append(this.needSourceData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final Boolean getNeedSourceData() {
        return this.needSourceData;
    }

    public final Integer getSourceType() {
        return this.sourceType;
    }

    public final List<Integer> getTargetTypeList() {
        return this.targetTypeList;
    }

    public MaterialBindingRequestParam() {
        this(null, null, null, null);
    }

    public MaterialBindingRequestParam(String str, Integer num, List<Integer> list, Boolean bool) {
        this.id = str;
        this.sourceType = num;
        this.targetTypeList = list;
        this.needSourceData = bool;
    }
}
