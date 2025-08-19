package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class QueryHealthModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public DataModel data;
    public final long errcode;

    @JvmStatic
    public static final QueryHealthModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    public static final class DataModel {
        public static final Companion Companion = new Companion();
        public final JSONObject _rawJson_;
        public Boolean isVerified;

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
                Boolean boolValueOf;
                Intrinsics.checkNotNullParameter(json, "json");
                DataModel dataModel = new DataModel(json);
                if (json.has("isVerified")) {
                    boolValueOf = Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(json, "isVerified"));
                } else {
                    boolValueOf = null;
                }
                dataModel.isVerified = boolValueOf;
                return dataModel;
            }
        }
    }

    public static final class Companion {
        @JvmStatic
        public final QueryHealthModel parseModel(JSONObject json) {
            DataModel model;
            Intrinsics.checkNotNullParameter(json, "json");
            QueryHealthModel queryHealthModel = new QueryHealthModel(JSONObjectProtectorUtils.getLong(json, "errcode"), json);
            if (json.has("data")) {
                DataModel.Companion companion = DataModel.Companion;
                JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
                Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
                model = companion.parseModel(jSONObject);
            } else {
                model = null;
            }
            queryHealthModel.data = model;
            return queryHealthModel;
        }
    }

    public QueryHealthModel(long j, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.errcode = j;
        this._rawJson_ = _rawJson_;
    }
}
