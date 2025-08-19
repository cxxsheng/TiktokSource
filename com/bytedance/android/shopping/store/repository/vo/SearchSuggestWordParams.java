package com.bytedance.android.shopping.store.repository.vo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes23.dex */
public final class SearchSuggestWordParams implements Serializable {

    @SerializedName("channel_id")
    public final String channelId;

    public final String getChannelId() {
        return this.channelId;
    }
}
