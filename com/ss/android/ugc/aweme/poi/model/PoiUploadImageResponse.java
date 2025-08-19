package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiUploadImageResponse extends BaseResponse {

    @SerializedName("is_suc")
    public final Boolean a;

    @SerializedName("owner_grant_type")
    public final Integer b;

    @SerializedName("history_id")
    public final String c;

    @SerializedName("schema")
    public final String d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiUploadImageResponse)) {
            return false;
        }
        PoiUploadImageResponse poiUploadImageResponse = (PoiUploadImageResponse) obj;
        return Intrinsics.areEqual(this.a, poiUploadImageResponse.a) && Intrinsics.areEqual(this.b, poiUploadImageResponse.b) && Intrinsics.areEqual(this.c, poiUploadImageResponse.c) && Intrinsics.areEqual(this.d, poiUploadImageResponse.d);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiUploadImageResponse(isSuc=");
        sb.append(this.a);
        sb.append(", ownerGrantType=");
        sb.append(this.b);
        sb.append(", historyId=");
        sb.append(this.c);
        sb.append(", schema=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LJJLIIIJLJLI() {
        return this.a;
    }

    public final String getSchema() {
        return this.d;
    }

    public PoiUploadImageResponse() {
        this(null, null, null, null);
    }

    public PoiUploadImageResponse(Boolean bool, Integer num, String str, String str2) {
        this.a = bool;
        this.b = num;
        this.c = str;
        this.d = str2;
    }
}
