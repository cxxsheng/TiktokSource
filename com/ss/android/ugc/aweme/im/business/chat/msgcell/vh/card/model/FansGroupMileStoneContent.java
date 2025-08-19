package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model;

import X.C1712890uZA;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes29.dex */
public final class FansGroupMileStoneContent extends BaseContent {
    public static final C1712890uZA Companion = new Object() { // from class: X.0uZA
    };

    @SerializedName("avator_decor")
    public UrlModel avatarDecor;

    @SerializedName("hint")
    public String cardHint;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String cardTitle;

    @SerializedName("expired_time")
    public long expiredTime;

    @SerializedName("milestone_info_icon")
    public UrlModel mileStoneInfoIcon;

    @SerializedName("milestone_info_text")
    public String mileStoneInfoText;

    @SerializedName("mileStoneType")
    public int mileStoneType;

    @SerializedName("eventType_logger")
    public String mileStoneType4Log = "";
    public List<? extends Emoji> wishStickerList;

    @SerializedName("wish_text")
    public List<String> wishTextList;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        return "[祝福卡片]";
    }

    public final UrlModel getAvatarDecor() {
        return this.avatarDecor;
    }

    public final String getCardHint() {
        return this.cardHint;
    }

    public final String getCardTitle() {
        return this.cardTitle;
    }

    public final long getExpiredTime() {
        return this.expiredTime;
    }

    public final UrlModel getMileStoneInfoIcon() {
        return this.mileStoneInfoIcon;
    }

    public final String getMileStoneInfoText() {
        return this.mileStoneInfoText;
    }

    public final int getMileStoneType() {
        return this.mileStoneType;
    }

    public final String getMileStoneType4Log() {
        return this.mileStoneType4Log;
    }

    public final List<Emoji> getWishStickerList() {
        return this.wishStickerList;
    }

    public final List<String> getWishTextList() {
        return this.wishTextList;
    }

    public final void setAvatarDecor(UrlModel urlModel) {
        this.avatarDecor = urlModel;
    }

    public final void setCardHint(String str) {
        this.cardHint = str;
    }

    public final void setCardTitle(String str) {
        this.cardTitle = str;
    }

    public final void setExpiredTime(long j) {
        this.expiredTime = j;
    }

    public final void setMileStoneInfoIcon(UrlModel urlModel) {
        this.mileStoneInfoIcon = urlModel;
    }

    public final void setMileStoneInfoText(String str) {
        this.mileStoneInfoText = str;
    }

    public final void setMileStoneType(int i) {
        this.mileStoneType = i;
    }

    public final void setMileStoneType4Log(String str) {
        this.mileStoneType4Log = str;
    }

    public final void setWishStickerList(List<? extends Emoji> list) {
        this.wishStickerList = list;
    }

    public final void setWishTextList(List<String> list) {
        this.wishTextList = list;
    }
}
