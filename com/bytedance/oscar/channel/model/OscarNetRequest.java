package com.bytedance.oscar.channel.model;

import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes21.dex */
public final class OscarNetRequest {
    public boolean hasMocked;
    public boolean isHistory;
    public double recordTime;
    public String relatedGesture;
    public long timeStamp;

    @SerializedName("HTTPBodyBase64")
    public String httpBodyBase64 = "";
    public Map<String, String> relatedCaseVersion = new LinkedHashMap();
    public Map<String, String> headers = new LinkedHashMap();
    public String url = "";
    public String method = "";
    public String host = "";
    public String path = "";
    public Map<String, String> query = new LinkedHashMap();
    public OscarNetResponse response = new OscarNetResponse();
    public boolean isActive = true;

    public final boolean getHasMocked() {
        return this.hasMocked;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final String getHost() {
        return this.host;
    }

    public final String getHttpBodyBase64() {
        return this.httpBodyBase64;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getPath() {
        return this.path;
    }

    public final Map<String, String> getQuery() {
        return this.query;
    }

    public final double getRecordTime() {
        return this.recordTime;
    }

    public final Map<String, String> getRelatedCaseVersion() {
        return this.relatedCaseVersion;
    }

    public final String getRelatedGesture() {
        return this.relatedGesture;
    }

    public final OscarNetResponse getResponse() {
        return this.response;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public final boolean isHistory() {
        return this.isHistory;
    }

    public final void setActive(boolean z) {
        this.isActive = z;
    }

    public final void setHasMocked(boolean z) {
        this.hasMocked = z;
    }

    public final void setHeaders(Map<String, String> map) {
        this.headers = map;
    }

    public final void setHistory(boolean z) {
        this.isHistory = z;
    }

    public final void setHost(String str) {
        this.host = str;
    }

    public final void setHttpBodyBase64(String str) {
        this.httpBodyBase64 = str;
    }

    public final void setMethod(String str) {
        this.method = str;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public final void setQuery(Map<String, String> map) {
        this.query = map;
    }

    public final void setRecordTime(double d) {
        this.recordTime = d;
    }

    public final void setRelatedCaseVersion(Map<String, String> map) {
        this.relatedCaseVersion = map;
    }

    public final void setRelatedGesture(String str) {
        this.relatedGesture = str;
    }

    public final void setResponse(OscarNetResponse oscarNetResponse) {
        this.response = oscarNetResponse;
    }

    public final void setTimeStamp(long j) {
        this.timeStamp = j;
    }

    public final void setUrl(String str) {
        this.url = str;
    }
}
