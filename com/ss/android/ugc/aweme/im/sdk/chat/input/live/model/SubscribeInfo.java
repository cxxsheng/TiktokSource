package com.ss.android.ugc.aweme.im.sdk.chat.input.live.model;

import X.C964700b6P;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes38.dex */
public final class SubscribeInfo implements Serializable {
    public List<String> localAvatarUrl;

    @SerializedName("subscribe_list")
    public List<C964700b6P> subscribeList;

    @SerializedName("subscribe_count")
    public Integer subscribeCount = 0;

    @SerializedName("subscribe_status")
    public Integer subscribeStatus = 0;

    public final List<String> getLocalAvatarUrl() {
        return this.localAvatarUrl;
    }

    public final Integer getSubscribeCount() {
        return this.subscribeCount;
    }

    public final List<C964700b6P> getSubscribeList() {
        return this.subscribeList;
    }

    public final Integer getSubscribeStatus() {
        return this.subscribeStatus;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{subscribe_count:");
        sb.append(this.subscribeCount);
        sb.append(", subscribe_status:");
        sb.append(this.subscribeStatus);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setLocalAvatarUrl(List<String> list) {
        this.localAvatarUrl = list;
    }

    public final void setSubscribeCount(Integer num) {
        this.subscribeCount = num;
    }

    public final void setSubscribeList(List<C964700b6P> list) {
        this.subscribeList = list;
    }

    public final void setSubscribeStatus(Integer num) {
        this.subscribeStatus = num;
    }
}
