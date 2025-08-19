package com.ss.android.ugc.aweme.im.share.sharelist.fetch;

import X.C0UTP;
import X.C1856530yIq;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GetShareListResponse extends BaseResponse {

    @SerializedName("share_list")
    public final List<C1856530yIq> a;

    @SerializedName("total_share_source")
    public final Map<String, ShareSourceAttr> b;

    @SerializedName("request_config")
    public final C0UTP c;

    @SerializedName("log_pb")
    public final JsonElement d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetShareListResponse)) {
            return false;
        }
        GetShareListResponse getShareListResponse = (GetShareListResponse) obj;
        return Intrinsics.areEqual(this.a, getShareListResponse.a) && Intrinsics.areEqual(this.b, getShareListResponse.b) && Intrinsics.areEqual(this.c, getShareListResponse.c) && Intrinsics.areEqual(this.d, getShareListResponse.d);
    }

    public final int hashCode() {
        List<C1856530yIq> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Map<String, ShareSourceAttr> map = this.b;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        C0UTP c0utp = this.c;
        int iHashCode3 = (iHashCode2 + (c0utp == null ? 0 : c0utp.hashCode())) * 31;
        JsonElement jsonElement = this.d;
        return iHashCode3 + (jsonElement != null ? jsonElement.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetShareListResponse(shareList=");
        sb.append(this.a);
        sb.append(", totalShareSource=");
        sb.append(this.b);
        sb.append(", requestConfig=");
        sb.append(this.c);
        sb.append(", logId=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonElement LJJLIIIJLLLLLLLZ() {
        return this.d;
    }

    public final C0UTP LJJLIIJ() {
        return this.c;
    }

    public final List<C1856530yIq> LJJLJ() {
        return this.a;
    }

    public final Map<String, ShareSourceAttr> LJJLJLI() {
        return this.b;
    }

    public static GetShareListResponse LJJLIIIJLJLI(GetShareListResponse getShareListResponse) {
        Map<String, ShareSourceAttr> map = getShareListResponse.b;
        C0UTP c0utp = getShareListResponse.c;
        JsonElement jsonElement = getShareListResponse.d;
        getShareListResponse.getClass();
        return new GetShareListResponse(null, map, c0utp, jsonElement);
    }

    public GetShareListResponse(List<C1856530yIq> list, Map<String, ShareSourceAttr> map, C0UTP c0utp, JsonElement jsonElement) {
        this.a = list;
        this.b = map;
        this.c = c0utp;
        this.d = jsonElement;
    }
}
