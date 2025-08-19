package com.ss.android.ugc.aweme.goldbooster_api.popup;

import X.C1145120fnP;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes19.dex */
public final class PopupCloseButton {
    public static final C1145120fnP Companion = new Object() { // from class: X.0fnP
    };

    @SerializedName("action")
    public final List<PopupAction> action;

    @SerializedName("color")
    public final String color;

    @SerializedName("type")
    public final int type;

    @SerializedName("url")
    public final String url;

    public final List<PopupAction> getAction() {
        return this.action;
    }

    public final String getColor() {
        return this.color;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public PopupCloseButton() {
        this(0, null, null, null);
    }

    public PopupCloseButton(int i, String str, List<PopupAction> list, String str2) {
        this.type = i;
        this.url = str;
        this.action = list;
        this.color = str2;
    }
}
