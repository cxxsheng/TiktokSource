package com.ss.android.ugc.aweme.shortvideo.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OpenPlatformStruct implements Serializable {

    @SerializedName("icon")
    public final String icon;

    @SerializedName("link")
    public final String link;

    @SerializedName("name")
    public final String name;

    public final OpenPlatformStruct copy(String str, String str2, String str3) {
        return new OpenPlatformStruct(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpenPlatformStruct)) {
            return false;
        }
        OpenPlatformStruct openPlatformStruct = (OpenPlatformStruct) obj;
        return Intrinsics.areEqual(this.name, openPlatformStruct.name) && Intrinsics.areEqual(this.icon, openPlatformStruct.icon) && Intrinsics.areEqual(this.link, openPlatformStruct.link);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.icon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.link;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenPlatformStruct(name=");
        sb.append(this.name);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", link=");
        sb.append(this.link);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getName() {
        return this.name;
    }

    public OpenPlatformStruct() {
        this("", "", null);
    }

    public OpenPlatformStruct(String str, String str2, String str3) {
        this.name = str;
        this.icon = str2;
        this.link = str3;
    }
}
