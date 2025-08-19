package com.ss.android.ugc.aweme.hotsoon.flame.module;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public final class FlameSendItemStats {

    @SerializedName("flame_amount_simple_str")
    public final String flameAmountSimpleStr;

    @SerializedName("flame_sender_count")
    public long flameSenderCount;

    public final String getFlameAmountSimpleStr() {
        return this.flameAmountSimpleStr;
    }

    public final long getFlameSenderCount() {
        return this.flameSenderCount;
    }

    public final void setFlameSenderCount(long j) {
        this.flameSenderCount = j;
    }
}
