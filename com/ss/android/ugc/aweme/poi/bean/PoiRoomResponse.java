package com.ss.android.ugc.aweme.poi.bean;

import X.C09AF;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiRoomResponse extends BaseResponse {

    @SerializedName("poi_room")
    public final C09AF a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PoiRoomResponse) && Intrinsics.areEqual(this.a, ((PoiRoomResponse) obj).a);
    }

    public final int hashCode() {
        C09AF c09af = this.a;
        if (c09af == null) {
            return 0;
        }
        return c09af.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiRoomResponse(poiRoomStruct=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C09AF LJJLIIIJLJLI() {
        return this.a;
    }

    public PoiRoomResponse(C09AF c09af) {
        this.a = c09af;
    }
}
