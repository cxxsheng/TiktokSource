package com.bytedance.locallife.poi.view.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MallFilterModel implements Serializable {

    @SerializedName("is_full_page")
    public final Boolean isFullPage;

    @SerializedName("filter_options")
    public final List<MallFilterStruct> optionList;

    public final MallFilterModel copy(List<MallFilterStruct> list, Boolean bool) {
        return new MallFilterModel(list, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MallFilterModel)) {
            return false;
        }
        MallFilterModel mallFilterModel = (MallFilterModel) obj;
        return Intrinsics.areEqual(this.optionList, mallFilterModel.optionList) && Intrinsics.areEqual(this.isFullPage, mallFilterModel.isFullPage);
    }

    public int hashCode() {
        List<MallFilterStruct> list = this.optionList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.isFullPage;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallFilterModel(optionList=");
        sb.append(this.optionList);
        sb.append(", isFullPage=");
        sb.append(this.isFullPage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<MallFilterStruct> getOptionList() {
        return this.optionList;
    }

    public final Boolean isFullPage() {
        return this.isFullPage;
    }

    public MallFilterModel() {
        this(null, null);
    }

    public MallFilterModel(List<MallFilterStruct> list, Boolean bool) {
        this.optionList = list;
        this.isFullPage = bool;
    }
}
