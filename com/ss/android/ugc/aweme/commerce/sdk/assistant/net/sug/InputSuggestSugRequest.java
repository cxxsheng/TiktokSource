package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.ExtRequestInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class InputSuggestSugRequest {

    @SerializedName("enter_from")
    public final String enterFrom;

    @SerializedName("ext")
    public final ExtRequestInfo ext;

    @SerializedName("user_input")
    public final String input;

    @SerializedName("session_id")
    public final String sessionId;

    public final InputSuggestSugRequest copy(String str, String str2, String str3, ExtRequestInfo extRequestInfo) {
        return new InputSuggestSugRequest(str, str2, str3, extRequestInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InputSuggestSugRequest)) {
            return false;
        }
        InputSuggestSugRequest inputSuggestSugRequest = (InputSuggestSugRequest) obj;
        return Intrinsics.areEqual(this.input, inputSuggestSugRequest.input) && Intrinsics.areEqual(this.sessionId, inputSuggestSugRequest.sessionId) && Intrinsics.areEqual(this.enterFrom, inputSuggestSugRequest.enterFrom) && Intrinsics.areEqual(this.ext, inputSuggestSugRequest.ext);
    }

    public int hashCode() {
        String str = this.input;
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
        sb.append("InputSuggestSugRequest(input=");
        sb.append(this.input);
        sb.append(", sessionId=");
        sb.append(this.sessionId);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", ext=");
        sb.append(this.ext);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final ExtRequestInfo getExt() {
        return this.ext;
    }

    public final String getInput() {
        return this.input;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public InputSuggestSugRequest() {
        this(null, null, null, null);
    }

    public InputSuggestSugRequest(String str, String str2, String str3, ExtRequestInfo extRequestInfo) {
        this.input = str;
        this.sessionId = str2;
        this.enterFrom = str3;
        this.ext = extRequestInfo;
    }
}
