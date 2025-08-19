package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes51.dex */
public final class BannerInfo {

    @SerializedName("bg_color")
    public String bgColor;

    @SerializedName("schema")
    public String scheme;

    @SerializedName("url")
    public String url;

    public final Object[] LIZ() {
        return new Object[]{this.url, this.bgColor, this.scheme};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BannerInfo) {
            return CheckNpe.checkEqual(((BannerInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BannerInfo:%s,%s,%s", LIZ());
    }

    public BannerInfo() {
        this(null, null, null);
    }

    public BannerInfo(String str, String str2, String str3) {
        this.url = str;
        this.bgColor = str2;
        this.scheme = str3;
    }
}
