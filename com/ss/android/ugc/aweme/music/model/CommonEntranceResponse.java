package com.ss.android.ugc.aweme.music.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.music.model.template.InsertCommonEntranceResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class CommonEntranceResponse {

    @SerializedName("body")
    public final InsertCommonEntranceResponse body;

    @SerializedName("status")
    public final Integer status;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonEntranceResponse)) {
            return false;
        }
        CommonEntranceResponse commonEntranceResponse = (CommonEntranceResponse) obj;
        return Intrinsics.areEqual(this.status, commonEntranceResponse.status) && Intrinsics.areEqual(this.body, commonEntranceResponse.body);
    }

    public final int hashCode() {
        Integer num = this.status;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        InsertCommonEntranceResponse insertCommonEntranceResponse = this.body;
        return iHashCode + (insertCommonEntranceResponse != null ? insertCommonEntranceResponse.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonEntranceResponse(status=");
        sb.append(this.status);
        sb.append(", body=");
        sb.append(this.body);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final InsertCommonEntranceResponse LIZ() {
        return this.body;
    }

    public final Integer LIZIZ() {
        return this.status;
    }

    public CommonEntranceResponse() {
        this(null, null);
    }

    public CommonEntranceResponse(Integer num, InsertCommonEntranceResponse insertCommonEntranceResponse) {
        this.status = num;
        this.body = insertCommonEntranceResponse;
    }
}
