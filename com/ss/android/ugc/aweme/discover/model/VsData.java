package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundImage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes15.dex */
public final class VsData implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("background_image")
    public BackgroundImage backgroundImg;

    @SerializedName("card_bottom_info")
    public CardBottomInfo cardBottomInfo;

    @SerializedName("live_end_info")
    public LiveEndInfo liveEndInfo;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("vs_log")
    public Map<String, String> vsLog;

    @SerializedName("card_type")
    public int cardType = -1;

    @SerializedName("live_type")
    public int liveType = -1;

    public static final class Companion {
    }

    public final BackgroundImage getBackgroundImg() {
        return this.backgroundImg;
    }

    public final CardBottomInfo getCardBottomInfo() {
        return this.cardBottomInfo;
    }

    public final int getCardType() {
        return this.cardType;
    }

    public final LiveEndInfo getLiveEndInfo() {
        return this.liveEndInfo;
    }

    public final int getLiveType() {
        return this.liveType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Map<String, String> getVsLog() {
        return this.vsLog;
    }

    public final void setBackgroundImg(BackgroundImage backgroundImage) {
        this.backgroundImg = backgroundImage;
    }

    public final void setCardBottomInfo(CardBottomInfo cardBottomInfo) {
        this.cardBottomInfo = cardBottomInfo;
    }

    public final void setCardType(int i) {
        this.cardType = i;
    }

    public final void setLiveEndInfo(LiveEndInfo liveEndInfo) {
        this.liveEndInfo = liveEndInfo;
    }

    public final void setLiveType(int i) {
        this.liveType = i;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setVsLog(Map<String, String> map) {
        this.vsLog = map;
    }
}
