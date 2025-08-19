package com.ss.android.ugc.aweme.goldbooster_api.popup;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CountdownWidget extends BaseWidget {

    @SerializedName("countdown")
    public final Countdown countdown;

    @SerializedName("text")
    public final Text text;

    public final Countdown getCountdown() {
        return this.countdown;
    }

    public final Text getText() {
        return this.text;
    }

    public CountdownWidget() {
        this(new Countdown(0L, 0L), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountdownWidget(Countdown countdown, Text text) {
        super(null);
        Intrinsics.checkNotNullParameter(countdown, "countdown");
        this.countdown = countdown;
        this.text = text;
    }
}
