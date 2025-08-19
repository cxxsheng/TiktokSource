package com.ss.android.ugc.aweme.im.sdk.chat.location.impoi;

import java.io.Serializable;

/* loaded from: classes33.dex */
public final class IMSearchPoiRequestData implements Serializable {
    public String keyword;
    public String latitude = "";
    public String longitude = "";
    public int searchType = 5;
    public String candidateLoc = "";

    public final String getCandidateLoc() {
        return this.candidateLoc;
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public final String getLatitude() {
        return this.latitude;
    }

    public final String getLongitude() {
        return this.longitude;
    }

    public final int getSearchType() {
        return this.searchType;
    }

    public final void setCandidateLoc(String str) {
        this.candidateLoc = str;
    }

    public final void setKeyword(String str) {
        this.keyword = str;
    }

    public final void setLatitude(String str) {
        this.latitude = str;
    }

    public final void setLongitude(String str) {
        this.longitude = str;
    }

    public final void setSearchType(int i) {
        this.searchType = i;
    }
}
