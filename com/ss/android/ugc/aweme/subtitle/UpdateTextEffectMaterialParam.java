package com.ss.android.ugc.aweme.subtitle;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UpdateTextEffectMaterialParam implements Serializable {

    @SerializedName("key")
    public final String key;

    @SerializedName("materialInfo")
    public final MaterialInfo materialInfo;

    @SerializedName("name")
    public final String name;

    public final UpdateTextEffectMaterialParam copy(String str, MaterialInfo materialInfo, String str2) {
        return new UpdateTextEffectMaterialParam(str, materialInfo, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateTextEffectMaterialParam)) {
            return false;
        }
        UpdateTextEffectMaterialParam updateTextEffectMaterialParam = (UpdateTextEffectMaterialParam) obj;
        return Intrinsics.areEqual(this.key, updateTextEffectMaterialParam.key) && Intrinsics.areEqual(this.materialInfo, updateTextEffectMaterialParam.materialInfo) && Intrinsics.areEqual(this.name, updateTextEffectMaterialParam.name);
    }

    public int hashCode() {
        String str = this.key;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        MaterialInfo materialInfo = this.materialInfo;
        int iHashCode2 = (iHashCode + (materialInfo == null ? 0 : materialInfo.hashCode())) * 31;
        String str2 = this.name;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateTextEffectMaterialParam(key=");
        sb.append(this.key);
        sb.append(", materialInfo=");
        sb.append(this.materialInfo);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getKey() {
        return this.key;
    }

    public final MaterialInfo getMaterialInfo() {
        return this.materialInfo;
    }

    public final String getName() {
        return this.name;
    }

    public UpdateTextEffectMaterialParam(String str, MaterialInfo materialInfo, String str2) {
        this.key = str;
        this.materialInfo = materialInfo;
        this.name = str2;
    }
}
