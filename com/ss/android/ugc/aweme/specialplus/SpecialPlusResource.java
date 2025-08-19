package com.ss.android.ugc.aweme.specialplus;

import X.C2553509so;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes21.dex */
public final class SpecialPlusResource extends BaseResponse {

    @SerializedName("rec_effects")
    public List<C2553509so> a;

    public final List<C2553509so> LJJLIIIJLJLI() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpecialPlusResource{status_code=");
        sb.append(this.status_code);
        sb.append(", message='");
        sb.append(this.message);
        sb.append("', status_msg='");
        sb.append(this.status_msg);
        sb.append("', prompts='");
        sb.append(this.prompts);
        sb.append("', extra=");
        sb.append(this.extra);
        sb.append(", recEffects=");
        sb.append(this.a);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
