package com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UploadThirdAppInfoResponse implements Serializable {

    @SerializedName("BaseResp")
    public final BaseResp baseResp;

    @SerializedName("id")
    public final Long id;

    public final UploadThirdAppInfoResponse copy(BaseResp baseResp, Long l) {
        return new UploadThirdAppInfoResponse(baseResp, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UploadThirdAppInfoResponse)) {
            return false;
        }
        UploadThirdAppInfoResponse uploadThirdAppInfoResponse = (UploadThirdAppInfoResponse) obj;
        return Intrinsics.areEqual(this.baseResp, uploadThirdAppInfoResponse.baseResp) && Intrinsics.areEqual(this.id, uploadThirdAppInfoResponse.id);
    }

    public int hashCode() {
        BaseResp baseResp = this.baseResp;
        int iHashCode = (baseResp == null ? 0 : baseResp.hashCode()) * 31;
        Long l = this.id;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadThirdAppInfoResponse(baseResp=");
        sb.append(this.baseResp);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BaseResp getBaseResp() {
        return this.baseResp;
    }

    public final Long getId() {
        return this.id;
    }

    public UploadThirdAppInfoResponse() {
        this(null, null);
    }

    public UploadThirdAppInfoResponse(BaseResp baseResp, Long l) {
        this.baseResp = baseResp;
        this.id = l;
    }
}
