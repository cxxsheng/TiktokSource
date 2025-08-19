package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class RequestCompleteSpringFestivalTaskModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public String errmsg;
    public final long errno;
    public String logid;

    @JvmStatic
    public static final RequestCompleteSpringFestivalTaskModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    public static final class Companion {
        @JvmStatic
        public final RequestCompleteSpringFestivalTaskModel parseModel(JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            RequestCompleteSpringFestivalTaskModel requestCompleteSpringFestivalTaskModel = new RequestCompleteSpringFestivalTaskModel(JSONObjectProtectorUtils.getLong(json, "err_no"), json);
            requestCompleteSpringFestivalTaskModel.errmsg = json.optString("err_msg", null);
            requestCompleteSpringFestivalTaskModel.logid = json.optString("log_id", null);
            return requestCompleteSpringFestivalTaskModel;
        }
    }

    public RequestCompleteSpringFestivalTaskModel(long j, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.errno = j;
        this._rawJson_ = _rawJson_;
    }
}
