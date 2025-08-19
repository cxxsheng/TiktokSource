package com.ss.android.ugc.aweme.music.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public class BillboardWeeklyInfoStruct implements Serializable {

    @SerializedName("end_date")
    public String endDate;

    @SerializedName("last_updated_date")
    public String lastUpdatedDate;

    @SerializedName("serial")
    public int serial;

    @SerializedName("start_date")
    public String startDate;

    public String getEndDate() {
        return this.endDate;
    }

    public String getLastUpdatedDate() {
        return this.lastUpdatedDate;
    }

    public int getSerial() {
        return this.serial;
    }

    public String getStartDate() {
        return this.startDate;
    }

    public void setEndDate(String str) {
        this.endDate = str;
    }

    public void setLastUpdatedDate(String str) {
        this.lastUpdatedDate = str;
    }

    public void setSerial(int i) {
        this.serial = i;
    }

    public void setStartDate(String str) {
        this.startDate = str;
    }
}
