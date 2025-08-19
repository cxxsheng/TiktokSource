package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class FacialWrapResModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public DataModel data;

    @JvmStatic
    public static final FacialWrapResModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    public static final class DataModel {
        public static final Companion Companion = new Companion();
        public final JSONObject _rawJson_;
        public String ordernumber;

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
                dataModel.ordernumber = json.optString("order_number", null);
                return dataModel;
            }
        }
    }

    public FacialWrapResModel(JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this._rawJson_ = _rawJson_;
    }

    public static final class Companion {
        @JvmStatic
        public final FacialWrapResModel parseModel(JSONObject json) {
            DataModel model;
            Intrinsics.checkNotNullParameter(json, "json");
            FacialWrapResModel facialWrapResModel = new FacialWrapResModel(json);
            if (json.has("data")) {
                DataModel.Companion companion = DataModel.Companion;
                JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
                Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
                model = companion.parseModel(jSONObject);
            } else {
                model = null;
            }
            facialWrapResModel.data = model;
            return facialWrapResModel;
        }
    }
}
