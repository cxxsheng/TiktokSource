package com.bytedance.ies.ugc.aweme.interest.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PrivilegeInfo implements Serializable {

    @SerializedName("can_delete")
    public final Boolean canDelete;

    @SerializedName("can_download")
    public final Boolean canDownload;

    @SerializedName("can_upload")
    public final Boolean canUpload;

    public final PrivilegeInfo copy(Boolean bool, Boolean bool2, Boolean bool3) {
        return new PrivilegeInfo(bool, bool2, bool3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PrivilegeInfo)) {
            return false;
        }
        PrivilegeInfo privilegeInfo = (PrivilegeInfo) obj;
        return Intrinsics.areEqual(this.canDelete, privilegeInfo.canDelete) && Intrinsics.areEqual(this.canUpload, privilegeInfo.canUpload) && Intrinsics.areEqual(this.canDownload, privilegeInfo.canDownload);
    }

    public int hashCode() {
        Boolean bool = this.canDelete;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.canUpload;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.canDownload;
        return iHashCode2 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivilegeInfo(canDelete=");
        sb.append(this.canDelete);
        sb.append(", canUpload=");
        sb.append(this.canUpload);
        sb.append(", canDownload=");
        sb.append(this.canDownload);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getCanDelete() {
        return this.canDelete;
    }

    public final Boolean getCanDownload() {
        return this.canDownload;
    }

    public final Boolean getCanUpload() {
        return this.canUpload;
    }

    public PrivilegeInfo() {
        this(null, null, null);
    }

    public PrivilegeInfo(Boolean bool, Boolean bool2, Boolean bool3) {
        this.canDelete = bool;
        this.canUpload = bool2;
        this.canDownload = bool3;
    }
}
