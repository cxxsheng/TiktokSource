package com.ss.android.ugc.aweme.feed.share.command;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class CoinTaskCommand implements Serializable {

    @SerializedName("data")
    public CoinTaskCommandStruct data;

    public final CoinTaskCommandStruct getData() {
        return this.data;
    }

    public final void setData(CoinTaskCommandStruct coinTaskCommandStruct) {
        this.data = coinTaskCommandStruct;
    }
}
