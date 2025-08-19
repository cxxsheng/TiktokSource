package com.ss.android.ugc.aweme.ad.feed.lynx;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedbackItem implements Serializable {

    @SerializedName("id")
    public final String id;

    @SerializedName("is_positive")
    public final int isPositive;

    @SerializedName("is_selected")
    public final boolean isSelected;

    @SerializedName("name")
    public final String name;

    public final FeedbackItem copy(String str, int i, boolean z, String str2) {
        return new FeedbackItem(str, i, z, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedbackItem)) {
            return false;
        }
        FeedbackItem feedbackItem = (FeedbackItem) obj;
        return Intrinsics.areEqual(this.id, feedbackItem.id) && this.isPositive == feedbackItem.isPositive && this.isSelected == feedbackItem.isSelected && Intrinsics.areEqual(this.name, feedbackItem.name);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.isPositive) * 31) + (this.isSelected ? 1231 : 1237)) * 31;
        String str2 = this.name;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedbackItem(id=");
        sb.append(this.id);
        sb.append(", isPositive=");
        sb.append(this.isPositive);
        sb.append(", isSelected=");
        sb.append(this.isSelected);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int isPositive() {
        return this.isPositive;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public FeedbackItem() {
        this("", 0, false, "");
    }

    public FeedbackItem(String str, int i, boolean z, String str2) {
        this.id = str;
        this.isPositive = i;
        this.isSelected = z;
        this.name = str2;
    }
}
