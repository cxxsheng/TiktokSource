package com.ss.android.ugc.aweme.fund.base.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ResourceResult implements Serializable {

    @SerializedName("BuriedPointInfo")
    public BuriedPointInfo buriedPointInfo;

    @SerializedName("MaterialResult")
    public MaterialResult materialResult;

    @SerializedName("TransInfos")
    public TransInfos transInfos;

    public final ResourceResult copy(BuriedPointInfo buriedPointInfo, MaterialResult materialResult, TransInfos transInfos) {
        return new ResourceResult(buriedPointInfo, materialResult, transInfos);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResourceResult)) {
            return false;
        }
        ResourceResult resourceResult = (ResourceResult) obj;
        return Intrinsics.areEqual(this.buriedPointInfo, resourceResult.buriedPointInfo) && Intrinsics.areEqual(this.materialResult, resourceResult.materialResult) && Intrinsics.areEqual(this.transInfos, resourceResult.transInfos);
    }

    public int hashCode() {
        BuriedPointInfo buriedPointInfo = this.buriedPointInfo;
        int iHashCode = (buriedPointInfo == null ? 0 : buriedPointInfo.hashCode()) * 31;
        MaterialResult materialResult = this.materialResult;
        int iHashCode2 = (iHashCode + (materialResult == null ? 0 : materialResult.hashCode())) * 31;
        TransInfos transInfos = this.transInfos;
        return iHashCode2 + (transInfos != null ? transInfos.hashCode() : 0);
    }

    public final BuriedPointInfo getBuriedPointInfo() {
        return this.buriedPointInfo;
    }

    public final MaterialResult getMaterialResult() {
        return this.materialResult;
    }

    public final TransInfos getTransInfos() {
        return this.transInfos;
    }

    public ResourceResult() {
        this(null, null, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResourceResult(buriedPointInfo=");
        sb.append(this.buriedPointInfo);
        sb.append(", materialResult=");
        sb.append(this.materialResult);
        sb.append(", transInfos=");
        sb.append(this.transInfos);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setBuriedPointInfo(BuriedPointInfo buriedPointInfo) {
        this.buriedPointInfo = buriedPointInfo;
    }

    public final void setMaterialResult(MaterialResult materialResult) {
        this.materialResult = materialResult;
    }

    public final void setTransInfos(TransInfos transInfos) {
        this.transInfos = transInfos;
    }

    public ResourceResult(BuriedPointInfo buriedPointInfo, MaterialResult materialResult, TransInfos transInfos) {
        this.buriedPointInfo = buriedPointInfo;
        this.materialResult = materialResult;
        this.transInfos = transInfos;
    }
}
