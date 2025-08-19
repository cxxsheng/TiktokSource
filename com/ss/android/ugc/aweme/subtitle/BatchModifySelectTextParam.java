package com.ss.android.ugc.aweme.subtitle;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class BatchModifySelectTextParam implements Serializable {

    @SerializedName("Length")
    public final int length;

    @SerializedName("Start")
    public final int start;

    @SerializedName("UpdateTextEffectMaterialParam")
    public final UpdateTextEffectMaterialParam updateTextEffectMaterialParam;

    @SerializedName("UpdateTextMaterialParam")
    public final UpdateTextMaterialParam updateTextMaterialParam;

    public final BatchModifySelectTextParam copy(int i, int i2, UpdateTextEffectMaterialParam updateTextEffectMaterialParam, UpdateTextMaterialParam updateTextMaterialParam) {
        return new BatchModifySelectTextParam(i, i2, updateTextEffectMaterialParam, updateTextMaterialParam);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatchModifySelectTextParam)) {
            return false;
        }
        BatchModifySelectTextParam batchModifySelectTextParam = (BatchModifySelectTextParam) obj;
        return this.length == batchModifySelectTextParam.length && this.start == batchModifySelectTextParam.start && Intrinsics.areEqual(this.updateTextEffectMaterialParam, batchModifySelectTextParam.updateTextEffectMaterialParam) && Intrinsics.areEqual(this.updateTextMaterialParam, batchModifySelectTextParam.updateTextMaterialParam);
    }

    public int hashCode() {
        int i = ((this.length * 31) + this.start) * 31;
        UpdateTextEffectMaterialParam updateTextEffectMaterialParam = this.updateTextEffectMaterialParam;
        int iHashCode = (i + (updateTextEffectMaterialParam == null ? 0 : updateTextEffectMaterialParam.hashCode())) * 31;
        UpdateTextMaterialParam updateTextMaterialParam = this.updateTextMaterialParam;
        return iHashCode + (updateTextMaterialParam != null ? updateTextMaterialParam.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BatchModifySelectTextParam(length=");
        sb.append(this.length);
        sb.append(", start=");
        sb.append(this.start);
        sb.append(", updateTextEffectMaterialParam=");
        sb.append(this.updateTextEffectMaterialParam);
        sb.append(", updateTextMaterialParam=");
        sb.append(this.updateTextMaterialParam);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getLength() {
        return this.length;
    }

    public final int getStart() {
        return this.start;
    }

    public final UpdateTextEffectMaterialParam getUpdateTextEffectMaterialParam() {
        return this.updateTextEffectMaterialParam;
    }

    public final UpdateTextMaterialParam getUpdateTextMaterialParam() {
        return this.updateTextMaterialParam;
    }

    public BatchModifySelectTextParam(int i, int i2, UpdateTextEffectMaterialParam updateTextEffectMaterialParam, UpdateTextMaterialParam updateTextMaterialParam) {
        this.length = i;
        this.start = i2;
        this.updateTextEffectMaterialParam = updateTextEffectMaterialParam;
        this.updateTextMaterialParam = updateTextMaterialParam;
    }
}
