package com.tt.miniapphost.ad.mannor;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class GetDrawInfoModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public DataModel data;

    @JvmStatic
    public static final GetDrawInfoModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    public static final class DataModel {
        public static final Companion Companion = new Companion();
        public final JSONObject _rawJson_;
        public JSONObject adinfo;
        public String rit;

        @JvmStatic
        public static final DataModel parseModel(JSONObject jSONObject) {
            return Companion.parseModel(jSONObject);
        }

        public DataModel(JSONObject _rawJson_) {
            Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
            this._rawJson_ = _rawJson_;
        }

        public static final class Companion {
            @JvmStatic
            public final DataModel parseModel(JSONObject json) {
                Intrinsics.checkNotNullParameter(json, "json");
                DataModel dataModel = new DataModel(json);
                JSONObject jSONObject = null;
                dataModel.rit = json.optString("rit", null);
                if (json.has("ad_info")) {
                    jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "ad_info");
                }
                dataModel.adinfo = jSONObject;
                return dataModel;
            }
        }
    }

    public GetDrawInfoModel(JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this._rawJson_ = _rawJson_;
    }

    public static final class Companion {
        @JvmStatic
        public final GetDrawInfoModel parseModel(JSONObject json) {
            DataModel model;
            Intrinsics.checkNotNullParameter(json, "json");
            GetDrawInfoModel getDrawInfoModel = new GetDrawInfoModel(json);
            if (json.has("data")) {
                DataModel.Companion companion = DataModel.Companion;
                JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
                Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
                model = companion.parseModel(jSONObject);
            } else {
                model = null;
            }
            getDrawInfoModel.data = model;
            return getDrawInfoModel;
        }
    }
}
