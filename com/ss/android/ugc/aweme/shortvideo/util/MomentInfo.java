package com.ss.android.ugc.aweme.shortvideo.util;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class MomentInfo implements Serializable {

    @SerializedName("filter_info")
    public String filterInfo;

    @SerializedName("frame_info")
    public String frameInfo;

    public final MomentInfo copy(String str, String str2) {
        return new MomentInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MomentInfo)) {
            return false;
        }
        MomentInfo momentInfo = (MomentInfo) obj;
        return Intrinsics.areEqual(this.frameInfo, momentInfo.frameInfo) && Intrinsics.areEqual(this.filterInfo, momentInfo.filterInfo);
    }

    public int hashCode() {
        String str = this.frameInfo;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.filterInfo;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentInfo(frameInfo=");
        sb.append(this.frameInfo);
        sb.append(", filterInfo=");
        sb.append(this.filterInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFilterInfo() {
        return this.filterInfo;
    }

    public final String getFrameInfo() {
        return this.frameInfo;
    }

    public MomentInfo() {
        this(null, null);
    }

    public final void setFilterInfo(String str) {
        this.filterInfo = str;
    }

    public final void setFrameInfo(String str) {
        this.frameInfo = str;
    }

    public MomentInfo(String str, String str2) {
        this.frameInfo = str;
        this.filterInfo = str2;
    }
}
