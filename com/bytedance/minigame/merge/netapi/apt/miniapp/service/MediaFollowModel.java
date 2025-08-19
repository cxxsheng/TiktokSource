package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MediaFollowModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public final DataModel data;

    @JvmStatic
    public static final MediaFollowModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    public static final class DataModel {
        public static final Companion Companion = new Companion();
        public final JSONObject _rawJson_;
        public final long followed;

        @JvmStatic
        public static final DataModel parseModel(JSONObject jSONObject) {
            return Companion.parseModel(jSONObject);
        }

        public static final class Companion {
            @JvmStatic
            public final DataModel parseModel(JSONObject json) {
                Intrinsics.checkNotNullParameter(json, "json");
                return new DataModel(JSONObjectProtectorUtils.getLong(json, "followed"), json);
            }
        }

        public DataModel(long j, JSONObject _rawJson_) {
            Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
            this.followed = j;
            this._rawJson_ = _rawJson_;
        }
    }

    public static final class Companion {
        @JvmStatic
        public final MediaFollowModel parseModel(JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            DataModel.Companion companion = DataModel.Companion;
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            return new MediaFollowModel(companion.parseModel(jSONObject), json);
        }
    }

    public MediaFollowModel(DataModel data, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.data = data;
        this._rawJson_ = _rawJson_;
    }
}
