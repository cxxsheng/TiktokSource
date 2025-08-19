package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class SearchEntrancePoiConfig implements Serializable {

    @SerializedName("inner_stream_self_enter_from")
    public String innerStreamSelfEnterFrom;

    @SerializedName("inner_stream_should_append_enter_from_second")
    public boolean innerStreamShouldAppendEnterFromSecond;

    public final String getInnerStreamSelfEnterFrom() {
        return this.innerStreamSelfEnterFrom;
    }

    public final boolean getInnerStreamShouldAppendEnterFromSecond() {
        return this.innerStreamShouldAppendEnterFromSecond;
    }

    public final void setInnerStreamSelfEnterFrom(String str) {
        this.innerStreamSelfEnterFrom = str;
    }

    public final void setInnerStreamShouldAppendEnterFromSecond(boolean z) {
        this.innerStreamShouldAppendEnterFromSecond = z;
    }
}
