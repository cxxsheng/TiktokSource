package com.bytedance.ilasdk.jni;

/* loaded from: classes32.dex */
public class RequestParams {
    public transient boolean swigCMemOwn;
    public transient long swigCPtr;

    public void finalize() {
        delete();
    }

    public long getBody_size_() {
        return ILASDKDouyinJNI.RequestParams_body_size__get(this.swigCPtr, this);
    }

    public String getExtra_() {
        return ILASDKDouyinJNI.RequestParams_extra__get(this.swigCPtr, this);
    }

    public long getRequest_id_() {
        return ILASDKDouyinJNI.RequestParams_request_id__get(this.swigCPtr, this);
    }

    public String getUrl_() {
        return ILASDKDouyinJNI.RequestParams_url__get(this.swigCPtr, this);
    }

    public HTTPType getHttpType_() {
        return HTTPType.swigToEnum(ILASDKDouyinJNI.RequestParams_httpType__get(this.swigCPtr, this));
    }

    public synchronized void delete() {
        long j = this.swigCPtr;
        if (j != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                ILASDKDouyinJNI.delete_RequestParams(j);
            }
            this.swigCPtr = 0L;
        }
    }

    public StringStringMap getHeader_map_() {
        long jRequestParams_header_map__get = ILASDKDouyinJNI.RequestParams_header_map__get(this.swigCPtr, this);
        if (jRequestParams_header_map__get == 0) {
            return null;
        }
        return new StringStringMap(jRequestParams_header_map__get, false);
    }

    public StringStringMap getParams_map_() {
        long jRequestParams_params_map__get = ILASDKDouyinJNI.RequestParams_params_map__get(this.swigCPtr, this);
        if (jRequestParams_params_map__get == 0) {
            return null;
        }
        return new StringStringMap(jRequestParams_params_map__get, false);
    }

    public void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }

    public static long getCPtr(RequestParams requestParams) {
        if (requestParams == null) {
            return 0L;
        }
        return requestParams.swigCPtr;
    }

    public void setBody_size_(long j) {
        ILASDKDouyinJNI.RequestParams_body_size__set(this.swigCPtr, this, j);
    }

    public void setExtra_(String str) {
        ILASDKDouyinJNI.RequestParams_extra__set(this.swigCPtr, this, str);
    }

    public void setRequest_id_(long j) {
        ILASDKDouyinJNI.RequestParams_request_id__set(this.swigCPtr, this, j);
    }

    public void setUrl_(String str) {
        ILASDKDouyinJNI.RequestParams_url__set(this.swigCPtr, this, str);
    }

    public void setHeader_map_(StringStringMap stringStringMap) {
        ILASDKDouyinJNI.RequestParams_header_map__set(this.swigCPtr, this, StringStringMap.getCPtr(stringStringMap), stringStringMap);
    }

    public void setHttpType_(HTTPType hTTPType) {
        ILASDKDouyinJNI.RequestParams_httpType__set(this.swigCPtr, this, hTTPType.swigValue());
    }

    public void setParams_map_(StringStringMap stringStringMap) {
        ILASDKDouyinJNI.RequestParams_params_map__set(this.swigCPtr, this, StringStringMap.getCPtr(stringStringMap), stringStringMap);
    }

    public RequestParams(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    public RequestParams(String str, HTTPType hTTPType) {
        this(ILASDKDouyinJNI.new_RequestParams__SWIG_2(str, hTTPType.swigValue()), true);
    }

    public RequestParams(String str, HTTPType hTTPType, StringStringMap stringStringMap) {
        this(ILASDKDouyinJNI.new_RequestParams__SWIG_1(str, hTTPType.swigValue(), StringStringMap.getCPtr(stringStringMap), stringStringMap), true);
    }

    public RequestParams(String str, HTTPType hTTPType, StringStringMap stringStringMap, StringStringMap stringStringMap2) {
        this(ILASDKDouyinJNI.new_RequestParams__SWIG_0(str, hTTPType.swigValue(), StringStringMap.getCPtr(stringStringMap), stringStringMap, StringStringMap.getCPtr(stringStringMap2), stringStringMap2), true);
    }
}
