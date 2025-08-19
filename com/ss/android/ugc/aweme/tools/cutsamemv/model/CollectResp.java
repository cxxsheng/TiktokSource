package com.ss.android.ugc.aweme.tools.cutsamemv.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes47.dex */
public final class CollectResp extends BaseImuseResp {
    @Override // com.ss.android.ugc.effectmanager.common.model.BaseNetResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectResp  status_code = ");
        sb.append(getStatus_code());
        sb.append(", msg = ");
        sb.append(getMessage());
        sb.append(", log_id = ");
        sb.append(getLogId());
        return StringBuilderCache.release(sb);
    }
}
