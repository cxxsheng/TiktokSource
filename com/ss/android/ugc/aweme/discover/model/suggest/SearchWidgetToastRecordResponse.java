package com.ss.android.ugc.aweme.discover.model.suggest;

import X.C1167510gNW;
import X.InterfaceC1167540gNZ;
import X.InterfaceC1331780keT;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.SuggestWords;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchWidgetToastRecordResponse implements InterfaceC1331780keT, InterfaceC1167540gNZ {

    @SerializedName("data")
    public List<TypeWords> data;

    @SerializedName("errno")
    public final int errno;

    @SerializedName("log_id")
    public final String logId;

    @SerializedName("msg")
    public final String msg;
    public String requestId = "";
    public BaseHttpRequestInfo<?> requestInfo;

    @SerializedName("suggest_words")
    public SuggestWords suggestWords;

    @Override // X.InterfaceC1331780keT
    public final String getRequestId() {
        return this.requestId;
    }

    @Override // X.InterfaceC1167540gNZ
    public final BaseHttpRequestInfo<?> getRequestInfo() {
        return this.requestInfo;
    }

    @Override // X.InterfaceC1167540gNZ
    public final C1167510gNW getRequestLog() {
        BaseHttpRequestInfo<?> baseHttpRequestInfo = this.requestInfo;
        if (baseHttpRequestInfo == null) {
            return null;
        }
        Object objFromJson = GsonProtectorUtils.fromJson(InterfaceC1167540gNZ.LLZIL, baseHttpRequestInfo.requestLog, (Class<Object>) C1167510gNW.class);
        Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type com.ss.android.ugc.aweme.app.api.RequestLog");
        return (C1167510gNW) objFromJson;
    }

    public final String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @Override // X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        this.requestId = str;
    }

    @Override // X.InterfaceC1167540gNZ
    public final void setRequestInfo(BaseHttpRequestInfo<?> baseHttpRequestInfo) {
        this.requestInfo = baseHttpRequestInfo;
    }
}
