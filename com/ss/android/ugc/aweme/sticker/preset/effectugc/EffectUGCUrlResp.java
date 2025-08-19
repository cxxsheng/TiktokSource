package com.ss.android.ugc.aweme.sticker.preset.effectugc;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class EffectUGCUrlResp implements Serializable {

    @SerializedName("data")
    public final List<EffectUGCUrlInfo> data;

    @SerializedName("message")
    public final String message;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("url_prefix")
    public final List<String> urlPrefix;

    public final EffectUGCUrlResp copy(int i, String str, List<EffectUGCUrlInfo> list, List<String> list2) {
        return new EffectUGCUrlResp(i, str, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EffectUGCUrlResp)) {
            return false;
        }
        EffectUGCUrlResp effectUGCUrlResp = (EffectUGCUrlResp) obj;
        return this.statusCode == effectUGCUrlResp.statusCode && Intrinsics.areEqual(this.message, effectUGCUrlResp.message) && Intrinsics.areEqual(this.data, effectUGCUrlResp.data) && Intrinsics.areEqual(this.urlPrefix, effectUGCUrlResp.urlPrefix);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.message;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<EffectUGCUrlInfo> list = this.data;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.urlPrefix;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectUGCUrlResp(statusCode=");
        sb.append(this.statusCode);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", urlPrefix=");
        sb.append(this.urlPrefix);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<EffectUGCUrlInfo> getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final List<String> getUrlPrefix() {
        return this.urlPrefix;
    }

    public EffectUGCUrlResp() {
        this(0, null, null, null);
    }

    public EffectUGCUrlResp(int i, String str, List<EffectUGCUrlInfo> list, List<String> list2) {
        this.statusCode = i;
        this.message = str;
        this.data = list;
        this.urlPrefix = list2;
    }
}
