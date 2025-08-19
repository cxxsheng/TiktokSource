package com.bytedance.android.shopping.anchorv4.voavhs.headv2;

import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ScrollContainerFooter implements Serializable {

    @SerializedName("scroll_action")
    public final IAction scrollAction;

    @SerializedName("slice")
    public final HeaderSliceModel slice;

    @SerializedName("url")
    public final String url;

    public final ScrollContainerFooter copy(String str, HeaderSliceModel headerSliceModel, IAction iAction) {
        return new ScrollContainerFooter(str, headerSliceModel, iAction);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollContainerFooter)) {
            return false;
        }
        ScrollContainerFooter scrollContainerFooter = (ScrollContainerFooter) obj;
        return Intrinsics.areEqual(this.url, scrollContainerFooter.url) && Intrinsics.areEqual(this.slice, scrollContainerFooter.slice) && Intrinsics.areEqual(this.scrollAction, scrollContainerFooter.scrollAction);
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        HeaderSliceModel headerSliceModel = this.slice;
        int iHashCode2 = (iHashCode + (headerSliceModel == null ? 0 : headerSliceModel.hashCode())) * 31;
        IAction iAction = this.scrollAction;
        return iHashCode2 + (iAction != null ? iAction.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScrollContainerFooter(url=");
        sb.append(this.url);
        sb.append(", slice=");
        sb.append(this.slice);
        sb.append(", scrollAction=");
        sb.append(this.scrollAction);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final IAction getScrollAction() {
        return this.scrollAction;
    }

    public final HeaderSliceModel getSlice() {
        return this.slice;
    }

    public final String getUrl() {
        return this.url;
    }

    public ScrollContainerFooter() {
        this(null, null, null);
    }

    public ScrollContainerFooter(String str, HeaderSliceModel headerSliceModel, IAction iAction) {
        this.url = str;
        this.slice = headerSliceModel;
        this.scrollAction = iAction;
    }
}
