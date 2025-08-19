package com.bytedance.ies.ugc.aweme.learning.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DailyDelectionResponse extends CommonResponse implements Serializable {

    @SerializedName("lynx_url")
    public final String lynxUrl;

    @SerializedName("today_excellent")
    public final JsonObject todayExcellent;

    public final DailyDelectionResponse copy(JsonObject jsonObject, String str) {
        return new DailyDelectionResponse(jsonObject, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DailyDelectionResponse)) {
            return false;
        }
        DailyDelectionResponse dailyDelectionResponse = (DailyDelectionResponse) obj;
        return Intrinsics.areEqual(this.todayExcellent, dailyDelectionResponse.todayExcellent) && Intrinsics.areEqual(this.lynxUrl, dailyDelectionResponse.lynxUrl);
    }

    public int hashCode() {
        JsonObject jsonObject = this.todayExcellent;
        int iHashCode = (jsonObject == null ? 0 : jsonObject.hashCode()) * 31;
        String str = this.lynxUrl;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DailyDelectionResponse(todayExcellent=");
        sb.append(this.todayExcellent);
        sb.append(", lynxUrl=");
        sb.append(this.lynxUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLynxUrl() {
        return this.lynxUrl;
    }

    public final JsonObject getTodayExcellent() {
        return this.todayExcellent;
    }

    public DailyDelectionResponse() {
        this(null, null);
    }

    public DailyDelectionResponse(JsonObject jsonObject, String str) {
        this.todayExcellent = jsonObject;
        this.lynxUrl = str;
    }
}
