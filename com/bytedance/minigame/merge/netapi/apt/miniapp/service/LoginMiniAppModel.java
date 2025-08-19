package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LoginMiniAppModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public final DataModel data;
    public final long errno;
    public String errtips;

    @JvmStatic
    public static final LoginMiniAppModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    public static final class Companion {
        @JvmStatic
        public final LoginMiniAppModel parseModel(JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            long j = JSONObjectProtectorUtils.getLong(json, "err_no");
            DataModel.Companion companion = DataModel.Companion;
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            LoginMiniAppModel loginMiniAppModel = new LoginMiniAppModel(j, companion.parseModel(jSONObject), json);
            loginMiniAppModel.errtips = json.optString("err_tips", null);
            return loginMiniAppModel;
        }
    }

    public static final class DataModel {
        public static final Companion Companion = new Companion();
        public final JSONObject _rawJson_;
        public String anonymousCode;
        public String anonymousid;
        public String cloudAnonymousCode;
        public String cloudCode;
        public String code;
        public final boolean isLogin;
        public String openid;
        public String session;
        public Long sessionexpires;

        @JvmStatic
        public static final DataModel parseModel(JSONObject jSONObject) {
            return Companion.parseModel(jSONObject);
        }

        public static final class Companion {
            @JvmStatic
            public final DataModel parseModel(JSONObject json) {
                Intrinsics.checkNotNullParameter(json, "json");
                DataModel dataModel = new DataModel(JSONObjectProtectorUtils.getBoolean(json, "isLogin"), json);
                Long lValueOf = null;
                dataModel.code = json.optString("code", null);
                dataModel.anonymousCode = json.optString("anonymousCode", null);
                dataModel.session = json.optString("session", null);
                dataModel.anonymousid = json.optString("anonymousid", null);
                dataModel.openid = json.optString("open_id", null);
                dataModel.cloudCode = json.optString("cloudCode", null);
                dataModel.cloudAnonymousCode = json.optString("cloudAnonymousCode", null);
                if (json.has("session_expires")) {
                    lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(json, "session_expires"));
                }
                dataModel.sessionexpires = lValueOf;
                return dataModel;
            }
        }

        public DataModel(boolean z, JSONObject _rawJson_) {
            Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
            this.isLogin = z;
            this._rawJson_ = _rawJson_;
        }
    }

    public LoginMiniAppModel(long j, DataModel data, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.errno = j;
        this.data = data;
        this._rawJson_ = _rawJson_;
    }
}
