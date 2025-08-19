package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class DetailDescriptionStruct implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final List<String> content;

    @SerializedName("default_show")
    public final Boolean defaultShow;

    @SerializedName("links")
    public final List<LinkStruct> links;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("type")
    public final int type;

    public final DetailDescriptionStruct copy(List<String> list, int i, String str, List<LinkStruct> list2, Boolean bool) {
        return new DetailDescriptionStruct(list, i, str, list2, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DetailDescriptionStruct)) {
            return false;
        }
        DetailDescriptionStruct detailDescriptionStruct = (DetailDescriptionStruct) obj;
        return Intrinsics.areEqual(this.content, detailDescriptionStruct.content) && this.type == detailDescriptionStruct.type && Intrinsics.areEqual(this.title, detailDescriptionStruct.title) && Intrinsics.areEqual(this.links, detailDescriptionStruct.links) && Intrinsics.areEqual(this.defaultShow, detailDescriptionStruct.defaultShow);
    }

    public int hashCode() {
        List<String> list = this.content;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.type) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<LinkStruct> list2 = this.links;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.defaultShow;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailDescriptionStruct(content=");
        sb.append(this.content);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", links=");
        sb.append(this.links);
        sb.append(", defaultShow=");
        sb.append(this.defaultShow);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getContent() {
        return this.content;
    }

    public final Boolean getDefaultShow() {
        return this.defaultShow;
    }

    public final List<LinkStruct> getLinks() {
        return this.links;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public DetailDescriptionStruct() {
        this(null, 0, null, null, null);
    }

    public DetailDescriptionStruct(List<String> list, int i, String str, List<LinkStruct> list2, Boolean bool) {
        this.content = list;
        this.type = i;
        this.title = str;
        this.links = list2;
        this.defaultShow = bool;
    }
}
