package com.ss.android.ugc.aweme.goldbooster_api.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes.dex */
public final class TabTips {

    @SerializedName("nine_path_url")
    public final String backgroundNinePathUrl;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("disappear_when_tapped")
    public final boolean disappearWhenTapped;

    @SerializedName("auto_hide_duration")
    public final long duration;

    @SerializedName("left_margin")
    public final Integer leftMargin;

    @SerializedName("text_color")
    public final String textColor;

    @SerializedName("trigger")
    public final Trigger trigger;

    public final String getBackgroundNinePathUrl() {
        return this.backgroundNinePathUrl;
    }

    public final String getContent() {
        return this.content;
    }

    public final boolean getDisappearWhenTapped() {
        return this.disappearWhenTapped;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final Integer getLeftMargin() {
        return this.leftMargin;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final Trigger getTrigger() {
        return this.trigger;
    }

    public TabTips() {
        this(null, 0L, true, null, null, null, null);
    }

    public TabTips(String str, long j, boolean z, String str2, String str3, Integer num, Trigger trigger) {
        this.content = str;
        this.duration = j;
        this.disappearWhenTapped = z;
        this.backgroundNinePathUrl = str2;
        this.textColor = str3;
        this.leftMargin = num;
        this.trigger = trigger;
    }
}
