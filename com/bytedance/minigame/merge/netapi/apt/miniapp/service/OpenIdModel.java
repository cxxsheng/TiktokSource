package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class OpenIdModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public final DataModel data;
    public final long errno;
    public String errtips;
    public final String openid;

    @JvmStatic
    public static final OpenIdModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    public static final class DataModel {
        public static final Companion Companion = new Companion();
        public final JSONObject _rawJson_;
        public final String openid;

        @JvmStatic
        public static final DataModel parseModel(JSONObject jSONObject) {
            return Companion.parseModel(jSONObject);
        }

        public static final class Companion {
            @JvmStatic
            public final DataModel parseModel(JSONObject json) throws RespParamError {
                Intrinsics.checkNotNullParameter(json, "json");
                String openidPm = JSONObjectProtectorUtils.getString(json, "openid");
                Intrinsics.checkNotNullExpressionValue(openidPm, "openidPm");
                if (openidPm.length() == 0) {
                    throw new RespParamError("server data:openid is empty!");
                }
                return new DataModel(openidPm, json);
            }
        }

        public DataModel(String openid, JSONObject _rawJson_) {
            Intrinsics.checkNotNullParameter(openid, "openid");
            Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
            this.openid = openid;
            this._rawJson_ = _rawJson_;
        }
    }

    public static final class Companion {
        @JvmStatic
        public final OpenIdModel parseModel(JSONObject json) throws RespParamError {
            Intrinsics.checkNotNullParameter(json, "json");
            long j = JSONObjectProtectorUtils.getLong(json, "err_no");
            DataModel.Companion companion = DataModel.Companion;
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            DataModel model = companion.parseModel(jSONObject);
            String openidPm = JSONObjectProtectorUtils.getString(json, "openid");
            Intrinsics.checkNotNullExpressionValue(openidPm, "openidPm");
            if (openidPm.length() == 0) {
                throw new RespParamError("server data:openid is empty!");
            }
            OpenIdModel openIdModel = new OpenIdModel(j, model, openidPm, json);
            openIdModel.errtips = json.optString("err_tips", null);
            return openIdModel;
        }
    }

    public OpenIdModel(long j, DataModel data, String openid, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(openid, "openid");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.errno = j;
        this.data = data;
        this.openid = openid;
        this._rawJson_ = _rawJson_;
    }
}
