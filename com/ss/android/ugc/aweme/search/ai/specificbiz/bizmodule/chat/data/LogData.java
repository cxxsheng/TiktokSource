package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class LogData implements Serializable {

    @SerializedName("enter_from")
    public String enterFrom;

    @SerializedName("enter_from_second")
    public String enterFromSecond;

    @SerializedName("pre_search_id")
    public String preSearchId;

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterFromSecond() {
        return this.enterFromSecond;
    }

    public final String getPreSearchId() {
        return this.preSearchId;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterFromSecond(String str) {
        this.enterFromSecond = str;
    }

    public final void setPreSearchId(String str) {
        this.preSearchId = str;
    }
}
