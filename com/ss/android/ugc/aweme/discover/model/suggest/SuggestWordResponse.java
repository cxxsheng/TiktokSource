package com.ss.android.ugc.aweme.discover.model.suggest;

import X.C1167510gNW;
import X.InterfaceC1167540gNZ;
import X.InterfaceC1331780keT;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.SuggestWords;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SuggestWordResponse implements InterfaceC1331780keT, InterfaceC1167540gNZ {

    @SerializedName("data")
    public List<TypeWords> data;

    @SerializedName("errno")
    public final int errno;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final SuggestWordExtraInfo extra;

    @SerializedName("log_id")
    public final String logId;

    @SerializedName("msg")
    public final String msg;

    @SerializedName("real_log_id")
    public final String realLogId;
    public String requestId = "";
    public BaseHttpRequestInfo<?> requestInfo;
    public String responseTiming;

    @SerializedName("suggest_words")
    public SuggestWords suggestWords;

    public final List<TypeWords> LIZ() {
        return this.data;
    }

    public final SuggestWordExtraInfo LIZIZ() {
        return this.extra;
    }

    public final String LIZJ() {
        return this.logId;
    }

    public final String LIZLLL() {
        return this.realLogId;
    }

    public final int getErrno() {
        return this.errno;
    }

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

    public final void LJ(List<TypeWords> list) {
        this.data = list;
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
