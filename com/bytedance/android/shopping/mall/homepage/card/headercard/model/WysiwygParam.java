package com.bytedance.android.shopping.mall.homepage.card.headercard.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class WysiwygParam {

    @SerializedName("block_wysiwyg_items")
    public final String blockWysiwygItems;

    @SerializedName("extra_info")
    public final Map<String, String> extraInfo;

    @SerializedName("items")
    public final String items;

    public final WysiwygParam copy(String str, Map<String, String> map, String str2) {
        return new WysiwygParam(str, map, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WysiwygParam)) {
            return false;
        }
        WysiwygParam wysiwygParam = (WysiwygParam) obj;
        return Intrinsics.areEqual(this.items, wysiwygParam.items) && Intrinsics.areEqual(this.extraInfo, wysiwygParam.extraInfo) && Intrinsics.areEqual(this.blockWysiwygItems, wysiwygParam.blockWysiwygItems);
    }

    public int hashCode() {
        String str = this.items;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.extraInfo;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.blockWysiwygItems;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WysiwygParam(items=");
        sb.append(this.items);
        sb.append(", extraInfo=");
        sb.append(this.extraInfo);
        sb.append(", blockWysiwygItems=");
        sb.append(this.blockWysiwygItems);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBlockWysiwygItems() {
        return this.blockWysiwygItems;
    }

    public final Map<String, String> getExtraInfo() {
        return this.extraInfo;
    }

    public final String getItems() {
        return this.items;
    }

    public WysiwygParam() {
        this(null, null, null);
    }

    public WysiwygParam(String str, Map<String, String> map, String str2) {
        this.items = str;
        this.extraInfo = map;
        this.blockWysiwygItems = str2;
    }
}
