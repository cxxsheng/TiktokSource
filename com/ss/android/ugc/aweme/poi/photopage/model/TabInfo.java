package com.ss.android.ugc.aweme.poi.photopage.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PhotoPageTabStruct;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class TabInfo implements Serializable {

    @SerializedName("content_schema")
    public final String contentSchema;
    public boolean hasMob;

    @SerializedName("total_count")
    public final String tabCount;

    @SerializedName("tab_id")
    public final String tabId;

    @SerializedName("tab_name")
    public final String tabName;

    @SerializedName("tab_type")
    public final Integer tabType;

    public final TabInfo copy(String str, String str2, String str3, String str4, Integer num, boolean z) {
        return new TabInfo(str, str2, str3, str4, num, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TabInfo)) {
            return false;
        }
        TabInfo tabInfo = (TabInfo) obj;
        return Intrinsics.areEqual(this.tabName, tabInfo.tabName) && Intrinsics.areEqual(this.tabId, tabInfo.tabId) && Intrinsics.areEqual(this.tabCount, tabInfo.tabCount) && Intrinsics.areEqual(this.contentSchema, tabInfo.contentSchema) && Intrinsics.areEqual(this.tabType, tabInfo.tabType) && this.hasMob == tabInfo.hasMob;
    }

    public int hashCode() {
        String str = this.tabName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tabId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tabCount;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.contentSchema;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.tabType;
        return ((iHashCode4 + (num != null ? num.hashCode() : 0)) * 31) + (this.hasMob ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabInfo(tabName=");
        sb.append(this.tabName);
        sb.append(", tabId=");
        sb.append(this.tabId);
        sb.append(", tabCount=");
        sb.append(this.tabCount);
        sb.append(", contentSchema=");
        sb.append(this.contentSchema);
        sb.append(", tabType=");
        sb.append(this.tabType);
        sb.append(", hasMob=");
        sb.append(this.hasMob);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContentSchema() {
        return this.contentSchema;
    }

    public final boolean getHasMob() {
        return this.hasMob;
    }

    public final String getTabCount() {
        return this.tabCount;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final Integer getTabType() {
        return this.tabType;
    }

    public TabInfo() {
        this("全部", "", "", "", Integer.valueOf(PhotoPageTabStruct.PHOTO.getValue()), false);
    }

    public final void setHasMob(boolean z) {
        this.hasMob = z;
    }

    public TabInfo(String str, String str2, String str3, String str4, Integer num, boolean z) {
        this.tabName = str;
        this.tabId = str2;
        this.tabCount = str3;
        this.contentSchema = str4;
        this.tabType = num;
        this.hasMob = z;
    }
}
