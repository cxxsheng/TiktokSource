package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.feedback;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SubmitFeedBackResponseData {

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final SubmitFeedBackResponseData copy(int i, String str) {
        return new SubmitFeedBackResponseData(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubmitFeedBackResponseData)) {
            return false;
        }
        SubmitFeedBackResponseData submitFeedBackResponseData = (SubmitFeedBackResponseData) obj;
        return this.statusCode == submitFeedBackResponseData.statusCode && Intrinsics.areEqual(this.statusMsg, submitFeedBackResponseData.statusMsg);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubmitFeedBackResponseData(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public SubmitFeedBackResponseData() {
        this(0, null);
    }

    public SubmitFeedBackResponseData(int i, String str) {
        this.statusCode = i;
        this.statusMsg = str;
    }
}
