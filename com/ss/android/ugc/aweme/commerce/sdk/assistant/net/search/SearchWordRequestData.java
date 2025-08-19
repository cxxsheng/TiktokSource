package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.search;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.ExtRequestInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SearchWordRequestData {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("enter_from")
    public final String enterFrom;

    @SerializedName("ext")
    public final ExtRequestInfo ext;

    @SerializedName("session_id")
    public final String sessionId;

    public final SearchWordRequestData copy(String str, String str2, String str3, ExtRequestInfo extRequestInfo) {
        return new SearchWordRequestData(str, str2, str3, extRequestInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchWordRequestData)) {
            return false;
        }
        SearchWordRequestData searchWordRequestData = (SearchWordRequestData) obj;
        return Intrinsics.areEqual(this.content, searchWordRequestData.content) && Intrinsics.areEqual(this.sessionId, searchWordRequestData.sessionId) && Intrinsics.areEqual(this.enterFrom, searchWordRequestData.enterFrom) && Intrinsics.areEqual(this.ext, searchWordRequestData.ext);
    }

    public int hashCode() {
        String str = this.content;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sessionId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.enterFrom;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ExtRequestInfo extRequestInfo = this.ext;
        return iHashCode3 + (extRequestInfo != null ? extRequestInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchWordRequestData(content=");
        sb.append(this.content);
        sb.append(", sessionId=");
        sb.append(this.sessionId);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", ext=");
        sb.append(this.ext);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContent() {
        return this.content;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final ExtRequestInfo getExt() {
        return this.ext;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public SearchWordRequestData() {
        this(null, null, null, null);
    }

    public SearchWordRequestData(String str, String str2, String str3, ExtRequestInfo extRequestInfo) {
        this.content = str;
        this.sessionId = str2;
        this.enterFrom = str3;
        this.ext = extRequestInfo;
    }
}
