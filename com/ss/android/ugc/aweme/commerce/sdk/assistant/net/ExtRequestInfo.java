package com.ss.android.ugc.aweme.commerce.sdk.assistant.net;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ExtRequestInfo {

    @SerializedName("enter_bot_method")
    public final String enterBotMethod;

    @SerializedName("previous_page")
    public final String previousPage;

    public final ExtRequestInfo copy(String str, String str2) {
        return new ExtRequestInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtRequestInfo)) {
            return false;
        }
        ExtRequestInfo extRequestInfo = (ExtRequestInfo) obj;
        return Intrinsics.areEqual(this.previousPage, extRequestInfo.previousPage) && Intrinsics.areEqual(this.enterBotMethod, extRequestInfo.enterBotMethod);
    }

    public int hashCode() {
        String str = this.previousPage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.enterBotMethod;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtRequestInfo(previousPage=");
        sb.append(this.previousPage);
        sb.append(", enterBotMethod=");
        sb.append(this.enterBotMethod);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterBotMethod() {
        return this.enterBotMethod;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public ExtRequestInfo() {
        this(null, null);
    }

    public ExtRequestInfo(String str, String str2) {
        this.previousPage = str;
        this.enterBotMethod = str2;
    }
}
