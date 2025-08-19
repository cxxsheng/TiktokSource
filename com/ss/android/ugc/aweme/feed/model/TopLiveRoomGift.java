package com.ss.android.ugc.aweme.feed.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes13.dex */
public final class TopLiveRoomGift implements Serializable {

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("gift_id")
    public Integer giftId;

    @SerializedName("icon")
    public UrlModel icon;

    public final String getDescription() {
        return this.description;
    }

    public final Integer getGiftId() {
        return this.giftId;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setGiftId(Integer num) {
        this.giftId = num;
    }

    public final void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }
}
