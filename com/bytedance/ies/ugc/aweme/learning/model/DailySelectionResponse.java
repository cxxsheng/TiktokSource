package com.bytedance.ies.ugc.aweme.learning.model;

import X.InterfaceC1331780keT;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DailySelectionResponse extends CommonResponse implements InterfaceC1331780keT {

    @SerializedName("previous_data")
    public final List<Object> a;

    @SerializedName("next_day_timestamp")
    public final String b;

    @SerializedName("has_more")
    public final boolean c;
    public String d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DailySelectionResponse)) {
            return false;
        }
        DailySelectionResponse dailySelectionResponse = (DailySelectionResponse) obj;
        return Intrinsics.areEqual(this.a, dailySelectionResponse.a) && Intrinsics.areEqual(this.b, dailySelectionResponse.b) && this.c == dailySelectionResponse.c;
    }

    public final int hashCode() {
        List<Object> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.c ? 1231 : 1237);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DailySelectionResponse(dailyData=");
        sb.append(this.a);
        sb.append(", nextDayTimestamp=");
        sb.append(this.b);
        sb.append(", hasMore=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public DailySelectionResponse() {
        this(null, null, false);
    }

    @Override // X.InterfaceC1331780keT
    public final String getRequestId() {
        String str = this.d;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        this.d = str;
    }

    public DailySelectionResponse(List<Object> list, String str, boolean z) {
        this.a = list;
        this.b = str;
        this.c = z;
    }
}
