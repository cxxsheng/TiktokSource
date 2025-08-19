package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes48.dex */
public final class DrawTicketParamsInfo implements Serializable {

    @SerializedName("draw_ticket_params")
    public String drawTicketParams;

    @SerializedName("track_params")
    public List<? extends Map<String, String>> trackParamsList;

    public final String getDrawTicketParams() {
        return this.drawTicketParams;
    }

    public final List<Map<String, String>> getTrackParamsList() {
        return this.trackParamsList;
    }

    public final void setDrawTicketParams(String str) {
        this.drawTicketParams = str;
    }

    public final void setTrackParamsList(List<? extends Map<String, String>> list) {
        this.trackParamsList = list;
    }
}
