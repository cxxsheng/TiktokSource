package com.ss.android.ugc.aweme.school.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.school.report.annotation.RequestType;
import kotlin.jvm.internal.Intrinsics;

@RequestType("7")
/* loaded from: classes17.dex */
public final class SchoolAuthResponse extends BaseResponse {

    @SerializedName("school_authed_type")
    public final int a;

    @SerializedName("school_id")
    public final String b;

    @SerializedName("school_name")
    public final String c;

    @SerializedName("school_category")
    public final String d;

    @SerializedName("college_name")
    public final String e;

    @SerializedName("enroll_year")
    public final String f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SchoolAuthResponse)) {
            return false;
        }
        SchoolAuthResponse schoolAuthResponse = (SchoolAuthResponse) obj;
        return this.a == schoolAuthResponse.a && Intrinsics.areEqual(this.b, schoolAuthResponse.b) && Intrinsics.areEqual(this.c, schoolAuthResponse.c) && Intrinsics.areEqual(this.d, schoolAuthResponse.d) && Intrinsics.areEqual(this.e, schoolAuthResponse.e) && Intrinsics.areEqual(this.f, schoolAuthResponse.f);
    }

    public final int hashCode() {
        int i = this.a * 31;
        String str = this.b;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchoolAuthResponse(schoolAuthedType=");
        sb.append(this.a);
        sb.append(", schoolId=");
        sb.append(this.b);
        sb.append(", schoolName=");
        sb.append(this.c);
        sb.append(", schoolCategory=");
        sb.append(this.d);
        sb.append(", collegeName=");
        sb.append(this.e);
        sb.append(", enrollYear=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LJJLIIIJLJLI() {
        return this.e;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.f;
    }

    public final int LJJLIIJ() {
        return this.a;
    }

    public final String LJJLJ() {
        return this.d;
    }

    public final String LJJLJLI() {
        return this.b;
    }

    public final String LJJLL() {
        return this.c;
    }

    public SchoolAuthResponse() {
        this(0, null, null, null, null, null);
    }

    public SchoolAuthResponse(int i, String str, String str2, String str3, String str4, String str5) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
    }
}
