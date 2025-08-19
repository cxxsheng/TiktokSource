package com.ss.android.ugc.aweme.goldbooster_api.popup;

import X.C1145160fnT;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes19.dex */
public final class HeadTitleWidget extends BaseWidget {
    public static final C1145160fnT Companion = new Object() { // from class: X.0fnT
    };

    @SerializedName("style")
    public final int style;

    @SerializedName("text")
    public final Text text;

    public final int getStyle() {
        return this.style;
    }

    public final Text getText() {
        return this.text;
    }

    public HeadTitleWidget() {
        this(0, null);
    }

    public HeadTitleWidget(int i, Text text) {
        super(null);
        this.style = i;
        this.text = text;
    }
}
