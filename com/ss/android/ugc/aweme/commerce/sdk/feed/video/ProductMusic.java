package com.ss.android.ugc.aweme.commerce.sdk.feed.video;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes7.dex */
public final class ProductMusic {

    @SerializedName("audio_url")
    public final String audioUrl;

    @SerializedName("audio_vid")
    public final String audioVid;

    @SerializedName("transaction_time")
    public final List<Long> transactionTime;

    public final String getAudioUrl() {
        return this.audioUrl;
    }

    public final String getAudioVid() {
        return this.audioVid;
    }

    public final List<Long> getTransactionTime() {
        return this.transactionTime;
    }
}
