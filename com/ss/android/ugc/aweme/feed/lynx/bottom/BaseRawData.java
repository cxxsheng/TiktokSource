package com.ss.android.ugc.aweme.feed.lynx.bottom;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes22.dex */
public class BaseRawData implements Serializable {

    @SerializedName("author_id")
    public String authorId;

    @SerializedName("aweme_type")
    public Integer awemeType;

    @SerializedName("from")
    public String from;

    @SerializedName("group_id")
    public String groupId;

    @SerializedName("is_mini")
    public boolean isMini;

    @SerializedName("log_pb")
    public String logPb;

    @SerializedName("out_aid")
    public String outAid;

    @SerializedName("previous_page")
    public String previousPage;

    public final String getAuthorId() {
        return this.authorId;
    }

    public final Integer getAwemeType() {
        return this.awemeType;
    }

    public final String getFrom() {
        return this.from;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getLogPb() {
        return this.logPb;
    }

    public final String getOutAid() {
        return this.outAid;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final boolean isMini() {
        return this.isMini;
    }

    public BaseRawData() {
        this(null, null, null, false, null, null, null, 0);
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setAwemeType(Integer num) {
        this.awemeType = num;
    }

    public final void setFrom(String str) {
        this.from = str;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setLogPb(String str) {
        this.logPb = str;
    }

    public final void setMini(boolean z) {
        this.isMini = z;
    }

    public final void setOutAid(String str) {
        this.outAid = str;
    }

    public final void setPreviousPage(String str) {
        this.previousPage = str;
    }

    public BaseRawData(String str, String str2, String str3, boolean z, String str4, String str5, String str6, Integer num) {
        this.groupId = str;
        this.authorId = str2;
        this.outAid = str3;
        this.isMini = z;
        this.logPb = str4;
        this.from = str5;
        this.previousPage = str6;
        this.awemeType = num;
    }
}
