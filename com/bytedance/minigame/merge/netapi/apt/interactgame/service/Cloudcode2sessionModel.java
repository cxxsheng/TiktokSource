package com.bytedance.minigame.merge.netapi.apt.interactgame.service;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class Cloudcode2sessionModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public final DataModel data;

    @JvmStatic
    public static final Cloudcode2sessionModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    public static final class Companion {
        @JvmStatic
        public final Cloudcode2sessionModel parseModel(JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            DataModel.Companion companion = DataModel.Companion;
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            return new Cloudcode2sessionModel(companion.parseModel(jSONObject), json);
        }
    }

    public static final class DataModel {
        public static final Companion Companion = new Companion();
        public final JSONObject _rawJson_;
        public final long expirein;
        public final String sid;

        @JvmStatic
        public static final DataModel parseModel(JSONObject jSONObject) {
            return Companion.parseModel(jSONObject);
        }

        public static final class Companion {
            @JvmStatic
            public final DataModel parseModel(JSONObject json) throws RespParamError {
                Intrinsics.checkNotNullParameter(json, "json");
                String sidPm = JSONObjectProtectorUtils.getString(json, "sid");
                Intrinsics.checkNotNullExpressionValue(sidPm, "sidPm");
                if (sidPm.length() == 0) {
                    throw new RespParamError("server data:sid is empty!");
                }
                return new DataModel(sidPm, JSONObjectProtectorUtils.getLong(json, "expire_in"), json);
            }
        }

        public DataModel(String sid, long j, JSONObject _rawJson_) {
            Intrinsics.checkNotNullParameter(sid, "sid");
            Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
            this.sid = sid;
            this.expirein = j;
            this._rawJson_ = _rawJson_;
        }
    }

    public Cloudcode2sessionModel(DataModel data, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.data = data;
        this._rawJson_ = _rawJson_;
    }
}
