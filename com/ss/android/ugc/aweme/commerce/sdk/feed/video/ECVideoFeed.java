package com.ss.android.ugc.aweme.commerce.sdk.feed.video;

import com.bytedance.android.shopping.mall.homepage.card.common.CommonData;
import com.bytedance.android.shopping.mall.homepage.card.live.LiveCardData;
import com.bytedance.android.shopping.mall.homepage.card.video.VideoCardData;
import com.bytedance.android.shopping.model.FeedCardProduct;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes7.dex */
public final class ECVideoFeed {

    @SerializedName("aweme")
    public Aweme aweme;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final FeedExtra extra;
    public int feedType;

    @SerializedName("id")
    public final String id;

    @SerializedName("live")
    public final LiveCardData.Live live;

    @SerializedName("product")
    public final CommonData.Product product;

    @SerializedName("promotion")
    public final FeedCardProduct promotion;

    @SerializedName("promotion_music")
    public final ProductMusic promotionMusic;

    @SerializedName("type")
    public final int type;

    @SerializedName("user")
    public final CommonData.User user;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final VideoCardData.Video video;

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final FeedExtra getExtra() {
        return this.extra;
    }

    public final String getId() {
        return this.id;
    }

    public final LiveCardData.Live getLive() {
        return this.live;
    }

    public final CommonData.Product getProduct() {
        return this.product;
    }

    public final FeedCardProduct getPromotion() {
        return this.promotion;
    }

    public final ProductMusic getPromotionMusic() {
        return this.promotionMusic;
    }

    public final int getType() {
        return this.type;
    }

    public final CommonData.User getUser() {
        return this.user;
    }

    public final VideoCardData.Video getVideo() {
        return this.video;
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }
}
