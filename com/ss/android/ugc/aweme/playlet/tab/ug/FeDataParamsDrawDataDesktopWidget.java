package com.ss.android.ugc.aweme.playlet.tab.ug;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class FeDataParamsDrawDataDesktopWidget implements Serializable {

    @SerializedName("widget_img")
    public String widget_img;

    @SerializedName("widget_img_height")
    public String widget_img_height;

    public final String getWidget_img() {
        return this.widget_img;
    }

    public final String getWidget_img_height() {
        return this.widget_img_height;
    }

    public final void setWidget_img(String str) {
        this.widget_img = str;
    }

    public final void setWidget_img_height(String str) {
        this.widget_img_height = str;
    }
}
