package com.ss.android.ugc.aweme.subtitle;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MaterialInfoXXX implements Serializable {

    @SerializedName("effectId")
    public final String effectId;

    @SerializedName("resourceId")
    public final String resourceId;

    @SerializedName("sourcePlatform")
    public final int sourcePlatform;

    @SerializedName("tag")
    public final String tag;

    public final MaterialInfoXXX copy(String str, String str2, int i, String str3) {
        return new MaterialInfoXXX(str, str2, i, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaterialInfoXXX)) {
            return false;
        }
        MaterialInfoXXX materialInfoXXX = (MaterialInfoXXX) obj;
        return Intrinsics.areEqual(this.effectId, materialInfoXXX.effectId) && Intrinsics.areEqual(this.resourceId, materialInfoXXX.resourceId) && this.sourcePlatform == materialInfoXXX.sourcePlatform && Intrinsics.areEqual(this.tag, materialInfoXXX.tag);
    }

    public int hashCode() {
        String str = this.effectId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.resourceId;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.sourcePlatform) * 31;
        String str3 = this.tag;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaterialInfoXXX(effectId=");
        sb.append(this.effectId);
        sb.append(", resourceId=");
        sb.append(this.resourceId);
        sb.append(", sourcePlatform=");
        sb.append(this.sourcePlatform);
        sb.append(", tag=");
        sb.append(this.tag);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final int getSourcePlatform() {
        return this.sourcePlatform;
    }

    public final String getTag() {
        return this.tag;
    }

    public MaterialInfoXXX(String str, String str2, int i, String str3) {
        this.effectId = str;
        this.resourceId = str2;
        this.sourcePlatform = i;
        this.tag = str3;
    }
}
