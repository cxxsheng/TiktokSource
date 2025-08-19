package com.ss.ugc.aweme;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class Icon implements Serializable {

    @SerializedName("height")
    public final String height;

    @SerializedName("not_show")
    public final int notShow;

    @SerializedName("type")
    public final int type;

    @SerializedName("uri")
    public final String uri;

    @SerializedName("width")
    public final String width;

    public final Icon copy(String str, String str2, String str3, int i, int i2) {
        return new Icon(str, str2, str3, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Icon)) {
            return false;
        }
        Icon icon = (Icon) obj;
        return Intrinsics.areEqual(this.uri, icon.uri) && Intrinsics.areEqual(this.height, icon.height) && Intrinsics.areEqual(this.width, icon.width) && this.type == icon.type && this.notShow == icon.notShow;
    }

    public int hashCode() {
        String str = this.uri;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.height;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.width;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.type) * 31) + this.notShow;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Icon(uri=");
        sb.append(this.uri);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", notShow=");
        sb.append(this.notShow);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getHeight() {
        return this.height;
    }

    public final int getNotShow() {
        return this.notShow;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUri() {
        return this.uri;
    }

    public final String getWidth() {
        return this.width;
    }

    public final boolean isShoppingCarIcon() {
        if (this.type == 1) {
            return true;
        }
        return false;
    }

    public Icon() {
        this(null, null, null, 0, 0);
    }

    public final boolean isArrowIcon() {
        if (this.type == 2) {
            return true;
        }
        return false;
    }

    public final boolean isMarketingIcon() {
        if (this.type == 3) {
            return true;
        }
        return false;
    }

    public final boolean isStartIcon() {
        if (this.type == 4) {
            return true;
        }
        return false;
    }

    public Icon(String str, String str2, String str3, int i, int i2) {
        this.uri = str;
        this.height = str2;
        this.width = str3;
        this.type = i;
        this.notShow = i2;
    }
}
