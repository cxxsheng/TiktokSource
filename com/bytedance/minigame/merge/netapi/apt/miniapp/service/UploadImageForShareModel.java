package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UploadImageForShareModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public final DataModel data;
    public final long errno;
    public final String errtips;
    public String message;

    @JvmStatic
    public static final UploadImageForShareModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    public static final class DataModel {
        public static final Companion Companion = new Companion();
        public final JSONObject _rawJson_;
        public final String uri;

        @JvmStatic
        public static final DataModel parseModel(JSONObject jSONObject) {
            return Companion.parseModel(jSONObject);
        }

        public static final class Companion {
            @JvmStatic
            public final DataModel parseModel(JSONObject json) throws RespParamError {
                Intrinsics.checkNotNullParameter(json, "json");
                String uriPm = JSONObjectProtectorUtils.getString(json, "uri");
                Intrinsics.checkNotNullExpressionValue(uriPm, "uriPm");
                if (uriPm.length() == 0) {
                    throw new RespParamError("server data:uri is empty!");
                }
                return new DataModel(uriPm, json);
            }
        }

        public DataModel(String uri, JSONObject _rawJson_) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
            this.uri = uri;
            this._rawJson_ = _rawJson_;
        }
    }

    public static final class Companion {
        @JvmStatic
        public final UploadImageForShareModel parseModel(JSONObject json) throws RespParamError {
            Intrinsics.checkNotNullParameter(json, "json");
            long j = JSONObjectProtectorUtils.getLong(json, "err_no");
            String errtipsPm = JSONObjectProtectorUtils.getString(json, "err_tips");
            Intrinsics.checkNotNullExpressionValue(errtipsPm, "errtipsPm");
            if (errtipsPm.length() == 0) {
                throw new RespParamError("server data:err_tips is empty!");
            }
            DataModel.Companion companion = DataModel.Companion;
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            UploadImageForShareModel uploadImageForShareModel = new UploadImageForShareModel(j, errtipsPm, companion.parseModel(jSONObject), json);
            uploadImageForShareModel.message = json.optString("message", null);
            return uploadImageForShareModel;
        }
    }

    public UploadImageForShareModel(long j, String errtips, DataModel data, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(errtips, "errtips");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.errno = j;
        this.errtips = errtips;
        this.data = data;
        this._rawJson_ = _rawJson_;
    }
}
