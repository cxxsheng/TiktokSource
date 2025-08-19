package com.ss.android.ugc.aweme.goldbooster_api.popup;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes19.dex */
public class BaseWidget {

    @SerializedName("space")
    public final Space space;

    public final Space getSpace() {
        return this.space;
    }

    public BaseWidget() {
        this(null);
    }

    public BaseWidget(Space space) {
        this.space = space;
    }
}
