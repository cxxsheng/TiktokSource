package com.ss.android.ugc.aweme.hotspot.hotflow.data.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.io.Serializable;

/* loaded from: classes14.dex */
public final class HotFlowCardItem implements Serializable {

    @SerializedName("card_type")
    public Integer cardType = 0;

    @SerializedName("data")
    public HotFlowCardInfoStruct data;
    public boolean hideDivider;
    public boolean isInserted;
    public boolean isMixTab;

    @SerializedName("log_pb")
    public LogPbBean logPb;
    public String openSchema;

    public final Integer getCardType() {
        return this.cardType;
    }

    public final HotFlowCardInfoStruct getData() {
        return this.data;
    }

    public final boolean getHideDivider() {
        return this.hideDivider;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final String getOpenSchema() {
        return this.openSchema;
    }

    public final boolean isInserted() {
        return this.isInserted;
    }

    public final boolean isMixTab() {
        return this.isMixTab;
    }

    public final void setCardType(Integer num) {
        this.cardType = num;
    }

    public final void setData(HotFlowCardInfoStruct hotFlowCardInfoStruct) {
        this.data = hotFlowCardInfoStruct;
    }

    public final void setHideDivider(boolean z) {
        this.hideDivider = z;
    }

    public final void setInserted(boolean z) {
        this.isInserted = z;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setMixTab(boolean z) {
        this.isMixTab = z;
    }

    public final void setOpenSchema(String str) {
        this.openSchema = str;
    }
}
