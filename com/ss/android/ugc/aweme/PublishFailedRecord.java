package com.ss.android.ugc.aweme;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishFailedRecord {
    public final String creationId;
    public final String errorCode;
    public final String errorNetName;
    public final String errorNodeName;
    public boolean isReported;

    public final PublishFailedRecord copy(String creationId, String str, String errorNodeName, String errorCode, boolean z) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(errorNodeName, "errorNodeName");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        return new PublishFailedRecord(creationId, str, errorNodeName, errorCode, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PublishFailedRecord)) {
            return false;
        }
        PublishFailedRecord publishFailedRecord = (PublishFailedRecord) obj;
        return Intrinsics.areEqual(this.creationId, publishFailedRecord.creationId) && Intrinsics.areEqual(this.errorNetName, publishFailedRecord.errorNetName) && Intrinsics.areEqual(this.errorNodeName, publishFailedRecord.errorNodeName) && Intrinsics.areEqual(this.errorCode, publishFailedRecord.errorCode) && this.isReported == publishFailedRecord.isReported;
    }

    public int hashCode() {
        int iHashCode = this.creationId.hashCode() * 31;
        String str = this.errorNetName;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.errorNodeName.hashCode()) * 31) + this.errorCode.hashCode()) * 31) + (this.isReported ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishFailedRecord(creationId=");
        sb.append(this.creationId);
        sb.append(", errorNetName=");
        sb.append(this.errorNetName);
        sb.append(", errorNodeName=");
        sb.append(this.errorNodeName);
        sb.append(", errorCode=");
        sb.append(this.errorCode);
        sb.append(", isReported=");
        sb.append(this.isReported);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorNetName() {
        return this.errorNetName;
    }

    public final String getErrorNodeName() {
        return this.errorNodeName;
    }

    public final boolean isReported() {
        return this.isReported;
    }

    public final void setReported(boolean z) {
        this.isReported = z;
    }

    public PublishFailedRecord(String creationId, String str, String errorNodeName, String errorCode, boolean z) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(errorNodeName, "errorNodeName");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        this.creationId = creationId;
        this.errorNetName = str;
        this.errorNodeName = errorNodeName;
        this.errorCode = errorCode;
        this.isReported = z;
    }
}
