package com.ss.android.ad.lynx.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ComponentInfo {

    @SerializedName("component_id")
    public final Integer LIZ;

    @SerializedName("template_data")
    public final String LIZIZ;

    @SerializedName("template_file_type")
    public final Integer LIZJ;

    @SerializedName("template_uri")
    public final String LIZLLL;

    @SerializedName("template_url")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComponentInfo)) {
            return false;
        }
        ComponentInfo componentInfo = (ComponentInfo) obj;
        return Intrinsics.areEqual(this.LIZ, componentInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, componentInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, componentInfo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, componentInfo.LIZLLL) && Intrinsics.areEqual(this.LJ, componentInfo.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComponentInfo(componentId=");
        sb.append(this.LIZ);
        sb.append(", templateData=");
        sb.append(this.LIZIZ);
        sb.append(", templateFileType=");
        sb.append(this.LIZJ);
        sb.append(", templateUri=");
        sb.append(this.LIZLLL);
        sb.append(", templateUrl=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String getTemplateData() {
        return this.LIZIZ;
    }

    public final String getTemplateUrl() {
        return this.LJ;
    }

    public ComponentInfo() {
        this(null, null, null, null, null);
    }

    public ComponentInfo(Integer num, String str, Integer num2, String str2, String str3) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = num2;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
