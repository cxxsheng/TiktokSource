package com.tt.miniapphost.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class OatVerifyEntity {
    public final double oatVerifyDuration;
    public final String oatVerifyResult;
    public final boolean switchToHost;

    public final OatVerifyEntity copy(double d, String oatVerifyResult, boolean z) {
        Intrinsics.checkNotNullParameter(oatVerifyResult, "oatVerifyResult");
        return new OatVerifyEntity(d, oatVerifyResult, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OatVerifyEntity)) {
            return false;
        }
        OatVerifyEntity oatVerifyEntity = (OatVerifyEntity) obj;
        return Double.compare(this.oatVerifyDuration, oatVerifyEntity.oatVerifyDuration) == 0 && Intrinsics.areEqual(this.oatVerifyResult, oatVerifyEntity.oatVerifyResult) && this.switchToHost == oatVerifyEntity.switchToHost;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.oatVerifyDuration);
        return (((((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31) + this.oatVerifyResult.hashCode()) * 31) + (this.switchToHost ? 1231 : 1237);
    }

    public final double getOatVerifyDuration() {
        return this.oatVerifyDuration;
    }

    public final String getOatVerifyResult() {
        return this.oatVerifyResult;
    }

    public final boolean getSwitchToHost() {
        return this.switchToHost;
    }

    public OatVerifyEntity() {
        this(-1.0d, "NO_NEED", false);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{duration=");
        sb.append(this.oatVerifyDuration);
        sb.append("ms, result=");
        sb.append(this.oatVerifyResult);
        sb.append(", switchToHost=");
        sb.append(this.switchToHost);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public OatVerifyEntity(double d, String oatVerifyResult, boolean z) {
        Intrinsics.checkNotNullParameter(oatVerifyResult, "oatVerifyResult");
        this.oatVerifyDuration = d;
        this.oatVerifyResult = oatVerifyResult;
        this.switchToHost = z;
    }
}
