package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MallCategoryTabBubble {

    @SerializedName("bubble_key")
    public final String bubbleKey;

    @SerializedName("text")
    public final String text;

    public final MallCategoryTabBubble copy(String str, String str2) {
        return new MallCategoryTabBubble(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MallCategoryTabBubble)) {
            return false;
        }
        MallCategoryTabBubble mallCategoryTabBubble = (MallCategoryTabBubble) obj;
        return Intrinsics.areEqual(this.bubbleKey, mallCategoryTabBubble.bubbleKey) && Intrinsics.areEqual(this.text, mallCategoryTabBubble.text);
    }

    public int hashCode() {
        String str = this.bubbleKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallCategoryTabBubble(bubbleKey=");
        sb.append(this.bubbleKey);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBubbleKey() {
        return this.bubbleKey;
    }

    public final String getText() {
        return this.text;
    }

    public MallCategoryTabBubble() {
        this(null, null);
    }

    public MallCategoryTabBubble(String str, String str2) {
        this.bubbleKey = str;
        this.text = str2;
    }
}
