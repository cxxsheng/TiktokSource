package com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPModuleItemStruct {

    @SerializedName("item_id")
    public String itemId;

    @SerializedName("item_title")
    public String itemTitle;

    public final LPPModuleItemStruct copy(String str, String str2) {
        return new LPPModuleItemStruct(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LPPModuleItemStruct)) {
            return false;
        }
        LPPModuleItemStruct lPPModuleItemStruct = (LPPModuleItemStruct) obj;
        return Intrinsics.areEqual(this.itemId, lPPModuleItemStruct.itemId) && Intrinsics.areEqual(this.itemTitle, lPPModuleItemStruct.itemTitle);
    }

    public int hashCode() {
        String str = this.itemId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.itemTitle;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LPPModuleItemStruct(itemId=");
        sb.append(this.itemId);
        sb.append(", itemTitle=");
        sb.append(this.itemTitle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getItemTitle() {
        return this.itemTitle;
    }

    public LPPModuleItemStruct() {
        this(null, null);
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setItemTitle(String str) {
        this.itemTitle = str;
    }

    public LPPModuleItemStruct(String str, String str2) {
        this.itemId = str;
        this.itemTitle = str2;
    }
}
