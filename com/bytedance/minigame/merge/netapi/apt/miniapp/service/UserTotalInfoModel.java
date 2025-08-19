package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UserTotalInfoModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public final DataModel data;

    @JvmStatic
    public static final UserTotalInfoModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    public static final class Companion {
        @JvmStatic
        public final UserTotalInfoModel parseModel(JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            DataModel.Companion companion = DataModel.Companion;
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            return new UserTotalInfoModel(companion.parseModel(jSONObject), json);
        }
    }

    public static final class DataModel {
        public static final Companion Companion = new Companion();
        public final JSONObject _rawJson_;
        public String cloudId;
        public String encryptedData;
        public String iv;
        public String phoneNumber;
        public final String rawData;
        public String signature;
        public final UserInfoModel userInfo;

        @JvmStatic
        public static final DataModel parseModel(JSONObject jSONObject) {
            return Companion.parseModel(jSONObject);
        }

        public static final class UserInfoModel {
            public static final Companion Companion = new Companion();
            public final JSONObject _rawJson_;
            public final String avatarUrl;
            public String city;
            public String country;
            public Long gender;
            public String language;
            public final String nickName;
            public String province;
            public String realNameAuthenticationStatus;

            @JvmStatic
            public static final UserInfoModel parseModel(JSONObject jSONObject) {
                return Companion.parseModel(jSONObject);
            }

            public static final class Companion {
                @JvmStatic
                public final UserInfoModel parseModel(JSONObject json) throws RespParamError {
                    Long lValueOf;
                    Intrinsics.checkNotNullParameter(json, "json");
                    String nickNamePm = JSONObjectProtectorUtils.getString(json, "nickName");
                    Intrinsics.checkNotNullExpressionValue(nickNamePm, "nickNamePm");
                    if (nickNamePm.length() == 0) {
                        throw new RespParamError("server data:nickName is empty!");
                    }
                    String avatarUrlPm = JSONObjectProtectorUtils.getString(json, "avatarUrl");
                    Intrinsics.checkNotNullExpressionValue(avatarUrlPm, "avatarUrlPm");
                    if (avatarUrlPm.length() == 0) {
                        throw new RespParamError("server data:avatarUrl is empty!");
                    }
                    UserInfoModel userInfoModel = new UserInfoModel(nickNamePm, avatarUrlPm, json);
                    userInfoModel.realNameAuthenticationStatus = json.optString("__realNameAuthenticationStatus", null);
                    if (json.has("gender")) {
                        lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(json, "gender"));
                    } else {
                        lValueOf = null;
                    }
                    userInfoModel.gender = lValueOf;
                    userInfoModel.city = json.optString("city", null);
                    userInfoModel.province = json.optString("province", null);
                    userInfoModel.country = json.optString("country", null);
                    userInfoModel.language = json.optString("language", null);
                    return userInfoModel;
                }
            }

            public UserInfoModel(String nickName, String avatarUrl, JSONObject _rawJson_) {
                Intrinsics.checkNotNullParameter(nickName, "nickName");
                Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
                Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
                this.nickName = nickName;
                this.avatarUrl = avatarUrl;
                this._rawJson_ = _rawJson_;
            }
        }

        public static final class Companion {
            @JvmStatic
            public final DataModel parseModel(JSONObject json) throws RespParamError {
                Intrinsics.checkNotNullParameter(json, "json");
                UserInfoModel.Companion companion = UserInfoModel.Companion;
                JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "userInfo");
                Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"userInfo\")");
                UserInfoModel model = companion.parseModel(jSONObject);
                String rawDataPm = JSONObjectProtectorUtils.getString(json, "rawData");
                Intrinsics.checkNotNullExpressionValue(rawDataPm, "rawDataPm");
                if (rawDataPm.length() == 0) {
                    throw new RespParamError("server data:rawData is empty!");
                }
                DataModel dataModel = new DataModel(model, rawDataPm, json);
                dataModel.signature = json.optString("signature", null);
                dataModel.encryptedData = json.optString("encryptedData", null);
                dataModel.iv = json.optString("iv", null);
                dataModel.phoneNumber = json.optString("phoneNumber", null);
                dataModel.cloudId = json.optString("cloudId", null);
                return dataModel;
            }
        }

        public DataModel(UserInfoModel userInfo, String rawData, JSONObject _rawJson_) {
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            Intrinsics.checkNotNullParameter(rawData, "rawData");
            Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
            this.userInfo = userInfo;
            this.rawData = rawData;
            this._rawJson_ = _rawJson_;
        }
    }

    public UserTotalInfoModel(DataModel data, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.data = data;
        this._rawJson_ = _rawJson_;
    }
}
