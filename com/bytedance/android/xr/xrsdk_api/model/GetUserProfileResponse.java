package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GetUserProfileResponse {
    public final Integer err_no;
    public final String err_tips;
    public final Integer gender;
    public final Integer limit;
    public final String message;
    public final Long state;

    public final GetUserProfileResponse copy(Integer num, Integer num2, Long l, Integer num3, String str, String str2) {
        return new GetUserProfileResponse(num, num2, l, num3, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetUserProfileResponse)) {
            return false;
        }
        GetUserProfileResponse getUserProfileResponse = (GetUserProfileResponse) obj;
        return Intrinsics.areEqual(this.gender, getUserProfileResponse.gender) && Intrinsics.areEqual(this.limit, getUserProfileResponse.limit) && Intrinsics.areEqual(this.state, getUserProfileResponse.state) && Intrinsics.areEqual(this.err_no, getUserProfileResponse.err_no) && Intrinsics.areEqual(this.message, getUserProfileResponse.message) && Intrinsics.areEqual(this.err_tips, getUserProfileResponse.err_tips);
    }

    public int hashCode() {
        Integer num = this.gender;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.limit;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.state;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num3 = this.err_no;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.message;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.err_tips;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetUserProfileResponse(gender=");
        sb.append(this.gender);
        sb.append(", limit=");
        sb.append(this.limit);
        sb.append(", state=");
        sb.append(this.state);
        sb.append(", err_no=");
        sb.append(this.err_no);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", err_tips=");
        sb.append(this.err_tips);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getErr_no() {
        return this.err_no;
    }

    public final String getErr_tips() {
        return this.err_tips;
    }

    public final Integer getGender() {
        return this.gender;
    }

    public final Integer getLimit() {
        return this.limit;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Long getState() {
        return this.state;
    }

    public GetUserProfileResponse() {
        this(1, 0, 0L, 0, "", "");
    }

    public GetUserProfileResponse(Integer num, Integer num2, Long l, Integer num3, String str, String str2) {
        this.gender = num;
        this.limit = num2;
        this.state = l;
        this.err_no = num3;
        this.message = str;
        this.err_tips = str2;
    }
}
