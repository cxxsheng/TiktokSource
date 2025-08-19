package com.bytedance.bdp.netapi.apt.meta.service;

import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GameMetaModel {
    public static final Companion Companion = new Companion();
    public final JSONObject data;

    public static final class Companion {
        @JvmStatic
        public final GameMetaModel parseModel(JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            JSONObject dataPm = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(dataPm, "dataPm");
            return new GameMetaModel(dataPm, json);
        }
    }

    public GameMetaModel(JSONObject data, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.data = data;
    }
}
