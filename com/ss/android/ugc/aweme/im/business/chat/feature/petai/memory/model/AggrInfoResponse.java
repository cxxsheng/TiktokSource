package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model;

import X.C21058086r;
import X.C529400Kil;
import X.C529410Kim;
import X.C529450Kiq;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class AggrInfoResponse extends BaseResponse {

    @SerializedName("basic_info_response")
    public final C529450Kiq a;

    @SerializedName("secret_key_response")
    public final C529410Kim b;

    @SerializedName("delete_record_response")
    public final C529400Kil c;

    @SerializedName("character_response")
    public final C21058086r d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AggrInfoResponse)) {
            return false;
        }
        AggrInfoResponse aggrInfoResponse = (AggrInfoResponse) obj;
        return Intrinsics.areEqual(this.a, aggrInfoResponse.a) && Intrinsics.areEqual(this.b, aggrInfoResponse.b) && Intrinsics.areEqual(this.c, aggrInfoResponse.c) && Intrinsics.areEqual(this.d, aggrInfoResponse.d);
    }

    public final int hashCode() {
        C529450Kiq c529450Kiq = this.a;
        int iHashCode = (c529450Kiq == null ? 0 : c529450Kiq.hashCode()) * 31;
        C529410Kim c529410Kim = this.b;
        int iHashCode2 = (iHashCode + (c529410Kim == null ? 0 : c529410Kim.hashCode())) * 31;
        C529400Kil c529400Kil = this.c;
        int iHashCode3 = (iHashCode2 + (c529400Kil == null ? 0 : c529400Kil.hashCode())) * 31;
        C21058086r c21058086r = this.d;
        return iHashCode3 + (c21058086r != null ? c21058086r.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AggrInfoResponse(basicInfoResponse=");
        sb.append(this.a);
        sb.append(", secretKeyResponse=");
        sb.append(this.b);
        sb.append(", deleteRecordResponse=");
        sb.append(this.c);
        sb.append(", characterResponse=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C529450Kiq LJJLIIIJLJLI() {
        return this.a;
    }

    public final C21058086r LJJLIIIJLLLLLLLZ() {
        return this.d;
    }

    public final C529400Kil LJJLIIJ() {
        return this.c;
    }

    public final C529410Kim LJJLJ() {
        return this.b;
    }

    public AggrInfoResponse() {
        this(null, null, null, null);
    }

    public AggrInfoResponse(C529450Kiq c529450Kiq, C529410Kim c529410Kim, C529400Kil c529400Kil, C21058086r c21058086r) {
        this.a = c529450Kiq;
        this.b = c529410Kim;
        this.c = c529400Kil;
        this.d = c21058086r;
    }
}
