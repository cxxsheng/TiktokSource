package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class RemoteValidateOnlineModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public final long errno;
    public String errtips;
    public final long level;
    public String reason;
    public final long result;
    public String text;
    public final String traceresult;

    @JvmStatic
    public static final RemoteValidateOnlineModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    public static final class Companion {
        @JvmStatic
        public final RemoteValidateOnlineModel parseModel(JSONObject json) throws RespParamError {
            Intrinsics.checkNotNullParameter(json, "json");
            long j = JSONObjectProtectorUtils.getLong(json, "err_no");
            long j2 = JSONObjectProtectorUtils.getLong(json, "result");
            long j3 = JSONObjectProtectorUtils.getLong(json, "level");
            String traceresultPm = JSONObjectProtectorUtils.getString(json, "trace_result");
            Intrinsics.checkNotNullExpressionValue(traceresultPm, "traceresultPm");
            if (traceresultPm.length() == 0) {
                throw new RespParamError("server data:trace_result is empty!");
            }
            RemoteValidateOnlineModel remoteValidateOnlineModel = new RemoteValidateOnlineModel(j, j2, j3, traceresultPm, json);
            remoteValidateOnlineModel.errtips = json.optString("err_tips", null);
            remoteValidateOnlineModel.text = json.optString("text", null);
            remoteValidateOnlineModel.reason = json.optString(MiPushCommandMessage.KEY_REASON, null);
            return remoteValidateOnlineModel;
        }
    }

    public RemoteValidateOnlineModel(long j, long j2, long j3, String traceresult, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(traceresult, "traceresult");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.errno = j;
        this.result = j2;
        this.level = j3;
        this.traceresult = traceresult;
        this._rawJson_ = _rawJson_;
    }
}
