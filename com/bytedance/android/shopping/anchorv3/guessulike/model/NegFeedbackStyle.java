package com.bytedance.android.shopping.anchorv3.guessulike.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class NegFeedbackStyle implements Serializable {

    @SerializedName("first_page_limit")
    public final Integer firstPageLimit;
    public final List<FeedbackItem> items;

    public final NegFeedbackStyle copy(List<FeedbackItem> list, Integer num) {
        return new NegFeedbackStyle(list, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NegFeedbackStyle)) {
            return false;
        }
        NegFeedbackStyle negFeedbackStyle = (NegFeedbackStyle) obj;
        return Intrinsics.areEqual(this.items, negFeedbackStyle.items) && Intrinsics.areEqual(this.firstPageLimit, negFeedbackStyle.firstPageLimit);
    }

    public int hashCode() {
        List<FeedbackItem> list = this.items;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.firstPageLimit;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NegFeedbackStyle(items=");
        sb.append(this.items);
        sb.append(", firstPageLimit=");
        sb.append(this.firstPageLimit);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getFirstPageLimit() {
        return this.firstPageLimit;
    }

    public final List<FeedbackItem> getItems() {
        return this.items;
    }

    public NegFeedbackStyle() {
        this(null, null);
    }

    public NegFeedbackStyle(List<FeedbackItem> list, Integer num) {
        this.items = list;
        this.firstPageLimit = num;
    }
}
