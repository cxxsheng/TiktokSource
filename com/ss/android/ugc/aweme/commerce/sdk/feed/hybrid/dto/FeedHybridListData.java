package com.ss.android.ugc.aweme.commerce.sdk.feed.hybrid.dto;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class FeedHybridListData implements Serializable {

    @SerializedName("aweme")
    public Aweme aweme;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final HybridItemExtraInfo extra;

    @SerializedName("type")
    public final Long type;

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final HybridItemExtraInfo getExtra() {
        return this.extra;
    }

    public final Long getType() {
        return this.type;
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }
}
