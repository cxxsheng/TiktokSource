package com.ss.android.ugc.aweme.settings;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchBcmEnterFromSecondConfig {

    @SerializedName("enter_from_second")
    public final String enterFromSecond;

    @SerializedName("page_id")
    public final String pageId;

    public final SearchBcmEnterFromSecondConfig copy(String str, String str2) {
        return new SearchBcmEnterFromSecondConfig(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchBcmEnterFromSecondConfig)) {
            return false;
        }
        SearchBcmEnterFromSecondConfig searchBcmEnterFromSecondConfig = (SearchBcmEnterFromSecondConfig) obj;
        return Intrinsics.areEqual(this.pageId, searchBcmEnterFromSecondConfig.pageId) && Intrinsics.areEqual(this.enterFromSecond, searchBcmEnterFromSecondConfig.enterFromSecond);
    }

    public int hashCode() {
        String str = this.pageId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.enterFromSecond;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchBcmEnterFromSecondConfig(pageId=");
        sb.append(this.pageId);
        sb.append(", enterFromSecond=");
        sb.append(this.enterFromSecond);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterFromSecond() {
        return this.enterFromSecond;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public SearchBcmEnterFromSecondConfig() {
        this(null, null);
    }

    public SearchBcmEnterFromSecondConfig(String str, String str2) {
        this.pageId = str;
        this.enterFromSecond = str2;
    }
}
