package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class CityCardAwemeList extends AwemeList {

    @SerializedName("ala_src")
    public String alaSrc;

    @SerializedName("curr_info")
    public CityCardCollection currInfo;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("next_info")
    public CityCardCollection nextInfo;

    @SerializedName("query")
    public String query;

    public final String getAlaSrc() {
        return this.alaSrc;
    }

    public final CityCardCollection getCurrInfo() {
        return this.currInfo;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final CityCardCollection getNextInfo() {
        return this.nextInfo;
    }

    public final String getQuery() {
        return this.query;
    }

    public final void setAlaSrc(String str) {
        this.alaSrc = str;
    }

    public final void setCurrInfo(CityCardCollection cityCardCollection) {
        this.currInfo = cityCardCollection;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setNextInfo(CityCardCollection cityCardCollection) {
        this.nextInfo = cityCardCollection;
    }

    public final void setQuery(String str) {
        this.query = str;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.AwemeList, com.ss.android.ugc.aweme.discover.model.IAwemeList
    public void updateData(IAwemeList awemeList) {
        CityCardAwemeList cityCardAwemeList;
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        super.updateData(awemeList);
        if ((awemeList instanceof CityCardAwemeList) && (cityCardAwemeList = (CityCardAwemeList) awemeList) != null) {
            this.currInfo = cityCardAwemeList.currInfo;
            this.nextInfo = cityCardAwemeList.nextInfo;
            this.alaSrc = cityCardAwemeList.alaSrc;
            this.query = cityCardAwemeList.query;
            this.logPb = cityCardAwemeList.logPb;
        }
    }
}
