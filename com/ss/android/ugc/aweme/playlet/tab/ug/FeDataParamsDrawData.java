package com.ss.android.ugc.aweme.playlet.tab.ug;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes19.dex */
public final class FeDataParamsDrawData implements Serializable {

    @SerializedName("desktop_widget")
    public FeDataParamsDrawDataDesktopWidget desktop_widget;

    @SerializedName("main_button_text")
    public String main_button_text;

    @SerializedName("reward")
    public FeDataParamsDrawDataReward reward;

    @SerializedName("sub_title")
    public String sub_title;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final FeDataParamsDrawDataDesktopWidget getDesktop_widget() {
        return this.desktop_widget;
    }

    public final String getMain_button_text() {
        return this.main_button_text;
    }

    public final FeDataParamsDrawDataReward getReward() {
        return this.reward;
    }

    public final String getSub_title() {
        return this.sub_title;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setDesktop_widget(FeDataParamsDrawDataDesktopWidget feDataParamsDrawDataDesktopWidget) {
        this.desktop_widget = feDataParamsDrawDataDesktopWidget;
    }

    public final void setMain_button_text(String str) {
        this.main_button_text = str;
    }

    public final void setReward(FeDataParamsDrawDataReward feDataParamsDrawDataReward) {
        this.reward = feDataParamsDrawDataReward;
    }

    public final void setSub_title(String str) {
        this.sub_title = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
