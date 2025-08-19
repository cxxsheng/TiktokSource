package com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.live.model;

import X.C278120AoR;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "弃用")
/* loaded from: classes52.dex */
public final class LiveConvergeInnerUrl {
    public static final C278120AoR Companion = new C278120AoR();

    @SerializedName("inner_url")
    public final String innerUrl;

    @SerializedName("key")
    public final String key;

    @SerializedName("req_from")
    public final String reqFrom;

    public final LiveConvergeInnerUrl copy(String str, String str2, String str3) {
        return new LiveConvergeInnerUrl(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveConvergeInnerUrl)) {
            return false;
        }
        LiveConvergeInnerUrl liveConvergeInnerUrl = (LiveConvergeInnerUrl) obj;
        return Intrinsics.areEqual(this.key, liveConvergeInnerUrl.key) && Intrinsics.areEqual(this.reqFrom, liveConvergeInnerUrl.reqFrom) && Intrinsics.areEqual(this.innerUrl, liveConvergeInnerUrl.innerUrl);
    }

    public int hashCode() {
        String str = this.key;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.reqFrom;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.innerUrl;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveConvergeInnerUrl(key=");
        sb.append(this.key);
        sb.append(", reqFrom=");
        sb.append(this.reqFrom);
        sb.append(", innerUrl=");
        sb.append(this.innerUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getInnerUrl() {
        return this.innerUrl;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getReqFrom() {
        return this.reqFrom;
    }

    public final boolean isValid() {
        String str;
        String str2 = this.innerUrl;
        if (str2 != null && str2.length() > 0 && (str = this.reqFrom) != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public LiveConvergeInnerUrl(String str, String str2, String str3) {
        this.key = str;
        this.reqFrom = str2;
        this.innerUrl = str3;
    }
}
