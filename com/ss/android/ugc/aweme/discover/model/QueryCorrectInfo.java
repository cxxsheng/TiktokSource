package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public class QueryCorrectInfo implements Serializable {
    public static final long serialVersionUID = 1;

    @SerializedName("background_color")
    public String backgroundColor;

    @SerializedName("corrected_query")
    public String correctedKeyword;

    @SerializedName("correct_level")
    public int correctedLevel;

    @SerializedName("dark_text_color")
    public String darkTextColor;

    @SerializedName("origin_query")
    public String originQuery;
    public String requestId;
    public String searchId;

    @SerializedName("text_color")
    public String textColor;
    public boolean useOriginQuery;

    @SerializedName("should_show_divider_line")
    public boolean shouldShowDividerLine = true;

    @SerializedName("text_size")
    public int textSize = 14;

    @SerializedName("margin_top")
    public int marginTop = 16;

    @SerializedName("margin_bottom")
    public int marginBottom = 16;

    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    public String getCorrectedKeyword() {
        return this.correctedKeyword;
    }

    public int getCorrectedLevel() {
        return this.correctedLevel;
    }

    public String getDarkTextColor() {
        return this.darkTextColor;
    }

    public String getOriginQuery() {
        return this.originQuery;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public String getSearchId() {
        return this.searchId;
    }

    public String getTextColor() {
        return this.textColor;
    }

    public boolean isShouldShowDividerLine() {
        return this.shouldShowDividerLine;
    }

    public QueryCorrectInfo copy() {
        QueryCorrectInfo queryCorrectInfo = new QueryCorrectInfo();
        queryCorrectInfo.requestId = this.requestId;
        queryCorrectInfo.searchId = this.searchId;
        queryCorrectInfo.correctedKeyword = this.correctedKeyword;
        queryCorrectInfo.correctedLevel = this.correctedLevel;
        queryCorrectInfo.originQuery = this.originQuery;
        return queryCorrectInfo;
    }

    public void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public void setCorrectedKeyword(String str) {
        this.correctedKeyword = str;
    }

    public void setCorrectedLevel(int i) {
        this.correctedLevel = i;
    }

    public void setDarkTextColor(String str) {
        this.darkTextColor = str;
    }

    public void setOriginQuery(String str) {
        this.originQuery = str;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public void setSearchId(String str) {
        this.searchId = str;
    }

    public void setShouldShowDividerLine(boolean z) {
        this.shouldShowDividerLine = z;
    }

    public void setTextColor(String str) {
        this.textColor = str;
    }
}
