package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class DetailDescriptionCfgStruct implements Serializable {

    @SerializedName("main_content")
    public final List<DetailDescriptionStruct> mainContent;

    @SerializedName("main_title")
    public final String mainTitle;

    public final DetailDescriptionCfgStruct copy(List<DetailDescriptionStruct> list, String str) {
        return new DetailDescriptionCfgStruct(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DetailDescriptionCfgStruct)) {
            return false;
        }
        DetailDescriptionCfgStruct detailDescriptionCfgStruct = (DetailDescriptionCfgStruct) obj;
        return Intrinsics.areEqual(this.mainContent, detailDescriptionCfgStruct.mainContent) && Intrinsics.areEqual(this.mainTitle, detailDescriptionCfgStruct.mainTitle);
    }

    public int hashCode() {
        List<DetailDescriptionStruct> list = this.mainContent;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.mainTitle;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailDescriptionCfgStruct(mainContent=");
        sb.append(this.mainContent);
        sb.append(", mainTitle=");
        sb.append(this.mainTitle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<DetailDescriptionStruct> getMainContent() {
        return this.mainContent;
    }

    public final String getMainTitle() {
        return this.mainTitle;
    }

    public DetailDescriptionCfgStruct() {
        this(null, null);
    }

    public DetailDescriptionCfgStruct(List<DetailDescriptionStruct> list, String str) {
        this.mainContent = list;
        this.mainTitle = str;
    }
}
