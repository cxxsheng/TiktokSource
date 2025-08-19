package com.ss.android.ugc.aweme.payment.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class EntertainmentPredictResponse extends BaseResponse {

    @SerializedName("next_req_current_time")
    public boolean a;

    @SerializedName("next_req_ad_type")
    public int b;

    @SerializedName("force_ad_play_time")
    public int c;

    @SerializedName("request_local_algorithm_package")
    public boolean d;

    @SerializedName("ad_aweme")
    public Aweme e;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public String f;

    @SerializedName("aweme_list")
    public ArrayList<Aweme> g;

    @SerializedName("code")
    public int h;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntertainmentPredictResponse)) {
            return false;
        }
        EntertainmentPredictResponse entertainmentPredictResponse = (EntertainmentPredictResponse) obj;
        return this.a == entertainmentPredictResponse.a && this.b == entertainmentPredictResponse.b && this.c == entertainmentPredictResponse.c && this.d == entertainmentPredictResponse.d && Intrinsics.areEqual(this.e, entertainmentPredictResponse.e) && Intrinsics.areEqual(this.f, entertainmentPredictResponse.f) && Intrinsics.areEqual(this.g, entertainmentPredictResponse.g) && this.h == entertainmentPredictResponse.h;
    }

    public final int hashCode() {
        int i = (((((((this.a ? 1231 : 1237) * 31) + this.b) * 31) + this.c) * 31) + (this.d ? 1231 : 1237)) * 31;
        Aweme aweme = this.e;
        int iHashCode = (i + (aweme == null ? 0 : aweme.hashCode())) * 31;
        String str = this.f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ArrayList<Aweme> arrayList = this.g;
        return ((iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0)) * 31) + this.h;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EntertainmentPredictResponse(nextReqCurrentTime=");
        sb.append(this.a);
        sb.append(", nextReqAdType=");
        sb.append(this.b);
        sb.append(", forceAdPlayTime=");
        sb.append(this.c);
        sb.append(", requestLocal=");
        sb.append(this.d);
        sb.append(", adAweme=");
        sb.append(this.e);
        sb.append(", reason=");
        sb.append(this.f);
        sb.append(", awemeList=");
        sb.append(this.g);
        sb.append(", code=");
        sb.append(this.h);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LJJLIIIJLJLI() {
        return this.c;
    }

    public final int LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public final boolean LJJLIIJ() {
        return this.a;
    }

    public final boolean LJJLJ() {
        return this.d;
    }

    public final Aweme getAdAweme() {
        return this.e;
    }

    public final ArrayList<Aweme> getAwemeList() {
        return this.g;
    }

    public final int getCode() {
        return this.h;
    }

    public EntertainmentPredictResponse() {
        this(false, 0, 0, false, null, null, null, 0);
    }

    public EntertainmentPredictResponse(boolean z, int i, int i2, boolean z2, Aweme aweme, String str, ArrayList<Aweme> arrayList, int i3) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = z2;
        this.e = aweme;
        this.f = str;
        this.g = arrayList;
        this.h = i3;
    }
}
