package com.bytedance.android.shopping.anchorv4.dto.business;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuSpecInfo implements Serializable {

    @SerializedName("select_spec_id")
    public final String selectSpecId;

    @SerializedName("spec_default_name")
    public final String specDefault;

    @SerializedName("spec_ids")
    public final List<String> specIds;

    @SerializedName("spec_names")
    public final List<String> specNames;

    public final SkuSpecInfo copy(String str, List<String> list, List<String> list2, String str2) {
        return new SkuSpecInfo(str, list, list2, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuSpecInfo)) {
            return false;
        }
        SkuSpecInfo skuSpecInfo = (SkuSpecInfo) obj;
        return Intrinsics.areEqual(this.specDefault, skuSpecInfo.specDefault) && Intrinsics.areEqual(this.specIds, skuSpecInfo.specIds) && Intrinsics.areEqual(this.specNames, skuSpecInfo.specNames) && Intrinsics.areEqual(this.selectSpecId, skuSpecInfo.selectSpecId);
    }

    public int hashCode() {
        String str = this.specDefault;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.specIds;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.specNames;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.selectSpecId;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuSpecInfo(specDefault=");
        sb.append(this.specDefault);
        sb.append(", specIds=");
        sb.append(this.specIds);
        sb.append(", specNames=");
        sb.append(this.specNames);
        sb.append(", selectSpecId=");
        sb.append(this.selectSpecId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSelectSpecId() {
        return this.selectSpecId;
    }

    public final String getSpecDefault() {
        return this.specDefault;
    }

    public final List<String> getSpecIds() {
        return this.specIds;
    }

    public final List<String> getSpecNames() {
        return this.specNames;
    }

    public SkuSpecInfo() {
        this(null, null, null, null);
    }

    public SkuSpecInfo(String str, List<String> list, List<String> list2, String str2) {
        this.specDefault = str;
        this.specIds = list;
        this.specNames = list2;
        this.selectSpecId = str2;
    }
}
