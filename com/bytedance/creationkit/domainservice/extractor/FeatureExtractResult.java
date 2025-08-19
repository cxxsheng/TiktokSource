package com.bytedance.creationkit.domainservice.extractor;

import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class FeatureExtractResult {
    public final int errorCode;
    public final String errorMsg;
    public final long featureExtractCost;
    public final boolean isSuccess;
    public final MaterialFeatureBean materialFeatureBean;

    public final FeatureExtractResult copy(boolean z, MaterialFeatureBean materialFeatureBean, long j, int i, String str) {
        Intrinsics.checkNotNullParameter(materialFeatureBean, "materialFeatureBean");
        return new FeatureExtractResult(z, materialFeatureBean, j, i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeatureExtractResult)) {
            return false;
        }
        FeatureExtractResult featureExtractResult = (FeatureExtractResult) obj;
        return this.isSuccess == featureExtractResult.isSuccess && Intrinsics.areEqual(this.materialFeatureBean, featureExtractResult.materialFeatureBean) && this.featureExtractCost == featureExtractResult.featureExtractCost && this.errorCode == featureExtractResult.errorCode && Intrinsics.areEqual(this.errorMsg, featureExtractResult.errorMsg);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    public int hashCode() {
        boolean z = this.isSuccess;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iHashCode = ((r0 * 31) + this.materialFeatureBean.hashCode()) * 31;
        long j = this.featureExtractCost;
        int i = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.errorCode) * 31;
        String str = this.errorMsg;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeatureExtractResult(isSuccess=");
        sb.append(this.isSuccess);
        sb.append(", materialFeatureBean=");
        sb.append(this.materialFeatureBean);
        sb.append(", featureExtractCost=");
        sb.append(this.featureExtractCost);
        sb.append(", errorCode=");
        sb.append(this.errorCode);
        sb.append(", errorMsg=");
        sb.append((Object) this.errorMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final long getFeatureExtractCost() {
        return this.featureExtractCost;
    }

    public final MaterialFeatureBean getMaterialFeatureBean() {
        return this.materialFeatureBean;
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    public FeatureExtractResult(boolean z, MaterialFeatureBean materialFeatureBean, long j, int i, String str) {
        Intrinsics.checkNotNullParameter(materialFeatureBean, "materialFeatureBean");
        this.isSuccess = z;
        this.materialFeatureBean = materialFeatureBean;
        this.featureExtractCost = j;
        this.errorCode = i;
        this.errorMsg = str;
    }
}
