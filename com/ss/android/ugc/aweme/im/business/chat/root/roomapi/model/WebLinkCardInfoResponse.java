package com.ss.android.ugc.aweme.im.business.chat.root.roomapi.model;

import X.C2249781Cur;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class WebLinkCardInfoResponse extends BaseResponse {

    @SerializedName("card")
    public final C2249781Cur a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WebLinkCardInfoResponse) && Intrinsics.areEqual(this.a, ((WebLinkCardInfoResponse) obj).a);
    }

    public final int hashCode() {
        C2249781Cur c2249781Cur = this.a;
        if (c2249781Cur == null) {
            return 0;
        }
        return c2249781Cur.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebLinkCardInfoResponse(card=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2249781Cur LJJLIIIJLJLI() {
        return this.a;
    }

    public WebLinkCardInfoResponse() {
        this(null);
    }

    public WebLinkCardInfoResponse(C2249781Cur c2249781Cur) {
        this.a = c2249781Cur;
    }
}
