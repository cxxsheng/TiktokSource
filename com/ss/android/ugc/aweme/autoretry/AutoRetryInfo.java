package com.ss.android.ugc.aweme.autoretry;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AutoRetryInfo {
    public final String creationId;
    public int currentAutoRetriedCount;
    public String errorCode;
    public final long firstAutoRetryTimeMs;
    public boolean isCompileError;
    public boolean isFailed;
    public String stage;
    public final String uid;

    public final AutoRetryInfo copy(String creationId, String uid, int i, long j, boolean z, boolean z2, String str, String str2) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        return new AutoRetryInfo(creationId, uid, i, j, z, z2, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AutoRetryInfo)) {
            return false;
        }
        AutoRetryInfo autoRetryInfo = (AutoRetryInfo) obj;
        return Intrinsics.areEqual(this.creationId, autoRetryInfo.creationId) && Intrinsics.areEqual(this.uid, autoRetryInfo.uid) && this.currentAutoRetriedCount == autoRetryInfo.currentAutoRetriedCount && this.firstAutoRetryTimeMs == autoRetryInfo.firstAutoRetryTimeMs && this.isFailed == autoRetryInfo.isFailed && this.isCompileError == autoRetryInfo.isCompileError && Intrinsics.areEqual(this.errorCode, autoRetryInfo.errorCode) && Intrinsics.areEqual(this.stage, autoRetryInfo.stage);
    }

    public int hashCode() {
        int iHashCode = ((((this.creationId.hashCode() * 31) + this.uid.hashCode()) * 31) + this.currentAutoRetriedCount) * 31;
        long j = this.firstAutoRetryTimeMs;
        int i = (((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + (this.isFailed ? 1231 : 1237)) * 31) + (this.isCompileError ? 1231 : 1237)) * 31;
        String str = this.errorCode;
        int iHashCode2 = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.stage;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoRetryInfo(creationId=");
        sb.append(this.creationId);
        sb.append(", uid=");
        sb.append(this.uid);
        sb.append(", currentAutoRetriedCount=");
        sb.append(this.currentAutoRetriedCount);
        sb.append(", firstAutoRetryTimeMs=");
        sb.append(this.firstAutoRetryTimeMs);
        sb.append(", isFailed=");
        sb.append(this.isFailed);
        sb.append(", isCompileError=");
        sb.append(this.isCompileError);
        sb.append(", errorCode=");
        sb.append(this.errorCode);
        sb.append(", stage=");
        sb.append(this.stage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final int getCurrentAutoRetriedCount() {
        return this.currentAutoRetriedCount;
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final long getFirstAutoRetryTimeMs() {
        return this.firstAutoRetryTimeMs;
    }

    public final String getStage() {
        return this.stage;
    }

    public final String getUid() {
        return this.uid;
    }

    public final boolean isCompileError() {
        return this.isCompileError;
    }

    public final boolean isFailed() {
        return this.isFailed;
    }

    public final void setCompileError(boolean z) {
        this.isCompileError = z;
    }

    public final void setCurrentAutoRetriedCount(int i) {
        this.currentAutoRetriedCount = i;
    }

    public final void setErrorCode(String str) {
        this.errorCode = str;
    }

    public final void setFailed(boolean z) {
        this.isFailed = z;
    }

    public final void setStage(String str) {
        this.stage = str;
    }

    public AutoRetryInfo(String creationId, String uid, int i, long j, boolean z, boolean z2, String str, String str2) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.creationId = creationId;
        this.uid = uid;
        this.currentAutoRetriedCount = i;
        this.firstAutoRetryTimeMs = j;
        this.isFailed = z;
        this.isCompileError = z2;
        this.errorCode = str;
        this.stage = str2;
    }
}
