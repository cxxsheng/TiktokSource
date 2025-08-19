package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UserInfoModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public final DataModel data;
    public final long errno;
    public String errtips;

    @JvmStatic
    public static final UserInfoModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    public static final class Companion {
        @JvmStatic
        public final UserInfoModel parseModel(JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            long j = JSONObjectProtectorUtils.getLong(json, "err_no");
            DataModel.Companion companion = DataModel.Companion;
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            UserInfoModel userInfoModel = new UserInfoModel(j, companion.parseModel(jSONObject), json);
            userInfoModel.errtips = json.optString("err_tips", null);
            return userInfoModel;
        }
    }

    public static final class DataModel {
        public static final Companion Companion = new Companion();
        public final JSONObject _rawJson_;
        public String cloudId;
        public String encryptedData;
        public String iv;
        public final String rawData;
        public String signature;
        public final C0107UserInfoModel userInfo;

        @JvmStatic
        public static final DataModel parseModel(JSONObject jSONObject) {
            return Companion.parseModel(jSONObject);
        }

        /* renamed from: com.bytedance.minigame.merge.netapi.apt.miniapp.service.UserInfoModel$DataModel$UserInfoModel, reason: collision with other inner class name */
        public static final class C0107UserInfoModel {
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
            public static final C0107UserInfoModel parseModel(JSONObject jSONObject) {
                return Companion.parseModel(jSONObject);
            }

            /* renamed from: com.bytedance.minigame.merge.netapi.apt.miniapp.service.UserInfoModel$DataModel$UserInfoModel$Companion */
            public static final class Companion {
                @JvmStatic
                public final C0107UserInfoModel parseModel(JSONObject json) throws RespParamError {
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
                    C0107UserInfoModel c0107UserInfoModel = new C0107UserInfoModel(nickNamePm, avatarUrlPm, json);
                    c0107UserInfoModel.realNameAuthenticationStatus = json.optString("__realNameAuthenticationStatus", null);
                    if (json.has("gender")) {
                        lValueOf = Long.valueOf(JSONObjectProtectorUtils.getLong(json, "gender"));
                    } else {
                        lValueOf = null;
                    }
                    c0107UserInfoModel.gender = lValueOf;
                    c0107UserInfoModel.city = json.optString("city", null);
                    c0107UserInfoModel.province = json.optString("province", null);
                    c0107UserInfoModel.country = json.optString("country", null);
                    c0107UserInfoModel.language = json.optString("language", null);
                    return c0107UserInfoModel;
                }
            }

            public C0107UserInfoModel(String nickName, String avatarUrl, JSONObject _rawJson_) {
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
                C0107UserInfoModel.Companion companion = C0107UserInfoModel.Companion;
                JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "userInfo");
                Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"userInfo\")");
                C0107UserInfoModel model = companion.parseModel(jSONObject);
                String rawDataPm = JSONObjectProtectorUtils.getString(json, "rawData");
                Intrinsics.checkNotNullExpressionValue(rawDataPm, "rawDataPm");
                if (rawDataPm.length() == 0) {
                    throw new RespParamError("server data:rawData is empty!");
                }
                DataModel dataModel = new DataModel(model, rawDataPm, json);
                dataModel.signature = json.optString("signature", null);
                dataModel.encryptedData = json.optString("encryptedData", null);
                dataModel.iv = json.optString("iv", null);
                dataModel.cloudId = json.optString("cloudId", null);
                return dataModel;
            }
        }

        public DataModel(C0107UserInfoModel userInfo, String rawData, JSONObject _rawJson_) {
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            Intrinsics.checkNotNullParameter(rawData, "rawData");
            Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
            this.userInfo = userInfo;
            this.rawData = rawData;
            this._rawJson_ = _rawJson_;
        }
    }

    public UserInfoModel(long j, DataModel data, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.errno = j;
        this.data = data;
        this._rawJson_ = _rawJson_;
    }
}
