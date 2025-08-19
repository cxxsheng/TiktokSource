package com.ss.android.ugc.aweme.shortvideo.util;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class UploadMediaInfo implements Serializable {

    @SerializedName("create_time")
    public long createTimestamp;

    @SerializedName("mime_type")
    public String mimeType;

    @SerializedName("modify_time")
    public long modifyTimestamp;

    @SerializedName("upload_origin")
    public String uploadOrigin;

    public final UploadMediaInfo copy(String str, long j, long j2, String str2) {
        return new UploadMediaInfo(str, j, j2, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UploadMediaInfo)) {
            return false;
        }
        UploadMediaInfo uploadMediaInfo = (UploadMediaInfo) obj;
        return Intrinsics.areEqual(this.uploadOrigin, uploadMediaInfo.uploadOrigin) && this.createTimestamp == uploadMediaInfo.createTimestamp && this.modifyTimestamp == uploadMediaInfo.modifyTimestamp && Intrinsics.areEqual(this.mimeType, uploadMediaInfo.mimeType);
    }

    public int hashCode() {
        String str = this.uploadOrigin;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.createTimestamp;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.modifyTimestamp;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str2 = this.mimeType;
        return i2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadMediaInfo(uploadOrigin=");
        sb.append(this.uploadOrigin);
        sb.append(", createTimestamp=");
        sb.append(this.createTimestamp);
        sb.append(", modifyTimestamp=");
        sb.append(this.modifyTimestamp);
        sb.append(", mimeType=");
        sb.append(this.mimeType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getCreateTimestamp() {
        return this.createTimestamp;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final long getModifyTimestamp() {
        return this.modifyTimestamp;
    }

    public final String getUploadOrigin() {
        return this.uploadOrigin;
    }

    public UploadMediaInfo() {
        this("", 0L, 0L, "");
    }

    public final void setCreateTimestamp(long j) {
        this.createTimestamp = j;
    }

    public final void setMimeType(String str) {
        this.mimeType = str;
    }

    public final void setModifyTimestamp(long j) {
        this.modifyTimestamp = j;
    }

    public final void setUploadOrigin(String str) {
        this.uploadOrigin = str;
    }

    public UploadMediaInfo(String str, long j, long j2, String str2) {
        this.uploadOrigin = str;
        this.createTimestamp = j;
        this.modifyTimestamp = j2;
        this.mimeType = str2;
    }
}
