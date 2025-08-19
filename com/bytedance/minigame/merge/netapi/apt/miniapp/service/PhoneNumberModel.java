package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PhoneNumberModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public DataModel data;

    @JvmStatic
    public static final PhoneNumberModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    public PhoneNumberModel(JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this._rawJson_ = _rawJson_;
    }

    public static final class Companion {
        @JvmStatic
        public final PhoneNumberModel parseModel(JSONObject json) throws RespParamError {
            DataModel model;
            Intrinsics.checkNotNullParameter(json, "json");
            PhoneNumberModel phoneNumberModel = new PhoneNumberModel(json);
            if (json.has("data")) {
                DataModel.Companion companion = DataModel.Companion;
                JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
                Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
                model = companion.parseModel(jSONObject);
            } else {
                model = null;
            }
            phoneNumberModel.data = model;
            return phoneNumberModel;
        }
    }

    public static final class DataModel {
        public static final Companion Companion = new Companion();
        public final JSONObject _rawJson_;
        public String cloudId;
        public final String encrypteddata;
        public final String iv;
        public String phonenumber;

        @JvmStatic
        public static final DataModel parseModel(JSONObject jSONObject) {
            return Companion.parseModel(jSONObject);
        }

        public static final class Companion {
            @JvmStatic
            public final DataModel parseModel(JSONObject json) throws RespParamError {
                Intrinsics.checkNotNullParameter(json, "json");
                String encrypteddataPm = JSONObjectProtectorUtils.getString(json, "encrypted_data");
                Intrinsics.checkNotNullExpressionValue(encrypteddataPm, "encrypteddataPm");
                if (encrypteddataPm.length() == 0) {
                    throw new RespParamError("server data:encrypted_data is empty!");
                }
                String ivPm = JSONObjectProtectorUtils.getString(json, "iv");
                Intrinsics.checkNotNullExpressionValue(ivPm, "ivPm");
                if (ivPm.length() == 0) {
                    throw new RespParamError("server data:iv is empty!");
                }
                DataModel dataModel = new DataModel(encrypteddataPm, ivPm, json);
                dataModel.phonenumber = json.optString("phone_number", null);
                dataModel.cloudId = json.optString("cloudId", null);
                return dataModel;
            }
        }

        public DataModel(String encrypteddata, String iv, JSONObject _rawJson_) {
            Intrinsics.checkNotNullParameter(encrypteddata, "encrypteddata");
            Intrinsics.checkNotNullParameter(iv, "iv");
            Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
            this.encrypteddata = encrypteddata;
            this.iv = iv;
            this._rawJson_ = _rawJson_;
        }
    }
}
