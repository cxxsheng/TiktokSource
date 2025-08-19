package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.milestone;

import X.C02I9;
import X.C1716250uea;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes29.dex */
public final class MileStoneResponse extends BaseResponse {

    @SerializedName("card_info")
    public C1716250uea a;

    @SerializedName("banner_info")
    public C02I9 b;

    public final C02I9 LJJLIIIJLJLI() {
        return this.b;
    }

    public final C1716250uea LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        if (this.a != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cardInfo ");
            sb.append(this.a);
            return StringBuilderCache.release(sb);
        }
        if (this.b != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("bannerInfo ");
            sb2.append(this.b);
            return StringBuilderCache.release(sb2);
        }
        return "";
    }
}
