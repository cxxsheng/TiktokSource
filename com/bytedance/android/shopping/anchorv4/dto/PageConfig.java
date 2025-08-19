package com.bytedance.android.shopping.anchorv4.dto;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PageConfig implements Serializable {

    @SerializedName("collapse_detail")
    public final boolean collapseDetail;

    @SerializedName("forbid_fold_slice_ids")
    public final List<String> collapseIgnoreList;

    public final PageConfig copy(boolean z, List<String> list) {
        return new PageConfig(z, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PageConfig)) {
            return false;
        }
        PageConfig pageConfig = (PageConfig) obj;
        return this.collapseDetail == pageConfig.collapseDetail && Intrinsics.areEqual(this.collapseIgnoreList, pageConfig.collapseIgnoreList);
    }

    public int hashCode() {
        int i = (this.collapseDetail ? 1231 : 1237) * 31;
        List<String> list = this.collapseIgnoreList;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageConfig(collapseDetail=");
        sb.append(this.collapseDetail);
        sb.append(", collapseIgnoreList=");
        sb.append(this.collapseIgnoreList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCollapseDetail() {
        return this.collapseDetail;
    }

    public final List<String> getCollapseIgnoreList() {
        return this.collapseIgnoreList;
    }

    public PageConfig() {
        this(true, null);
    }

    public PageConfig(boolean z, List<String> list) {
        this.collapseDetail = z;
        this.collapseIgnoreList = list;
    }
}
