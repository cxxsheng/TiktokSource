package com.bytedance.android.livesdk.rank;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

@ProtoMessage("webcast.data.RankEnterInfo.RankInfo")
/* loaded from: classes51.dex */
public class RankEntranceSingleInfo {

    @SerializedName("entrance_extra")
    public String entrance_extra;

    @SerializedName("icon")
    public ImageModel icon;

    @SerializedName("pages")
    public List<RankEntrancePage> pages;

    @SerializedName("position")
    public int position;

    @SerializedName("rank_type")
    public int rankType;

    @SerializedName("rank_extra")
    public String rank_extra;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public List<RankEntrancePage> getPages() {
        return this.pages;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RankEntranceSingleInfo{pages=");
        sb.append(this.pages);
        sb.append(", position=");
        sb.append(this.position);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setPages(List<RankEntrancePage> list) {
        this.pages = list;
    }
}
