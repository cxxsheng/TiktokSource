package com.ss.android.ugc.aweme.playlet.tab.ug;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes40.dex */
public final class PlayletWidgetUgTaskResponse implements Serializable {

    @SerializedName("data")
    public PlayletWidgetUgTaskData data;

    @SerializedName("err_no")
    public int errNo = -1;

    @SerializedName("err_tips")
    public String errTips;

    public final PlayletWidgetUgTaskData getData() {
        return this.data;
    }

    public final int getErrNo() {
        return this.errNo;
    }

    public final String getErrTips() {
        return this.errTips;
    }

    public final void setData(PlayletWidgetUgTaskData playletWidgetUgTaskData) {
        this.data = playletWidgetUgTaskData;
    }

    public final void setErrNo(int i) {
        this.errNo = i;
    }

    public final void setErrTips(String str) {
        this.errTips = str;
    }
}
