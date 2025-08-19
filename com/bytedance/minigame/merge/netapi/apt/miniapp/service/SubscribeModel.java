package com.bytedance.minigame.merge.netapi.apt.miniapp.service;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SubscribeModel {
    public static final Companion Companion = new Companion();
    public final JSONObject _rawJson_;
    public final JSONObject data;

    @JvmStatic
    public static final SubscribeModel parseModel(JSONObject jSONObject) {
        return Companion.parseModel(jSONObject);
    }

    public static final class Companion {
        @JvmStatic
        public final SubscribeModel parseModel(JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            JSONObject dataPm = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(dataPm, "dataPm");
            return new SubscribeModel(dataPm, json);
        }
    }

    public SubscribeModel(JSONObject data, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.data = data;
        this._rawJson_ = _rawJson_;
    }
}
