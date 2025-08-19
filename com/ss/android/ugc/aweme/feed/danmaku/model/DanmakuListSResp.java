package com.ss.android.ugc.aweme.feed.danmaku.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes14.dex */
public final class DanmakuListSResp extends BaseDanmakuResp {

    @SerializedName("danmaku_list")
    public final List<DanmakuStruct> data;

    @SerializedName("has_more")
    public final int hasMore;

    public final List<DanmakuStruct> getData() {
        return this.data;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n        DanmakuListSResp {\n            \"status_code\": ");
        sb.append(this.status_code);
        sb.append(",\n            \"status_msg\": ");
        sb.append(this.status_msg);
        sb.append(",\n            \"prompts\": ");
        sb.append(this.prompts);
        sb.append(",\n            \"data\": ");
        sb.append(this.data);
        sb.append(",\n            \"has_more\": ");
        sb.append(this.hasMore);
        sb.append(",\n            \"extra\": ");
        sb.append(this.extra);
        sb.append("\n        }\n    ");
        return StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
    }
}
