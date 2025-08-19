package com.bytedance.locallife.aweme.groupon.container.impl.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TabIconInfo {

    @SerializedName("height")
    public final Integer height;

    @SerializedName("image")
    public final UrlStruct image;

    @SerializedName("width")
    public final Integer width;

    public final TabIconInfo copy(UrlStruct urlStruct, Integer num, Integer num2) {
        return new TabIconInfo(urlStruct, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TabIconInfo)) {
            return false;
        }
        TabIconInfo tabIconInfo = (TabIconInfo) obj;
        return Intrinsics.areEqual(this.image, tabIconInfo.image) && Intrinsics.areEqual(this.width, tabIconInfo.width) && Intrinsics.areEqual(this.height, tabIconInfo.height);
    }

    public int hashCode() {
        UrlStruct urlStruct = this.image;
        int iHashCode = (urlStruct == null ? 0 : urlStruct.hashCode()) * 31;
        Integer num = this.width;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.height;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabIconInfo(image=");
        sb.append(this.image);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final UrlStruct getImage() {
        return this.image;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public TabIconInfo() {
        this(null, null, null);
    }

    public final boolean isValid() {
        List<String> urlListImpl;
        Integer num;
        UrlStruct urlStruct = this.image;
        if (urlStruct == null || (urlListImpl = urlStruct.getUrlListImpl()) == null || !(!urlListImpl.isEmpty()) || (num = this.width) == null || this.height == null || num.intValue() <= 0 || this.height.intValue() <= 0) {
            return false;
        }
        return true;
    }

    public TabIconInfo(UrlStruct urlStruct, Integer num, Integer num2) {
        this.image = urlStruct;
        this.width = num;
        this.height = num2;
    }
}
