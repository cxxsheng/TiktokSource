package com.ss.android.ugc.aweme.im.sdk.chat.location.impoi;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class IMSearchPoiResponse extends BaseResponse {

    @SerializedName("poi_list")
    public List<IMPoiStruct> a;

    @SerializedName("has_more")
    public boolean b;

    @SerializedName("page")
    public int c;
    public transient String d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMSearchPoiResponse)) {
            return false;
        }
        IMSearchPoiResponse iMSearchPoiResponse = (IMSearchPoiResponse) obj;
        return Intrinsics.areEqual(this.a, iMSearchPoiResponse.a) && this.b == iMSearchPoiResponse.b && this.c == iMSearchPoiResponse.c && Intrinsics.areEqual(this.d, iMSearchPoiResponse.d);
    }

    public final int hashCode() {
        List<IMPoiStruct> list = this.a;
        int iHashCode = (((((list == null ? 0 : list.hashCode()) * 31) + (this.b ? 1231 : 1237)) * 31) + this.c) * 31;
        String str = this.d;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSearchPoiResponse(poiList=");
        sb.append(this.a);
        sb.append(", hasMore=");
        sb.append(this.b);
        sb.append(", page=");
        sb.append(this.c);
        sb.append(", keyword=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getHasMore() {
        return this.b;
    }

    public final int getPage() {
        return this.c;
    }

    public final List<IMPoiStruct> getPoiList() {
        return this.a;
    }

    public IMSearchPoiResponse() {
        this(null, false, 0, null);
    }

    public final void setHasMore(boolean z) {
        this.b = z;
    }

    public final void setPage(int i) {
        this.c = i;
    }

    public IMSearchPoiResponse(List<IMPoiStruct> list, boolean z, int i, String str) {
        this.a = list;
        this.b = z;
        this.c = i;
        this.d = str;
    }
}
