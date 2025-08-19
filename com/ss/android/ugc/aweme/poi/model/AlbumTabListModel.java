package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AlbumTabListModel implements Serializable {

    @SerializedName("content_schema")
    public final String contentSchema;

    @SerializedName("item_id_list")
    public final String itemIdList;

    @SerializedName("tab_name")
    public String tabName;

    @SerializedName("tab_page_symbol")
    public final String tabPageSymbol;

    @SerializedName("tab_style_mode")
    public final Integer tabStyleMode;

    @SerializedName("tab_type")
    public final Integer tabType;

    public final AlbumTabListModel copy(String str, Integer num, String str2, Integer num2, String str3, String str4) {
        return new AlbumTabListModel(str, num, str2, num2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlbumTabListModel)) {
            return false;
        }
        AlbumTabListModel albumTabListModel = (AlbumTabListModel) obj;
        return Intrinsics.areEqual(this.tabName, albumTabListModel.tabName) && Intrinsics.areEqual(this.tabType, albumTabListModel.tabType) && Intrinsics.areEqual(this.itemIdList, albumTabListModel.itemIdList) && Intrinsics.areEqual(this.tabStyleMode, albumTabListModel.tabStyleMode) && Intrinsics.areEqual(this.tabPageSymbol, albumTabListModel.tabPageSymbol) && Intrinsics.areEqual(this.contentSchema, albumTabListModel.contentSchema);
    }

    public int hashCode() {
        String str = this.tabName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.tabType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.itemIdList;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.tabStyleMode;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.tabPageSymbol;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.contentSchema;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlbumTabListModel(tabName=");
        sb.append(this.tabName);
        sb.append(", tabType=");
        sb.append(this.tabType);
        sb.append(", itemIdList=");
        sb.append(this.itemIdList);
        sb.append(", tabStyleMode=");
        sb.append(this.tabStyleMode);
        sb.append(", tabPageSymbol=");
        sb.append(this.tabPageSymbol);
        sb.append(", contentSchema=");
        sb.append(this.contentSchema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContentSchema() {
        return this.contentSchema;
    }

    public final String getItemIdList() {
        return this.itemIdList;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final String getTabPageSymbol() {
        return this.tabPageSymbol;
    }

    public final Integer getTabStyleMode() {
        return this.tabStyleMode;
    }

    public final Integer getTabType() {
        return this.tabType;
    }

    public AlbumTabListModel() {
        this("相册", 0, null, null, UGCMonitor.TYPE_PHOTO, "");
    }

    public final void setTabName(String str) {
        this.tabName = str;
    }

    public AlbumTabListModel(String str, Integer num, String str2, Integer num2, String str3, String str4) {
        this.tabName = str;
        this.tabType = num;
        this.itemIdList = str2;
        this.tabStyleMode = num2;
        this.tabPageSymbol = str3;
        this.contentSchema = str4;
    }
}
