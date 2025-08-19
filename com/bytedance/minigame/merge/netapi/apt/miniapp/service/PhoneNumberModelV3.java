package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PhoneNumberModelV3 {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public DataModel data;

    @JvmStatic
    public static final PhoneNumberModelV3 parseModelV3(JSONObject jSONObject) {
        return Companion.parseModelV3(jSONObject);
    }

    public static final class DataModel {
        public static final Companion Companion = new Companion();
        public final JSONObject _rawJson_;
        public Boolean is_auth;
        public String sec_phone;

        @JvmStatic
        public static final DataModel parseModelV3(JSONObject jSONObject) {
            return Companion.parseModelV3(jSONObject);
        }

        public DataModel(JSONObject _rawJson_) {
            Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
            this._rawJson_ = _rawJson_;
            this.is_auth = Boolean.FALSE;
        }

        public static final class Companion {
            @JvmStatic
            public final DataModel parseModelV3(JSONObject json) {
                Intrinsics.checkNotNullParameter(json, "json");
                DataModel dataModel = new DataModel(json);
                dataModel.sec_phone = json.optString("sec_phone", "");
                dataModel.is_auth = Boolean.valueOf(json.optBoolean("is_auth", false));
                return dataModel;
            }
        }
    }

    public PhoneNumberModelV3(JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this._rawJson_ = _rawJson_;
    }

    public static final class Companion {
        @JvmStatic
        public final PhoneNumberModelV3 parseModelV3(JSONObject json) {
            DataModel modelV3;
            Intrinsics.checkNotNullParameter(json, "json");
            PhoneNumberModelV3 phoneNumberModelV3 = new PhoneNumberModelV3(json);
            if (json.has("data")) {
                DataModel.Companion companion = DataModel.Companion;
                JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
                Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
                modelV3 = companion.parseModelV3(jSONObject);
            } else {
                modelV3 = null;
            }
            phoneNumberModelV3.data = modelV3;
            return phoneNumberModelV3;
        }
    }
}
