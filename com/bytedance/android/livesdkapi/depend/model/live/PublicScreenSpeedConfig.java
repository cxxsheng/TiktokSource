package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public class PublicScreenSpeedConfig {

    @SerializedName("update_interval")
    public long interval = 600;

    @SerializedName("scroll_size")
    public int updateScrollSize = 2;

    @SerializedName("fold_size")
    public int updateFoldSize = 1;

    @SerializedName("scroll_speed")
    public int scrollSpeed = 550;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublicScreenSpeedConfig{interval=");
        sb.append(this.interval);
        sb.append(", updateScrollSize=");
        sb.append(this.updateScrollSize);
        sb.append(", updateFoldSize=");
        sb.append(this.updateFoldSize);
        sb.append(", scrollSpeed=");
        sb.append(this.scrollSpeed);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
