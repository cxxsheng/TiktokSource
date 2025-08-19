package com.ss.android.ugc.aweme.im.sdk.workbench;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes5.dex */
public final class WorkBenchCellModel implements Serializable {

    @SerializedName("card_type")
    public Integer cardType;

    @SerializedName("last_message")
    public WorkBenchMessage cardsInfo;

    @SerializedName("icon")
    public String iconUrl;

    @SerializedName("mute")
    public Integer mute;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("un_read")
    public Boolean unRead;

    @SerializedName("unread_cnt")
    public Long unreadCnt;

    public final Integer getCardType() {
        return this.cardType;
    }

    public final WorkBenchMessage getCardsInfo() {
        return this.cardsInfo;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final Integer getMute() {
        return this.mute;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Boolean getUnRead() {
        return this.unRead;
    }

    public final Long getUnreadCnt() {
        return this.unreadCnt;
    }

    public final boolean isMute() {
        Integer num = this.mute;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public String toString() {
        Long timeStamp;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[unRead=");
        sb.append(this.unRead);
        sb.append(", cnt");
        sb.append(this.unreadCnt);
        sb.append(", mute:");
        sb.append(this.mute);
        sb.append(", t:");
        WorkBenchMessage workBenchMessage = this.cardsInfo;
        if (workBenchMessage != null) {
            timeStamp = workBenchMessage.getTimeStamp();
        } else {
            timeStamp = null;
        }
        sb.append(timeStamp);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final void setCardType(Integer num) {
        this.cardType = num;
    }

    public final void setCardsInfo(WorkBenchMessage workBenchMessage) {
        this.cardsInfo = workBenchMessage;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setMute(Integer num) {
        this.mute = num;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUnRead(Boolean bool) {
        this.unRead = bool;
    }

    public final void setUnreadCnt(Long l) {
        this.unreadCnt = l;
    }
}
