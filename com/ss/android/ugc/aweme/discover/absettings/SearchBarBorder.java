package com.ss.android.ugc.aweme.discover.absettings;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes20.dex */
public final class SearchBarBorder implements Serializable {

    @SerializedName("search_bar_border_color")
    public String borderColor;

    @SerializedName("search_button_left_color")
    public String buttonLeft;

    @SerializedName("search_button_right_color")
    public String buttonRight;

    @SerializedName("active_enter_froms")
    public List<String> enterFrom;

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final String getButtonLeft() {
        return this.buttonLeft;
    }

    public final String getButtonRight() {
        return this.buttonRight;
    }

    public final List<String> getEnterFrom() {
        return this.enterFrom;
    }

    public final void setBorderColor(String str) {
        this.borderColor = str;
    }

    public final void setButtonLeft(String str) {
        this.buttonLeft = str;
    }

    public final void setButtonRight(String str) {
        this.buttonRight = str;
    }

    public final void setEnterFrom(List<String> list) {
        this.enterFrom = list;
    }
}
