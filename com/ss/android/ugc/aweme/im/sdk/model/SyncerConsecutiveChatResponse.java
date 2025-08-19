package com.ss.android.ugc.aweme.im.sdk.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SyncerConsecutiveChatResponse extends BaseResponse {

    @SerializedName("consecutive_chat_map")
    public final Map<String, String> a;

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append("，consecutiveChatMap: ");
        sb.append(this.a);
        return StringBuilderCache.release(sb);
    }

    public SyncerConsecutiveChatResponse(Map<String, String> consecutiveChatMap) {
        Intrinsics.checkNotNullParameter(consecutiveChatMap, "consecutiveChatMap");
        this.a = consecutiveChatMap;
    }
}
