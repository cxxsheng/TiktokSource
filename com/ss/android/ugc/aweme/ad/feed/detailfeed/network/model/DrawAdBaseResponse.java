package com.ss.android.ugc.aweme.ad.feed.detailfeed.network.model;

import X.C19D5;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes40.dex */
public class DrawAdBaseResponse extends BaseResponse implements Serializable {
    public static final C19D5 Companion = new C19D5();

    @SerializedName("aweme_list")
    public ArrayList<Aweme> awemeList;

    @SerializedName("code")
    public int code;

    @SerializedName("context_trace")
    public String contextTrace;

    @SerializedName("effective_time_share")
    public Integer effectiveTimeShare;
    public String headerRequestId;
    public int httpCode = CameraPositionSearchWaitTime.DEFAULT;
    public String httpMessage;

    @SerializedName("msg")
    public String msg;

    public final ArrayList<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getContextTrace() {
        return this.contextTrace;
    }

    public final Integer getEffectiveTimeShare() {
        return this.effectiveTimeShare;
    }

    public final String getHeaderRequestId() {
        return this.headerRequestId;
    }

    public final int getHttpCode() {
        return this.httpCode;
    }

    public final String getHttpMessage() {
        return this.httpMessage;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final void setAwemeList(ArrayList<Aweme> arrayList) {
        this.awemeList = arrayList;
    }

    public final void setCode(int i) {
        this.code = i;
    }

    public final void setContextTrace(String str) {
        this.contextTrace = str;
    }

    public final void setEffectiveTimeShare(Integer num) {
        this.effectiveTimeShare = num;
    }

    public final void setHeaderRequestId(String str) {
        this.headerRequestId = str;
    }

    public final void setHttpCode(int i) {
        this.httpCode = i;
    }

    public final void setHttpMessage(String str) {
        this.httpMessage = str;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }
}
