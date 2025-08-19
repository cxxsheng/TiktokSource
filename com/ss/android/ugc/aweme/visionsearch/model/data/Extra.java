package com.ss.android.ugc.aweme.visionsearch.model.data;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public class Extra implements Serializable {

    @SerializedName("fatal_item_ids")
    public List<String> fatalItemIds;

    @SerializedName("logid")
    public String logid;

    @SerializedName("now")
    public long now;

    public List<String> getFatalItemIds() {
        return this.fatalItemIds;
    }

    public String getLogid() {
        return this.logid;
    }

    public long getNow() {
        return this.now;
    }

    public void setFatalItemIds(List<String> list) {
        this.fatalItemIds = list;
    }

    public void setLogid(String str) {
        this.logid = str;
    }

    public void setNow(long j) {
        this.now = j;
    }
}
