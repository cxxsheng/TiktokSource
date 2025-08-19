package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class FacialGetTicketModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public final DataModel data;

    @JvmStatic
    public static final FacialGetTicketModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    public static final class DataModel {
        public static final Companion Companion = new Companion();
        public final JSONObject _rawJson_;
        public final JSONObject param;
        public final long type;

        @JvmStatic
        public static final DataModel parseModel(JSONObject jSONObject) {
            return Companion.parseModel(jSONObject);
        }

        public static final class Companion {
            @JvmStatic
            public final DataModel parseModel(JSONObject json) {
                Intrinsics.checkNotNullParameter(json, "json");
                long j = JSONObjectProtectorUtils.getLong(json, "type");
                JSONObject paramPm = JSONObjectProtectorUtils.getJSONObject(json, "param");
                Intrinsics.checkNotNullExpressionValue(paramPm, "paramPm");
                return new DataModel(j, paramPm, json);
            }
        }

        public DataModel(long j, JSONObject param, JSONObject _rawJson_) {
            Intrinsics.checkNotNullParameter(param, "param");
            Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
            this.type = j;
            this.param = param;
            this._rawJson_ = _rawJson_;
        }
    }

    public static final class Companion {
        @JvmStatic
        public final FacialGetTicketModel parseModel(JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            DataModel.Companion companion = DataModel.Companion;
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            return new FacialGetTicketModel(companion.parseModel(jSONObject), json);
        }
    }

    public FacialGetTicketModel(DataModel data, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.data = data;
        this._rawJson_ = _rawJson_;
    }
}
