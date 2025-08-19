package com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest;

import X.C388501We;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LiveCardResponse extends BaseResponse {

    @SerializedName("live_card_resp")
    public final C388501We a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LiveCardResponse) && Intrinsics.areEqual(this.a, ((LiveCardResponse) obj).a);
    }

    public final int hashCode() {
        C388501We c388501We = this.a;
        if (c388501We == null) {
            return 0;
        }
        return c388501We.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCardResponse(liveCardResp=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C388501We LJJLIIIJLJLI() {
        return this.a;
    }

    public LiveCardResponse() {
        this(null);
    }

    public LiveCardResponse(C388501We c388501We) {
        this.a = c388501We;
    }
}
