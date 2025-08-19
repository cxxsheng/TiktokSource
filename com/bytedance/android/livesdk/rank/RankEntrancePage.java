package com.bytedance.android.livesdk.rank;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.data.RankEnterInfo.Page")
/* loaded from: classes51.dex */
public class RankEntrancePage {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content = "";

    @SerializedName("content_type")
    public int contentType;

    @SerializedName("jump_rank_type")
    public int rankType;

    public String getContent() {
        return this.content;
    }

    public int getRankType() {
        return this.rankType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RankEntrancePage{content='");
        sb.append(this.content);
        sb.append('\'');
        sb.append(", contentType='");
        sb.append(this.contentType);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setRankType(int i) {
        this.rankType = i;
    }
}
