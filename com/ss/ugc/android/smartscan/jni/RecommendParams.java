package com.ss.ugc.android.smartscan.jni;

import java.math.BigInteger;

/* loaded from: classes50.dex */
public class RecommendParams {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public String getBody() {
        return SmartScanJNI.RecommendParams_body_get(this.swigCPtr, this);
    }

    public BigInteger getLength() {
        return SmartScanJNI.RecommendParams_length_get(this.swigCPtr, this);
    }

    public String getUrl() {
        return SmartScanJNI.RecommendParams_url_get(this.swigCPtr, this);
    }

    public RecommendParams() {
        this(SmartScanJNI.new_RecommendParams(), true);
    }

    public REQUEST_TYPE getRequestType() {
        return REQUEST_TYPE.swigToEnum(SmartScanJNI.RecommendParams_requestType_get(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                SmartScanJNI.delete_RecommendParams(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public MapStringString getHeaders() {
        long jRecommendParams_headers_get = SmartScanJNI.RecommendParams_headers_get(this.swigCPtr, this);
        if (jRecommendParams_headers_get == 0) {
            return null;
        }
        return new MapStringString(jRecommendParams_headers_get, false);
    }

    public MapStringString getQueryParams() {
        long jRecommendParams_queryParams_get = SmartScanJNI.RecommendParams_queryParams_get(this.swigCPtr, this);
        if (jRecommendParams_queryParams_get == 0) {
            return null;
        }
        return new MapStringString(jRecommendParams_queryParams_get, false);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(RecommendParams recommendParams) {
        if (recommendParams == null) {
            return 0L;
        }
        return recommendParams.swigCPtr;
    }

    public void setBody(String str) {
        SmartScanJNI.RecommendParams_body_set(this.swigCPtr, this, str);
    }

    public void setLength(BigInteger bigInteger) {
        SmartScanJNI.RecommendParams_length_set(this.swigCPtr, this, bigInteger);
    }

    public void setUrl(String str) {
        SmartScanJNI.RecommendParams_url_set(this.swigCPtr, this, str);
    }

    public void setHeaders(MapStringString mapStringString) {
        SmartScanJNI.RecommendParams_headers_set(this.swigCPtr, this, MapStringString.getCPtr(mapStringString), mapStringString);
    }

    public void setQueryParams(MapStringString mapStringString) {
        SmartScanJNI.RecommendParams_queryParams_set(this.swigCPtr, this, MapStringString.getCPtr(mapStringString), mapStringString);
    }

    public void setRequestType(REQUEST_TYPE request_type) {
        SmartScanJNI.RecommendParams_requestType_set(this.swigCPtr, this, request_type.swigValue());
    }

    public RecommendParams(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }
}
