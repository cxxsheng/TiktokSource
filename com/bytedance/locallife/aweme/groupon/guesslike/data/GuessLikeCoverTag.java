package com.bytedance.locallife.aweme.groupon.guesslike.data;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes14.dex */
public final class GuessLikeCoverTag {

    @SerializedName("tags")
    public List<GuessLikeTagItem> items;

    @SerializedName("jump_url")
    public String jumpUrl;

    public final List<GuessLikeTagItem> getItems() {
        return this.items;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final void setItems(List<GuessLikeTagItem> list) {
        this.items = list;
    }

    public final void setJumpUrl(String str) {
        this.jumpUrl = str;
    }
}
