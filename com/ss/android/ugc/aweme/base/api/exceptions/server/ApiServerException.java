package com.ss.android.ugc.aweme.base.api.exceptions.server;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;

/* loaded from: classes21.dex */
public class ApiServerException extends ApiException {
    public static Gson sGson;
    public int blockCode;
    public String mErrorMsg;
    public String mPrompt;
    public Object mResponse;
    public String mUrl;

    public int getBlockCode() {
        return this.blockCode;
    }

    public String getErrorMsg() {
        return this.mErrorMsg;
    }

    public String getPrompt() {
        return this.mPrompt;
    }

    public Object getRawResponse() {
        return this.mResponse;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public String getResponse() {
        return convertResponseToString();
    }

    public String convertResponseToString() {
        Object obj = this.mResponse;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (sGson == null) {
            sGson = new Gson();
        }
        String json = GsonProtectorUtils.toJson(sGson, this.mResponse);
        this.mResponse = json;
        return json;
    }

    public ApiServerException(int i) {
        super(i);
    }

    public void setBlockCode(int i) {
        this.blockCode = i;
    }

    public ApiServerException setErrorMsg(String str) {
        this.mErrorMsg = str;
        return this;
    }

    public ApiServerException setPrompt(String str) {
        this.mPrompt = str;
        return this;
    }

    public ApiServerException setResponse(Object obj) {
        this.mResponse = obj;
        return this;
    }

    public ApiServerException setUrl(String str) {
        this.mUrl = str;
        return this;
    }

    public ApiServerException setResponse(String str) {
        this.mResponse = str;
        return this;
    }

    public static String getErrorCode(Throwable th) {
        while (th != null) {
            if (th instanceof ApiServerException) {
                return String.valueOf(((ApiException) th).getErrorCode());
            }
            th = th.getCause();
        }
        return "";
    }
}
