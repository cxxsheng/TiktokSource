package com.ss.android.ugc.aweme.shortvideo.publisher;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes11.dex */
public final class CreateAwemeMob {

    @SerializedName("aweme")
    public Aweme aweme;

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }
}
