package com.bytedance.android.shopping.anchorv3.guessulike.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class FeedbackItem implements Serializable {
    public final String abbr;
    public final String icon;
    public ItemStyle itemStyle;
    public final String text;
    public final int type;

    public final FeedbackItem copy(String str, String str2, int i, String str3) {
        return new FeedbackItem(str, str2, i, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedbackItem)) {
            return false;
        }
        FeedbackItem feedbackItem = (FeedbackItem) obj;
        return Intrinsics.areEqual(this.text, feedbackItem.text) && Intrinsics.areEqual(this.icon, feedbackItem.icon) && this.type == feedbackItem.type && Intrinsics.areEqual(this.abbr, feedbackItem.abbr);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.icon;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.type) * 31;
        String str3 = this.abbr;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedbackItem(text=");
        sb.append(this.text);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", abbr=");
        sb.append(this.abbr);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAbbr() {
        return this.abbr;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final ItemStyle getItemStyle() {
        return this.itemStyle;
    }

    public final String getText() {
        return this.text;
    }

    public final int getType() {
        return this.type;
    }

    public FeedbackItem() {
        this(null, null, 0, null);
    }

    public final void setItemStyle(ItemStyle itemStyle) {
        this.itemStyle = itemStyle;
    }

    public FeedbackItem(String str, String str2, int i, String str3) {
        this.text = str;
        this.icon = str2;
        this.type = i;
        this.abbr = str3;
    }
}
