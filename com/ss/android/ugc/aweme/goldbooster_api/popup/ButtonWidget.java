package com.ss.android.ugc.aweme.goldbooster_api.popup;

import X.C1145250fnc;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes19.dex */
public final class ButtonWidget extends BaseWidget {
    public static final C1145250fnc Companion = new Object() { // from class: X.0fnc
    };

    @SerializedName("background")
    public final Background background;

    @SerializedName("icon")
    public final Icon icon;

    @SerializedName("style")
    public final int style;

    @SerializedName("tag")
    public final Tag tag;

    @SerializedName("text")
    public final Text text;

    public final Background getBackground() {
        return this.background;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final int getStyle() {
        return this.style;
    }

    public final Tag getTag() {
        return this.tag;
    }

    public final Text getText() {
        return this.text;
    }

    public ButtonWidget() {
        this(-1, null, null, null, null);
    }

    public ButtonWidget(int i, Text text, Background background, Icon icon, Tag tag) {
        super(null);
        this.style = i;
        this.text = text;
        this.background = background;
        this.icon = icon;
        this.tag = tag;
    }
}
