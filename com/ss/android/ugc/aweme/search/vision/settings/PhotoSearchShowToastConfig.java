package com.ss.android.ugc.aweme.search.vision.settings;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes20.dex */
public final class PhotoSearchShowToastConfig {

    @SerializedName("delay_time")
    public Long delayTime;

    @SerializedName("show_toast_entrance")
    public String showToastEntrance;

    @SerializedName("text")
    public String text;

    public final Long getDelayTime() {
        return this.delayTime;
    }

    public final String getShowToastEntrance() {
        return this.showToastEntrance;
    }

    public final String getText() {
        return this.text;
    }

    public final void setDelayTime(Long l) {
        this.delayTime = l;
    }

    public final void setShowToastEntrance(String str) {
        this.showToastEntrance = str;
    }

    public final void setText(String str) {
        this.text = str;
    }
}
