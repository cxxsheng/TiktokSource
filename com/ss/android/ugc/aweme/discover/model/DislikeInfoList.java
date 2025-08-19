package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DislikeInfoList implements Serializable {

    @SerializedName("dislike_reason")
    public final String dislikeReason;

    @SerializedName("icon_header_url")
    public final String iconHeaderUrl;

    @SerializedName("id")
    public final Integer id;

    public final DislikeInfoList copy(Integer num, String str, String str2) {
        return new DislikeInfoList(num, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DislikeInfoList)) {
            return false;
        }
        DislikeInfoList dislikeInfoList = (DislikeInfoList) obj;
        return Intrinsics.areEqual(this.id, dislikeInfoList.id) && Intrinsics.areEqual(this.iconHeaderUrl, dislikeInfoList.iconHeaderUrl) && Intrinsics.areEqual(this.dislikeReason, dislikeInfoList.dislikeReason);
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.iconHeaderUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.dislikeReason;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DislikeInfoList(id=");
        sb.append(this.id);
        sb.append(", iconHeaderUrl=");
        sb.append(this.iconHeaderUrl);
        sb.append(", dislikeReason=");
        sb.append(this.dislikeReason);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDislikeReason() {
        return this.dislikeReason;
    }

    public final String getIconHeaderUrl() {
        return this.iconHeaderUrl;
    }

    public final Integer getId() {
        return this.id;
    }

    public DislikeInfoList() {
        this(null, null, null);
    }

    public DislikeInfoList(Integer num, String str, String str2) {
        this.id = num;
        this.iconHeaderUrl = str;
        this.dislikeReason = str2;
    }
}
