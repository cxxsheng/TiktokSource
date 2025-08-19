package com.ss.android.ugc.aweme.shortvideo.infini;

import X.C751170TRw;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniPerformanceMonitorModel implements Serializable {
    public static final C751170TRw Companion = new Object() { // from class: X.0TRw
    };
    public boolean fromSystemRebuild;
    public String jumpId;
    public String preNetCode;
    public String preNetName;

    public final InfiniPerformanceMonitorModel copy(String str, String str2, String str3, boolean z) {
        return new InfiniPerformanceMonitorModel(str, str2, str3, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniPerformanceMonitorModel)) {
            return false;
        }
        InfiniPerformanceMonitorModel infiniPerformanceMonitorModel = (InfiniPerformanceMonitorModel) obj;
        return Intrinsics.areEqual(this.preNetName, infiniPerformanceMonitorModel.preNetName) && Intrinsics.areEqual(this.preNetCode, infiniPerformanceMonitorModel.preNetCode) && Intrinsics.areEqual(this.jumpId, infiniPerformanceMonitorModel.jumpId) && this.fromSystemRebuild == infiniPerformanceMonitorModel.fromSystemRebuild;
    }

    public int hashCode() {
        String str = this.preNetName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.preNetCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.jumpId;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.fromSystemRebuild ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniPerformanceMonitorModel(preNetName=");
        sb.append(this.preNetName);
        sb.append(", preNetCode=");
        sb.append(this.preNetCode);
        sb.append(", jumpId=");
        sb.append(this.jumpId);
        sb.append(", fromSystemRebuild=");
        sb.append(this.fromSystemRebuild);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getFromSystemRebuild() {
        return this.fromSystemRebuild;
    }

    public final String getJumpId() {
        return this.jumpId;
    }

    public final String getPreNetCode() {
        return this.preNetCode;
    }

    public final String getPreNetName() {
        return this.preNetName;
    }

    public InfiniPerformanceMonitorModel() {
        this("", "", "", false);
    }

    public final void setFromSystemRebuild(boolean z) {
        this.fromSystemRebuild = z;
    }

    public final void setJumpId(String str) {
        this.jumpId = str;
    }

    public final void setPreNetCode(String str) {
        this.preNetCode = str;
    }

    public final void setPreNetName(String str) {
        this.preNetName = str;
    }

    public InfiniPerformanceMonitorModel(String str, String str2, String str3, boolean z) {
        this.preNetName = str;
        this.preNetCode = str2;
        this.jumpId = str3;
        this.fromSystemRebuild = z;
    }
}
