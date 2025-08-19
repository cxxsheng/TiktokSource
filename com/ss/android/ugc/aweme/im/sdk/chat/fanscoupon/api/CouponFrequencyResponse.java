package com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes45.dex */
public final class CouponFrequencyResponse extends BaseResponse {

    @SerializedName("send_status")
    public final Integer a = -1;

    @SerializedName("toast")
    public final String b = "";

    public final String getToast() {
        return this.b;
    }

    public final boolean LJJLIIIJLJLI() {
        Integer num = this.a;
        if (num != null && num.intValue() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendStatus ");
        sb.append(this.a);
        sb.append(" toast ");
        sb.append(this.b);
        sb.append(' ');
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }
}
