package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LiveTreasureResponse {

    @SerializedName("data")
    public final LiveTreasureData data;

    @SerializedName("err_no")
    public final int errorCode;

    @SerializedName("err_tips")
    public final String message;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveTreasureResponse)) {
            return false;
        }
        LiveTreasureResponse liveTreasureResponse = (LiveTreasureResponse) obj;
        return this.errorCode == liveTreasureResponse.errorCode && Intrinsics.areEqual(this.message, liveTreasureResponse.message) && Intrinsics.areEqual(this.data, liveTreasureResponse.data);
    }

    public final int hashCode() {
        int i = this.errorCode * 31;
        String str = this.message;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        LiveTreasureData liveTreasureData = this.data;
        return iHashCode + (liveTreasureData != null ? liveTreasureData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveTreasureResponse(errorCode=");
        sb.append(this.errorCode);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LiveTreasureData LIZ() {
        return this.data;
    }

    public LiveTreasureResponse() {
        this(0, null, null);
    }

    public LiveTreasureResponse(int i, String str, LiveTreasureData liveTreasureData) {
        this.errorCode = i;
        this.message = str;
        this.data = liveTreasureData;
    }
}
