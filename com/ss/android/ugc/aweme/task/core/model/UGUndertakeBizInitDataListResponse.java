package com.ss.android.ugc.aweme.task.core.model;

import X.C1104770ekK;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public final class UGUndertakeBizInitDataListResponse extends BaseResponse {

    @SerializedName("ug_undertake_biz_list")
    public final List<C1104770ekK> a = new ArrayList();

    public final List<C1104770ekK> LJJLIIIJLJLI() {
        return this.a;
    }

    public final String toJson() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"ug_undertake_biz_list\": ");
        sb.append(FormatExtensionKtKt.toJSONString(this.a));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
