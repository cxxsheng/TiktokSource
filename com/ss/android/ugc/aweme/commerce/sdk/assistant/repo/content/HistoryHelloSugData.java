package com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class HistoryHelloSugData {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("sug_id")
    public final String sugId;

    public final HistoryHelloSugData copy(String str, String str2) {
        return new HistoryHelloSugData(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HistoryHelloSugData)) {
            return false;
        }
        HistoryHelloSugData historyHelloSugData = (HistoryHelloSugData) obj;
        return Intrinsics.areEqual(this.sugId, historyHelloSugData.sugId) && Intrinsics.areEqual(this.content, historyHelloSugData.content);
    }

    public int hashCode() {
        String str = this.sugId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.content;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HistoryHelloSugData(sugId=");
        sb.append(this.sugId);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContent() {
        return this.content;
    }

    public final String getSugId() {
        return this.sugId;
    }

    public HistoryHelloSugData() {
        this(null, null);
    }

    public HistoryHelloSugData(String str, String str2) {
        this.sugId = str;
        this.content = str2;
    }
}
